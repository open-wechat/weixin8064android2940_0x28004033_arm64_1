package c24;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f19135d;

    public e(g gVar) {
        this.f19135d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f19135d;
        gVar.a(gVar.f19151h);
        v14.w.f377876t.l().post(new b(gVar));
    }
}
