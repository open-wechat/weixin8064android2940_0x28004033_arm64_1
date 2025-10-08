package iz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.fl4;

/* loaded from: classes7.dex */
public class i implements u0 {

    /* renamed from: d */
    public fl4 f275170d;

    /* renamed from: e */
    public boolean f275171e;

    /* renamed from: f */
    public e65.b f275172f;

    public i(String str, String str2) {
    }

    public int a() {
        j1.i();
        return ((Integer) j1.u().d().m(y2.USERINFO_AA_MAX_PAYER_NUM_INT, 20)).intValue();
    }

    public long b() {
        j1.i();
        return ((Long) j1.u().d().m(y2.USERINFO_AA_MAX_PER_AMOUNT_LONG, 200000L)).longValue();
    }

    public int c() {
        j1.i();
        return ((Integer) j1.u().d().m(y2.USERINFO_AA_MAX_TOTAL_USER_NUM_INT, 20)).intValue();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.AAOperationData", "get AAOperation, onSceneEnd, errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 0 || i17 != 0) {
            e65.u.b().a(Boolean.FALSE);
            g0.INSTANCE.idkeyStat(407L, 34L, 1L, false);
            return;
        }
        wq4.s sVar = ((jz0.i) n1Var).f284805e;
        m2.j("MicroMsg.AAOperationData", "get AAOperation data, retCode: %s, retMsg: %s, max_payer_num: %s, max_receiver_num: %s, max_total_num: %s, max_total_amount: %s, max_per_amount: %s, notice: %s, notice_url: %s,response.default_mod:%s", Integer.valueOf(sVar.f409465d), sVar.f409466e, Integer.valueOf(sVar.f409467f), Integer.valueOf(sVar.f409468g), Integer.valueOf(sVar.f409469h), Long.valueOf(sVar.f409470i), Long.valueOf(sVar.f409471m), sVar.f409472n, sVar.f409473o, Integer.valueOf(sVar.f409474p));
        if (sVar.f409465d != 0) {
            e65.u.b().a(Boolean.FALSE);
            g0.INSTANCE.idkeyStat(407L, 35L, 1L, false);
            return;
        }
        j1.i();
        j1.u().d().x(y2.USERINFO_AA_MAX_PAYER_NUM_INT, Integer.valueOf(sVar.f409467f));
        j1.i();
        j1.u().d().x(y2.USERINFO_AA_MAX_RECEIVER_NUM_INT, Integer.valueOf(sVar.f409468g));
        j1.i();
        j1.u().d().x(y2.USERINFO_AA_MAX_TOTAL_USER_NUM_INT, Integer.valueOf(sVar.f409469h));
        j1.i();
        j1.u().d().x(y2.USERINFO_AA_MAX_TOTAL_AMOUNT_LONG, Long.valueOf(sVar.f409470i));
        j1.i();
        j1.u().d().x(y2.USERINFO_AA_MAX_PER_AMOUNT_LONG, Long.valueOf(sVar.f409471m));
        j1.i();
        j1.u().d().x(y2.USERINFO_AA_DEFAULT_INT, Integer.valueOf(sVar.f409474p));
        i iVar = new i(sVar.f409473o, sVar.f409472n);
        iVar.f275170d = sVar.f409475q;
        iVar.f275171e = sVar.f409476r;
        g0.INSTANCE.idkeyStat(407L, 33L, 1L, false);
        e65.u.j(this.f275172f, iVar);
    }
}
