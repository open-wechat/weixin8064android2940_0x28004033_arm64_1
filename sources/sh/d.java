package sh;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.tencent.matrix.openglleak.hook.OpenGLHook;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class d extends xh.b {

    /* renamed from: m */
    public static e f356091m;

    /* renamed from: h */
    public final Context f356092h;

    /* renamed from: i */
    public boolean f356093i = false;

    public d(Context context) {
        this.f356092h = context;
    }

    @Override // xh.b
    public String b() {
        return "OpenglLeak";
    }

    @Override // xh.b
    public void c(Application application, xh.c cVar) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.c(application, cVar);
        wh.b bVar = wh.b.f391944e;
        Activity activityA = wh.b.a();
        if (activityA != null) {
            bVar.f391945d = new wh.a(activityA.hashCode(), activityA.getLocalClassName());
            OpenGLHook.getInstance().updateCurrActivity(bVar.f391945d.toString());
        }
        application.registerActivityLifecycleCallbacks(bVar);
        wh.d.f391947d.start();
    }

    @Override // xh.b
    public void e() {
        super.e();
        new Thread(new a(this)).start();
    }
}
