package g02;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p0 f234671d;

    public r0(p0 p0Var) {
        this.f234671d = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        p0 p0Var = this.f234671d;
        long j16 = jCurrentTimeMillis - p0Var.f234656f;
        if (p0Var.f234654d) {
            if (j16 < 60000) {
                return;
            }
            m2.e("MicroMsg.Fav.FavModService", "klem ERR: Try Run service runningFlag:" + p0Var.f234654d + " timeWait:" + j16 + ">=MAX_TIME_WAIT sending:" + p0Var.f234654d, null);
        }
        p0Var.f234657g = false;
        p0Var.f234654d = true;
        p0Var.f234655e = 3;
        p0Var.f234659i.c(10L, 10L);
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
