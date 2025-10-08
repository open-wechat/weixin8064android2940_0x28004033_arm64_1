package ee5;

/* loaded from: classes11.dex */
public class f implements q {

    /* renamed from: a */
    public final /* synthetic */ Runnable f220773a;

    /* renamed from: b */
    public final /* synthetic */ o f220774b;

    public f(o oVar, Runnable runnable) {
        this.f220774b = oVar;
        this.f220773a = runnable;
    }

    @Override // ee5.q
    public boolean a(v vVar) {
        Object obj = vVar.f210811o;
        boolean z16 = false;
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (nVar.f220793g == this.f220774b && nVar.f220791e.getCallback() == this.f220773a) {
                z16 = true;
            }
            if (z16) {
                nVar.b();
            }
        }
        return z16;
    }
}
