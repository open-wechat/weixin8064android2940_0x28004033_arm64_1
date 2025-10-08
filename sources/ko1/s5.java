package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;

/* loaded from: classes10.dex */
public class s5 implements Runnable {

    /* renamed from: d */
    public volatile boolean f292446d = false;

    /* renamed from: e */
    public int f292447e;

    /* renamed from: f */
    public final /* synthetic */ CleanNewUI f292448f;

    public s5(CleanNewUI cleanNewUI, long j16, int i16) {
        this.f292448f = cleanNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f292446d) {
            return;
        }
        int i16 = this.f292447e + 1;
        this.f292447e = i16;
        this.f292448f.G.b(0, (int) ((1.0d - Math.exp((i16 * (-2.3d)) / 50)) * 100.0d), 100);
        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
        t0Var.getClass();
        t0Var.z(this, 200L, false);
    }
}
