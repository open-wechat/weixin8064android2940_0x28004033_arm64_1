package fq1;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class b implements InvocationHandler {

    /* renamed from: a */
    public final Object f232816a;

    /* renamed from: b */
    public final Class f232817b;

    /* renamed from: c */
    public final Field f232818c;

    /* renamed from: d */
    public final Field f232819d;

    /* renamed from: e */
    public final int f232820e;

    /* renamed from: f */
    public final /* synthetic */ c f232821f;

    public b(c cVar, Object obj) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        this.f232821f = cVar;
        this.f232816a = obj;
        try {
            m2.j("MicroMsg.GetTextBeforeCursorFix", "MyProxy init start", null);
            Class<?> cls = Class.forName("com.android.internal.view.IInputConnectionWrapper");
            Field fieldC = c.c(cVar, cls, "mH");
            this.f232818c = fieldC;
            fieldC.setAccessible(true);
            Field declaredField = Handler.class.getDeclaredField("mCallback");
            this.f232819d = declaredField;
            declaredField.setAccessible(true);
            Field fieldC2 = c.c(cVar, cls, "DO_GET_TEXT_BEFORE_CURSOR");
            fieldC2.setAccessible(true);
            this.f232820e = ((Integer) fieldC2.get(null)).intValue();
            this.f232817b = Class.forName("com.android.internal.view.IInputConnectionWrapper");
            m2.j("MicroMsg.GetTextBeforeCursorFix", "MyProxy init succ", null);
        } catch (Exception e16) {
            m2.j("MicroMsg.GetTextBeforeCursorFix", "MyProxy init fail", null);
            m2.n("MicroMsg.GetTextBeforeCursorFix", e16, "", new Object[0]);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException {
        Class<? super Object> cls = this.f232817b;
        if (cls != null) {
            c cVar = this.f232821f;
            if (cVar.d() && method.getName().equals("startInputOrWindowGainedFocus")) {
                int i16 = 0;
                while (true) {
                    if (i16 >= objArr.length) {
                        break;
                    }
                    Object obj2 = objArr[i16];
                    if (obj2 == null || obj2.getClass().getSuperclass() != cls) {
                        i16++;
                    } else {
                        Handler handler = (Handler) this.f232818c.get(objArr[i16]);
                        Field field = this.f232819d;
                        if (field.get(handler) == null) {
                            field.set(handler, new a(cVar, handler, this.f232820e));
                            m2.j("MicroMsg.GetTextBeforeCursorFix", "protect succ", null);
                        }
                        m2.j("MicroMsg.GetTextBeforeCursorFix", "add protected succ", null);
                    }
                }
            }
        }
        return method.invoke(this.f232816a, objArr);
    }
}
