package iz0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes10.dex */
public class t implements u0 {

    /* renamed from: d */
    public boolean f275188d = false;

    /* renamed from: e */
    public int f275189e = 0;

    /* renamed from: f */
    public Map f275190f;

    /* renamed from: g */
    public e65.b f275191g;

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.LaunchAALogic", "onSceneEnd, errType: %s, errCode: %s, scene: %s, mode: %s", Integer.valueOf(i16), Integer.valueOf(i17), n1Var, Integer.valueOf(this.f275189e));
        if (n1Var.getType() == 1624) {
            this.f275188d = false;
            if (i16 != 0 || i17 != 0) {
                e65.b bVar = this.f275191g;
                if (bVar != null) {
                    bVar.a(Boolean.FALSE);
                }
                g0.INSTANCE.idkeyStat(407L, 1L, 1L, false);
                return;
            }
            jz0.f fVar = (jz0.f) n1Var;
            wq4.j jVar = fVar.f284791f;
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(jVar.f401994d);
            objArr[1] = jVar.f401995e;
            objArr[2] = Boolean.valueOf(jVar.f401997g == null);
            objArr[3] = jVar.f401996f;
            m2.j("MicroMsg.LaunchAALogic", "launchAAByMoney, onSceneEnd, retCode: %s, retmsg: %s, msgXml==null: %s, billNo: %s", objArr);
            int i18 = jVar.f401994d;
            if (i18 == 0) {
                String str2 = jVar.f401997g;
                String str3 = fVar.f284793h;
                if (str2 != null) {
                    o.p(jVar.f401996f, str3, str2);
                    e65.u.j(this.f275191g, Boolean.TRUE);
                } else {
                    o.m(jVar.f401996f, false, 0L);
                    e65.u.j(this.f275191g, Boolean.TRUE);
                }
                o.b(str3);
                g0.INSTANCE.idkeyStat(407L, 0L, 1L, false);
                return;
            }
            e65.b bVar2 = this.f275191g;
            if (bVar2 != null) {
                if (i18 > 0) {
                    wq4.g0 g0Var = jVar.f401998h;
                    if (g0Var == null || g0Var.f399539d <= 0) {
                        wq4.a aVar = jVar.f401999i;
                        if (aVar != null && aVar.f394322d == 1 && !x8.K0(aVar.f394326h) && !x8.K0(jVar.f401999i.f394324f) && !x8.K0(jVar.f401999i.f394325g) && !x8.K0(jVar.f401999i.f394323e)) {
                            this.f275191g.a(jVar.f401999i);
                        } else if (x8.K0(jVar.f401995e)) {
                            this.f275191g.a(Boolean.FALSE);
                        } else {
                            this.f275191g.a(jVar.f401995e);
                        }
                    } else {
                        bVar2.a(g0Var);
                    }
                } else {
                    bVar2.a(Boolean.FALSE);
                }
            }
            g0.INSTANCE.idkeyStat(407L, 2L, 1L, false);
            return;
        }
        if (n1Var.getType() == 1655) {
            this.f275188d = false;
            if (i16 != 0 || i17 != 0) {
                e65.b bVar3 = this.f275191g;
                if (bVar3 != null) {
                    bVar3.a(Boolean.FALSE);
                }
                g0.INSTANCE.idkeyStat(407L, 4L, 1L, false);
                return;
            }
            jz0.g gVar = (jz0.g) n1Var;
            wq4.n nVar = gVar.f284796f;
            Object[] objArr2 = new Object[3];
            objArr2[0] = Integer.valueOf(nVar.f405287d);
            objArr2[1] = nVar.f405288e;
            objArr2[2] = Boolean.valueOf(nVar.f405290g == null);
            m2.j("MicroMsg.LaunchAALogic", "launchAAByPerson, onSceneEnd, retCode: %s, retmsg: %s, msgxml==null: %s", objArr2);
            String str4 = nVar.f405289f;
            int i19 = nVar.f405287d;
            if (i19 == 0) {
                String str5 = nVar.f405290g;
                String str6 = gVar.f284798h;
                if (str5 != null) {
                    o.p(str4, str6, str5);
                    e65.u.j(this.f275191g, Boolean.TRUE, nVar.f405289f);
                } else {
                    o.m(str4, false, 0L);
                    e65.u.j(this.f275191g, Boolean.TRUE, nVar.f405289f);
                }
                o.b(str6);
                g0.INSTANCE.idkeyStat(407L, 3L, 1L, false);
                return;
            }
            if (i19 > 0) {
                wq4.g0 g0Var2 = nVar.f405291h;
                if (g0Var2 == null || g0Var2.f399539d <= 0) {
                    wq4.a aVar2 = nVar.f405292i;
                    if (aVar2 != null && aVar2.f394322d == 1 && !x8.K0(aVar2.f394326h) && !x8.K0(nVar.f405292i.f394324f) && !x8.K0(nVar.f405292i.f394325g) && !x8.K0(nVar.f405292i.f394323e)) {
                        this.f275191g.a(nVar.f405292i);
                    } else if (x8.K0(nVar.f405288e)) {
                        this.f275191g.a(Boolean.FALSE);
                    } else {
                        this.f275191g.a(nVar.f405288e);
                    }
                } else {
                    this.f275191g.a(g0Var2);
                }
            } else {
                this.f275191g.a(Boolean.FALSE);
            }
            g0.INSTANCE.idkeyStat(407L, 5L, 1L, false);
            return;
        }
        if (n1Var.getType() == 2831) {
            this.f275188d = false;
            if (i16 != 0 || i17 != 0) {
                e65.b bVar4 = this.f275191g;
                if (bVar4 != null) {
                    bVar4.a(Boolean.FALSE);
                }
                g0.INSTANCE.idkeyStat(407L, 4L, 1L, false);
                return;
            }
            jz0.h hVar = (jz0.h) n1Var;
            wq4.l lVar = hVar.f284801f;
            Object[] objArr3 = new Object[3];
            objArr3[0] = Integer.valueOf(lVar.f403629d);
            objArr3[1] = lVar.f403630e;
            objArr3[2] = Boolean.valueOf(lVar.f403632g == null);
            m2.j("MicroMsg.LaunchAALogic", "launchAAByPersonCustomize, onSceneEnd, retCode: %s, retmsg: %s, msgxml==null: %s", objArr3);
            m2.j("MicroMsg.LaunchAALogic", "launchAAByPersonCustomize, onSceneEnd, retMsg: %s, billNo: %s", lVar.f403630e, lVar.f403631f);
            int i26 = lVar.f403629d;
            if (i26 == 0) {
                String str7 = lVar.f403632g;
                String str8 = hVar.f284803h;
                if (str7 != null) {
                    o.p(lVar.f403631f, str8, str7);
                    e65.u.j(this.f275191g, Boolean.TRUE, lVar.f403631f);
                } else {
                    o.m(lVar.f403631f, false, 0L);
                    e65.u.j(this.f275191g, Boolean.TRUE, lVar.f403631f);
                }
                o.b(str8);
                g0.INSTANCE.idkeyStat(407L, 3L, 1L, false);
                return;
            }
            if (i26 > 0) {
                wq4.g0 g0Var3 = lVar.f403633h;
                if (g0Var3 == null || g0Var3.f399539d <= 0) {
                    wq4.a aVar3 = lVar.f403634i;
                    if (aVar3 != null && aVar3.f394322d == 1 && !x8.K0(aVar3.f394326h) && !x8.K0(lVar.f403634i.f394324f) && !x8.K0(lVar.f403634i.f394325g) && !x8.K0(lVar.f403634i.f394323e)) {
                        this.f275191g.a(lVar.f403634i);
                    } else if (x8.K0(lVar.f403630e)) {
                        this.f275191g.a(Boolean.FALSE);
                    } else {
                        this.f275191g.a(lVar.f403630e);
                    }
                } else {
                    this.f275191g.a(g0Var3);
                }
            } else {
                this.f275191g.a(Boolean.FALSE);
            }
            g0.INSTANCE.idkeyStat(407L, 5L, 1L, false);
        }
    }
}
