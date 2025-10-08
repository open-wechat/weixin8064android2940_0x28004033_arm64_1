package bf;

import android.view.View;

/* loaded from: classes8.dex */
public final class t1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c2 f14987d;

    /* renamed from: e */
    public final /* synthetic */ int f14988e;

    /* renamed from: f */
    public final /* synthetic */ v1 f14989f;

    /* renamed from: g */
    public final /* synthetic */ int f14990g;

    public t1(c2 c2Var, int i16, v1 v1Var, int i17) {
        this.f14987d = c2Var;
        this.f14988e = i16;
        this.f14989f = v1Var;
        this.f14990g = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c2 c2Var = this.f14987d;
        if (c2Var.f14893w != null) {
            boolean z16 = !c2Var.f14879f.f14868d.isEmpty();
            int i16 = this.f14990g;
            v1 v1Var = this.f14989f;
            int i17 = this.f14988e;
            if (!z16 || i17 > c2Var.f14879f.f14868d.size()) {
                c2.b(c2Var, v1Var.v(i17).f371349a, i16);
            } else {
                c2.b(c2Var, v1Var.v(i17).f371349a, i16);
            }
        }
    }
}
