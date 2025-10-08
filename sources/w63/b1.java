package w63;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f389195d;

    public b1(c1 c1Var) {
        this.f389195d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f389195d;
        c1Var.b();
        o oVar = c1Var.f389221y;
        if (oVar != null) {
            w0 w0Var = ((p0) oVar).f389314a;
            w0Var.getClass();
            ot4.d.b(new s0(w0Var), "MMSightMediaCodecMP4MuxRecorder_stop");
            c1Var.f389221y = null;
        }
    }
}
