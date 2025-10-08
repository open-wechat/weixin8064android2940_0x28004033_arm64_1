package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f392669d;

    public t0(q0 q0Var) {
        this.f392669d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f392669d.f392628q;
        m2.j("MicroMsg.SceneVoiceService", "Try Run service runningFlag:" + this.f392669d.f392626o + " timeWait:" + jCurrentTimeMillis + " sending:" + this.f392669d.f392625n + " recving:" + this.f392669d.f392624m + "[" + this.f392669d.toString() + "]", null);
        if (this.f392669d.f392626o) {
            if (jCurrentTimeMillis < 60000) {
                return;
            }
            m2.e("MicroMsg.SceneVoiceService", "ERR: Try Run service runningFlag:" + this.f392669d.f392626o + " timeWait:" + jCurrentTimeMillis + ">=MAX_TIME_WAIT sending:" + this.f392669d.f392625n + " recving:" + this.f392669d.f392624m, null);
        }
        q0 q0Var = this.f392669d;
        q0Var.f392626o = true;
        q0Var.f392625n = false;
        q0Var.f392627p = 3;
        q0Var.f392624m = false;
        q0Var.f392629r.b();
        if (this.f392669d.f392620f) {
            q0.b(this.f392669d);
        } else {
            m2.e("MicroMsg.SceneVoiceService", "acc not ready", null);
        }
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
