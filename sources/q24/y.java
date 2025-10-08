package q24;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f332733d;

    public y(a0 a0Var) {
        this.f332733d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a0 a0Var = this.f332733d;
        long j16 = jCurrentTimeMillis - a0Var.f332670n;
        boolean z16 = a0Var.f332668i;
        boolean z17 = a0Var.f332667h;
        boolean z18 = a0Var.f332666g;
        if (z16) {
            if (j16 < 60000) {
                return;
            }
            m2.e("MicroMsg.VoiceRemindService", "ERR: Try Run service runningFlag:" + a0Var.f332668i + " timeWait:" + j16 + ">=MAX_TIME_WAIT sending:" + a0Var.f332667h + " recving:" + a0Var.f332666g, null);
        }
        a0Var.f332668i = true;
        a0Var.f332667h = false;
        a0Var.f332669m = 3;
        a0Var.f332666g = false;
        a0Var.f332671o.b();
        a0Var.f332672p.c(10L, 10L);
    }
}
