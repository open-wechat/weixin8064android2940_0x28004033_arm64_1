package iz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class l implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public e65.b f275176d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f275177e = false;

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.AAPayLogic", "AAPayLogic, onSceneEnd, errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f275177e = false;
        if (i16 != 0 || i17 != 0) {
            e65.b bVar = this.f275176d;
            if (bVar != null) {
                bVar.a(Boolean.FALSE);
            }
            g0.INSTANCE.idkeyStat(407L, 10L, 1L, false);
            return;
        }
        wq4.v vVar = ((jz0.j) n1Var).f284808e;
        m2.j("MicroMsg.AAPayLogic", "AAPayLogic, onSceneEnd, retcode: %s, retmsg: %s", Integer.valueOf(vVar.f412123d), vVar.f412124e);
        if (vVar.f412123d == 0) {
            e65.u.j(this.f275176d, vVar);
            g0.INSTANCE.idkeyStat(407L, 9L, 1L, false);
            return;
        }
        if (this.f275176d != null) {
            wq4.a aVar = vVar.f412129m;
            if (aVar != null && aVar.f394322d == 1 && !x8.K0(aVar.f394326h) && !x8.K0(vVar.f412129m.f394324f) && !x8.K0(vVar.f412129m.f394325g) && !x8.K0(vVar.f412129m.f394323e)) {
                this.f275176d.a(vVar.f412129m);
            } else if (vVar.f412123d <= 0 || x8.K0(vVar.f412124e)) {
                this.f275176d.a(Boolean.FALSE);
            } else {
                this.f275176d.a(vVar.f412124e);
            }
        }
        g0.INSTANCE.idkeyStat(407L, 11L, 1L, false);
    }
}
