package rm1;

/* loaded from: classes4.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f347064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f347065e;

    public p1(r1 r1Var, di5.a aVar) {
        this.f347064d = r1Var;
        this.f347065e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1 r1Var = this.f347064d;
        r1Var.f347074d = r1Var.itemView.getHeight();
        r1Var.f347075e = r1Var.itemView.getWidth();
        this.f347065e.invoke();
    }
}
