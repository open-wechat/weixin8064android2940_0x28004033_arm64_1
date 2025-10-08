package nz4;

import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f315768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f315769b;

    public v0(j1 j1Var) {
        this.f315769b = j1Var;
        Button buttonB = j1Var.J3().b();
        hl.v vVarJ3 = j1Var.J3();
        if (vVarJ3.f263005r == null) {
            vVarJ3.f263005r = (TextView) vVarJ3.f262988a.findViewById(R.id.f40727d35);
        }
        TextView textView = vVarJ3.f263005r;
        jy4.e eVarI3 = j1Var.I3();
        this.f315768a = new t0(buttonB, textView, eVarI3 != null ? eVarI3.f284737i : null, j1Var.J3());
    }

    public final void a() {
        j1 j1Var = this.f315769b;
        hl.v vVarJ3 = j1Var.J3();
        vVarJ3.a().setVisibility(0);
        jy4.e eVarI3 = j1Var.I3();
        if ((eVarI3 != null ? eVarI3.f284748w : null) != null) {
            vVarJ3.j().setVisibility(0);
            if (j1Var.K3()) {
                vVarJ3.n().setVisibility(0);
                vVarJ3.j().setText(j1Var.getString(R.string.ndf));
                ft4.f fVarD3 = j1Var.D3();
                if (fVarD3 != null) {
                    jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196541h);
                    nVar.f284759c = true;
                    fVarD3.v(nVar);
                }
            } else {
                vVarJ3.j().setText(j1Var.getString(R.string.nde));
            }
        }
        jy4.e eVarI32 = j1Var.I3();
        if (eVarI32 != null && eVarI32.N) {
            vVarJ3.a().setEnabled(false);
            vVarJ3.l().setVisibility(0);
        }
        ft4.f fVarD32 = j1Var.D3();
        if (fVarD32 != null) {
            jy4.n nVar2 = new jy4.n(com.tencent.mm.ui.report.l.f196543m);
            nVar2.f284759c = true;
            nVar2.f284763k = com.tencent.mm.ui.report.h.f196504g;
            fVarD32.v(nVar2);
        }
    }
}
