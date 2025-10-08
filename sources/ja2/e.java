package ja2;

/* loaded from: classes2.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f278831d;

    public e(f fVar) {
        this.f278831d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f278831d;
        fVar.A.animate().alpha(0.0f).setDuration(500L).setListener(new d(fVar)).start();
    }
}
