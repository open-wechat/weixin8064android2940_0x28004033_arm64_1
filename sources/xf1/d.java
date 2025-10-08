package xf1;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f422975d;

    public d(e eVar) {
        this.f422975d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f422975d.invalidateSelf();
    }
}
