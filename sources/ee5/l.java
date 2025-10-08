package ee5;

/* loaded from: classes11.dex */
public class l implements p {

    /* renamed from: a */
    public final /* synthetic */ Object f220787a;

    /* renamed from: b */
    public final /* synthetic */ o f220788b;

    public l(o oVar, Object obj) {
        this.f220788b = oVar;
        this.f220787a = obj;
    }

    @Override // ee5.p
    public boolean a(v vVar) {
        Object obj = vVar.f210811o;
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f220793g == this.f220788b && nVar.f220791e.obj == this.f220787a;
    }
}
