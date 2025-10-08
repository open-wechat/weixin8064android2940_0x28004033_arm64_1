package iz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;

/* loaded from: classes4.dex */
public class p implements u0 {

    /* renamed from: d */
    public e65.b f275181d;

    /* renamed from: e */
    public long f275182e = -1;

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws UnsupportedEncodingException {
        m2.j("MicroMsg.CloseAALogic", "onSceneEnd, errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 0 || i17 != 0) {
            this.f275181d.a(Boolean.FALSE);
            g0.INSTANCE.idkeyStat(407L, 22L, 1L, false);
            return;
        }
        jz0.e eVar = (jz0.e) n1Var;
        wq4.g gVar = eVar.f284786e;
        m2.j("MicroMsg.CloseAALogic", "closeAA, response.retcode: %s", Integer.valueOf(gVar.f399536d));
        int i18 = gVar.f399536d;
        if (i18 == 0) {
            e65.u.j(this.f275181d, Boolean.TRUE);
            if (!x8.K0(gVar.f399538f)) {
                long j16 = this.f275182e;
                if (j16 > 0 && eVar.f284788g == 3) {
                    o.t(j16, gVar.f399538f);
                }
            }
            g0.INSTANCE.idkeyStat(407L, 21L, 1L, false);
            return;
        }
        if (i18 <= 0 || x8.K0(gVar.f399537e)) {
            this.f275181d.a(Boolean.FALSE);
            g0.INSTANCE.idkeyStat(407L, 23L, 1L, false);
        } else {
            this.f275181d.a(gVar.f399537e);
            g0.INSTANCE.idkeyStat(407L, 11L, 1L, false);
        }
    }
}
