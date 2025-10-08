package ti;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f364652d;

    public f(i iVar) {
        this.f364652d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f364652d;
        if (iVar.f364662c) {
            return;
        }
        iVar.f364662c = true;
        iVar.f364660a.addView(iVar.f364663d, iVar.f364661b);
    }
}
