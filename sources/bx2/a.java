package bx2;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f18613d;

    public a(b bVar) {
        this.f18613d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        b bVar = this.f18613d;
        bVar.getClass();
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Method methodA = bVar.a(cls, "getInstance", new Class[0]);
            methodA.setAccessible(true);
            Object objInvoke = methodA.invoke(null, new Object[0]);
            Method methodA2 = bVar.a(cls, "trimMemory", new Class[]{Integer.TYPE});
            methodA2.setAccessible(true);
            methodA2.invoke(objInvoke, 80);
            m2.j("DangerousRelease", "clear succ!", null);
        } catch (Exception e16) {
            m2.n("DangerousRelease", e16, "", new Object[0]);
            m2.e("DangerousRelease", "clear fail!", null);
        }
        bVar.getClass();
        try {
            Class<?> cls2 = Class.forName("android.graphics.Canvas");
            Method methodA3 = bVar.a(cls2, "freeCaches", new Class[0]);
            Method methodA4 = bVar.a(cls2, "freeTextLayoutCaches", new Class[0]);
            Method methodA5 = bVar.a(Class.forName("com.android.internal.os.BinderInternal"), "forceGc", new Class[]{String.class});
            methodA3.setAccessible(true);
            methodA4.setAccessible(true);
            methodA5.setAccessible(true);
            methodA3.invoke(null, new Object[0]);
            methodA4.invoke(null, new Object[0]);
            methodA5.invoke(null, "mem");
            m2.j("DangerousRelease", "triggerHandleLowMemory succ", null);
        } catch (Exception e17) {
            m2.n("DangerousRelease", e17, "", new Object[0]);
            m2.e("DangerousRelease", "triggerHandleLowMemory fail!", null);
        }
    }
}
