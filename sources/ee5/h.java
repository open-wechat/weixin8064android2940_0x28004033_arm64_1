package ee5;

/* loaded from: classes11.dex */
public class h implements q {

    /* renamed from: a */
    public final /* synthetic */ int f220778a;

    /* renamed from: b */
    public final /* synthetic */ o f220779b;

    public h(o oVar, int i16) {
        this.f220779b = oVar;
        this.f220778a = i16;
    }

    @Override // ee5.q
    public boolean a(v vVar) {
        Object obj = vVar.f210811o;
        boolean z16 = false;
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (nVar.f220793g == this.f220779b && nVar.f220791e.what == this.f220778a) {
                z16 = true;
            }
            if (z16) {
                nVar.b();
            }
        }
        return z16;
    }
}
