package com.tencent.mm.ui.chatting.component;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class wf implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bg f188303e;

    public wf(bg bgVar, com.tencent.mm.storage.i8 i8Var) {
        this.f188303e = bgVar;
        this.f188302d = i8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            bg bgVar = this.f188303e;
            bgVar.getClass();
            com.tencent.mm.storage.i8 i8Var = this.f188302d;
            if (nt0.kc.c() - i8Var.getCreateTime() > ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_transfer_revoke_timelimit, 120000L)) {
                tw4.e1.x(bgVar.f186947d.g(), bgVar.f186947d.g().getString(R.string.b5t), "", bgVar.f186947d.q().getString(R.string.f46426vj), new xf(bgVar));
                return;
            }
            String strX1 = i8Var.X1();
            if (strX1 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRevokeComponent", "xml is null", null);
                return;
            }
            rn0.q qVarU = rn0.q.u(strX1);
            if (qVarU == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRevokeComponent", "content is null", null);
                return;
            }
            rn0.n nVar = (rn0.n) qVarU.x(rn0.n.class);
            if (nVar == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRevokeComponent", "piece is null", null);
                return;
            }
            qb0.b0 b0Var = (qb0.b0) bv4.n0.c(qb0.b0.class);
            String str = nVar.f347372c;
            String strV = bgVar.f186947d.v();
            String str2 = qVarU.K0;
            ((pb0.a3) b0Var).getClass();
            com.tencent.mm.plugin.remittance.model.d dVar = new com.tencent.mm.plugin.remittance.model.d(str, strV, str2);
            nx4.c cVar = bgVar.f186947d;
            cVar.S(cVar.g(), null, bgVar.f186947d.q().getString(R.string.b5q), true, true, new yf(bgVar, i8Var, dVar));
            dVar.j().i(new ag(bgVar, i8Var));
        }
    }
}
