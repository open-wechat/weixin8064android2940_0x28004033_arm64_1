package g02;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f234715d;

    public z0(x0 x0Var) {
        this.f234715d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        x0 x0Var = this.f234715d;
        long j16 = jCurrentTimeMillis - x0Var.f234705f;
        if (x0Var.f234703d) {
            if (j16 < 60000) {
                return;
            }
            m2.e("MicroMsg.Fav.FavSendService", "klem ERR: Try Run service runningFlag:" + x0Var.f234703d + " timeWait:" + j16 + ">=MAX_TIME_WAIT sending:" + x0Var.f234703d, null);
        }
        x0Var.f234706g = false;
        x0Var.f234703d = true;
        x0Var.f234704e = 3;
        x0Var.f234708i.c(10L, 10L);
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
