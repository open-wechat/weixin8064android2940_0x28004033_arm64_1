package n13;

import com.tencent.mm.modelbase.l;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.modelbase.i f308198a;

    /* renamed from: b, reason: collision with root package name */
    public df5 f308199b;

    /* renamed from: c, reason: collision with root package name */
    public yf5 f308200c;

    public ma5.g a(a65.a aVar) {
        f();
        this.f308200c = b();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        this.f308198a = iVar;
        df5 df5Var = this.f308199b;
        yf5 yf5Var = this.f308200c;
        if (df5Var == null || yf5Var == null) {
            StringBuilder sb6 = new StringBuilder("CgiBase called withoud req or resp req?[");
            sb6.append(df5Var == null);
            sb6.append("] resp?[");
            sb6.append(yf5Var == null);
            sb6.append("]");
            throw new IllegalStateException(sb6.toString());
        }
        l lVar = new l();
        lVar.f66577d = c();
        lVar.f66576c = d();
        lVar.f66574a = df5Var;
        lVar.f66575b = yf5Var;
        iVar.k(lVar.a());
        ma5.g gVarJ = this.f308198a.j();
        gVarJ.K(new a(this));
        return gVarJ.s(aVar);
    }

    public abstract yf5 b();

    public abstract int c();

    public abstract String d();

    public void e() {
    }

    public void f() {
    }
}
