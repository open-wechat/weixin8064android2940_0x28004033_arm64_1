package g05;

import android.app.Instrumentation;
import com.tencent.mm.sdk.platformtools.m2;
import d05.t;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public static final a f234758d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
        method.setAccessible(true);
        Object objInvoke = method.invoke(null, new Object[0]);
        Field declaredField = objInvoke.getClass().getDeclaredField("mInstrumentation");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(objInvoke);
        o.e(obj, "null cannot be cast to non-null type android.app.Instrumentation");
        Instrumentation instrumentation = (Instrumentation) obj;
        String str = "rawInstrumentation=" + instrumentation;
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj2 = Arrays.copyOf(objArr, 0);
            o.g(obj2, "obj");
            m2.j("ActivityLifecycleInjector", str, obj2);
        }
        return instrumentation;
    }
}
