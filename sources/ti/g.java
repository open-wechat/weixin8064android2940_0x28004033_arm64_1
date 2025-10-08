package ti;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f364653d;

    public g(i iVar) {
        this.f364653d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f364653d;
        if (iVar.f364662c) {
            iVar.f364662c = false;
            iVar.f364660a.removeView(iVar.f364663d);
        }
    }
}
