package ki3;

/* loaded from: classes3.dex */
public final class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f290077d;

    public h3(r3 r3Var) {
        this.f290077d = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.f290077d;
        r3Var.f290226g.animate().alpha(0.0f).withEndAction(new g3(r3Var)).start();
    }
}
