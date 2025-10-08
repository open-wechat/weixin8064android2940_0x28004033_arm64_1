package g4;

import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class l2 extends n2 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f235913a;

    public l2() {
        this.f235913a = new WindowInsets.Builder();
    }

    @Override // g4.n2
    public v2 b() {
        a();
        v2 v2VarH = v2.h(this.f235913a.build(), null);
        v2VarH.f235962a.q(null);
        return v2VarH;
    }

    @Override // g4.n2
    public void c(x3.d dVar) {
        this.f235913a.setStableInsets(dVar.c());
    }

    @Override // g4.n2
    public void d(x3.d dVar) {
        this.f235913a.setSystemWindowInsets(dVar.c());
    }

    public l2(v2 v2Var) {
        WindowInsets.Builder builder;
        super(v2Var);
        WindowInsets windowInsetsG = v2Var.g();
        if (windowInsetsG != null) {
            builder = new WindowInsets.Builder(windowInsetsG);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f235913a = builder;
    }
}
