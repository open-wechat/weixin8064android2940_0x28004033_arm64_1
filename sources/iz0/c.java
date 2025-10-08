package iz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.d0;

/* loaded from: classes4.dex */
public class c implements u0 {

    /* renamed from: d */
    public e65.b f275160d;

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.AAGetPaylistDetailLogic", "onSceneEnd, errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 0 || i17 != 0) {
            e65.b bVar = this.f275160d;
            if (bVar != null) {
                bVar.a(Boolean.FALSE);
            }
            g0.INSTANCE.idkeyStat(407L, 7L, 1L, false);
            return;
        }
        d0 d0Var = ((jz0.k) n1Var).f284811e;
        m2.j("MicroMsg.AAGetPaylistDetailLogic", "AAQueryDetailRes, onSceneEnd, retCode: %s", Integer.valueOf(d0Var.f396914d));
        int i18 = d0Var.f396914d;
        if (i18 == 0) {
            e65.u.j(this.f275160d, d0Var);
            g0.INSTANCE.idkeyStat(407L, 6L, 1L, false);
            kz0.c cVarG0 = fz0.e.aa().G0(d0Var.f396916f);
            if (cVarG0 != null) {
                cVarG0.field_status = d0Var.f396924q;
                fz0.e.aa().replace(cVarG0);
                return;
            }
            return;
        }
        wq4.a aVar = d0Var.G;
        if (aVar != null && aVar.f394322d == 1) {
            this.f275160d.a(aVar);
        } else if (i18 <= 0 || x8.K0(d0Var.f396915e)) {
            this.f275160d.a(Boolean.FALSE);
        } else {
            this.f275160d.a(d0Var.f396915e);
        }
        g0.INSTANCE.idkeyStat(407L, 8L, 1L, false);
    }
}
