package ee5;

/* loaded from: classes11.dex */
public class j implements q {

    /* renamed from: a */
    public final /* synthetic */ Object f220783a;

    /* renamed from: b */
    public final /* synthetic */ o f220784b;

    public j(o oVar, Object obj) {
        this.f220784b = oVar;
        this.f220783a = obj;
    }

    @Override // ee5.q
    public boolean a(v vVar) {
        Object obj;
        Object obj2 = vVar.f210811o;
        boolean z16 = false;
        if (obj2 instanceof n) {
            n nVar = (n) obj2;
            if (nVar.f220793g == this.f220784b && ((obj = this.f220783a) == null || nVar.f220791e.obj == obj)) {
                z16 = true;
            }
            if (z16) {
                nVar.b();
            }
        }
        return z16;
    }
}
