package rs2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import r53.i3;

/* loaded from: classes9.dex */
public class k extends p0 {
    public e2 B;
    public CharSequence C;
    public final j D;

    public k(int i16) {
        super(i16);
        this.D = new j(this);
    }

    @Override // rs2.p0, js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        String strF0;
        super.a(context, eVar, objArr);
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f349119q.f233147g, true);
        if (d3VarN == null) {
            strF0 = es2.n.d(this.f349119q.f233145e);
        } else if (x8.K0(d3VarN.F0())) {
            e2 e2Var = this.B;
            if (e2Var != null) {
                String strI0 = e2Var.I0(this.f349119q.f233147g);
                strF0 = !x8.K0(strI0) ? strI0 : d3VarN.S0();
            } else {
                strF0 = d3VarN.S0();
            }
        } else {
            strF0 = d3VarN.F0();
        }
        if (x8.K0(strF0)) {
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float f16 = com.tencent.mm.plugin.fts.ui.d.f129727d;
        ((w90.e) xVar).getClass();
        this.C = com.tencent.mm.pluginsdk.ui.span.a0.n(context, strF0, f16);
    }

    @Override // rs2.p0, js2.g
    public js2.f i() {
        return this.D;
    }
}
