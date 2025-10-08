package v93;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public boolean f380359d = true;

    /* renamed from: e */
    public final /* synthetic */ d0 f380360e;

    public c0(d0 d0Var, a0 a0Var) {
        this.f380360e = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        d0 d0Var = this.f380360e;
        m2.j("MicroMsg.Audio.QQAudioPlayer", "start run play progress task", null);
        while (!this.f380359d) {
            try {
                if (d0Var.f380363e != null && d0Var.i() && d0Var.f380361c.equalsIgnoreCase(d0Var.f380362d.f439313a) && d0Var.f380363e != null && d0Var.i()) {
                    d0Var.f380363e.getCurrentPosition();
                    d0Var.f380363e.getDuration();
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.Audio.QQAudioPlayer", "PlayProgressTask run exception:" + e16.getMessage(), null);
            }
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
