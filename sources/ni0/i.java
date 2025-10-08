package ni0;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f311558d;

    public i(s sVar) {
        this.f311558d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f311558d;
        sVar.f221486f.removeCallbacks(this);
        sVar.f221486f.postDelayed(this, 10000L);
    }
}
