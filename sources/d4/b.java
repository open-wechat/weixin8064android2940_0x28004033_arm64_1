package d4;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f208021d;

    /* renamed from: e */
    public final /* synthetic */ int f208022e;

    public b(c cVar, o oVar, int i16) {
        this.f208021d = oVar;
        this.f208022e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3.p pVar = ((x3.g) this.f208021d).f419674a;
        if (pVar != null) {
            pVar.c(this.f208022e);
        }
    }
}
