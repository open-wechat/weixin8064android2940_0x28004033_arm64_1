package ee5;

/* loaded from: classes11.dex */
public class k implements p {

    /* renamed from: a */
    public final /* synthetic */ int f220785a;

    /* renamed from: b */
    public final /* synthetic */ o f220786b;

    public k(o oVar, int i16) {
        this.f220786b = oVar;
        this.f220785a = i16;
    }

    @Override // ee5.p
    public boolean a(v vVar) {
        Object obj = vVar.f210811o;
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f220793g == this.f220786b && nVar.f220791e.what == this.f220785a;
    }
}
