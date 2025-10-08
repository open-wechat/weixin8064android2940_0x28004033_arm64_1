package bn3;

import android.os.Vibrator;
import gj4.y2;

/* loaded from: classes.dex */
public final class p extends cn3.c {

    /* renamed from: e, reason: collision with root package name */
    public static final p f17140e = new p();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object systemService = env.f247396a.getSystemService("vibrator");
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "shake";
    }
}
