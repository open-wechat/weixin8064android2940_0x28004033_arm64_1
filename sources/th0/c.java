package th0;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364375d;

    public c(q qVar) {
        this.f364375d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f364375d;
        qVar.f221486f.removeCallbacks(this);
        qVar.f221486f.postDelayed(this, 10000L);
    }
}
