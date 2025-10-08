package ty2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import nt0.n8;

/* loaded from: classes13.dex */
public abstract class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public a f368056d;

    /* renamed from: e, reason: collision with root package name */
    public g f368057e;

    public void c() {
        for (int i16 : d()) {
            n8.e().s(i16, this);
        }
        this.f368056d = null;
        g();
    }

    public abstract int[] d();

    public abstract int e();

    public void f() {
        for (int i16 : d()) {
            n8.e().a(i16, this);
        }
        h();
    }

    public abstract void g();

    public abstract void h();

    public abstract void i(g gVar);

    public void j(g gVar) {
        e();
        this.f368057e = gVar;
        i(gVar);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        e();
        if (i16 == 0 && i17 == 0) {
            a aVar = this.f368056d;
            if (aVar != null) {
                aVar.b(e(), n1Var, i16, i17);
                return;
            }
            return;
        }
        a aVar2 = this.f368056d;
        if (aVar2 != null) {
            aVar2.a(e(), n1Var, i16, i17);
        }
    }
}
