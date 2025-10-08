package fd2;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f227873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aj0.a f227874e;

    public f(boolean z16, aj0.a aVar) {
        this.f227873d = z16;
        this.f227874e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f227873d;
        aj0.a aVar = this.f227874e;
        if (z16) {
            aVar.f3734d.setTranslationX(Float.MAX_VALUE);
        } else {
            aVar.f3734d.setTranslationX(0.0f);
        }
    }
}
