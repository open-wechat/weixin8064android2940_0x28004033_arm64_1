package eg5;

import gg5.w3;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes6.dex */
public class q extends TimerTask {

    /* renamed from: d */
    public final /* synthetic */ u f221264d;

    public q(u uVar) {
        this.f221264d = uVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("task retry execute! mRetrytimes = ");
        u uVar = this.f221264d;
        sb6.append(uVar.f221282h);
        w3.a("XWebHttpTask", sb6.toString());
        r rVar = uVar.f221281g;
        b bVar = uVar.f221280f;
        int i16 = uVar.f221282h;
        u uVar2 = new u();
        uVar2.f221280f = bVar;
        uVar2.f221281g = rVar;
        uVar2.f221282h = i16;
        uVar2.f221284j = System.currentTimeMillis();
        uVar2.e(uVar2.f221281g);
        Timer timer = uVar.f221283i;
        if (timer != null) {
            timer.cancel();
            uVar.f221283i = null;
        }
    }
}
