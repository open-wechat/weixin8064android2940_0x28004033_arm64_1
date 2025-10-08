package ti;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f364654d;

    /* renamed from: e */
    public final /* synthetic */ i f364655e;

    public h(i iVar, boolean z16) {
        this.f364655e = iVar;
        this.f364654d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f364654d;
        i iVar = this.f364655e;
        if (z16) {
            if (iVar.f364666g) {
                i.f364656n.post(new f(iVar));
            }
        } else if (iVar.f364666g) {
            i.f364656n.post(new g(iVar));
        }
    }
}
