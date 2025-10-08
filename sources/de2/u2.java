package de2;

import android.content.res.Resources;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.assist.z8;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.trtc.TRTCCloudDef;
import dz0.pa;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.dd;
import qb2.nc;
import qb2.nd;
import wq4.aj1;
import wq4.cr1;
import wq4.ej1;
import wq4.gu1;
import wq4.ih1;
import wq4.jp1;
import wq4.ms1;
import wq4.ns1;
import wq4.or0;
import wq4.p81;
import wq4.v61;
import wq4.w61;
import wq4.yx3;
import x52.nl;
import yc2.p4;
import zd2.c6;

/* loaded from: classes3.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(k4 k4Var) {
        super(7);
        this.f210538d = k4Var;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) throws JSONException, Resources.NotFoundException {
        dd ddVarG;
        xd2.m data;
        LiveConfig liveConfig;
        td2.a aVar;
        int integer;
        LinkedList list;
        LinkedList list2;
        int i16;
        String string;
        long j16;
        vh0.i iVar;
        vh0.g gVar;
        ms1 ms1Var;
        ms1 ms1Var2;
        vo2.d dVar;
        vh0.i iVar2;
        vh0.g gVar2;
        jp1 jp1Var;
        LinkedList list3;
        Object next;
        LinkedList list4;
        LinkedList list5;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        vh0.g liveRoomInfo = (vh0.g) obj5;
        TRTCCloudDef.TRTCParams trtcParams = (TRTCCloudDef.TRTCParams) obj6;
        v61 resp = (v61) obj7;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(liveRoomInfo, "liveRoomInfo");
        kotlin.jvm.internal.o.g(trtcParams, "trtcParams");
        kotlin.jvm.internal.o.g(resp, "resp");
        boolean z16 = ((zd2.l2) this.f210538d.c(zd2.l2.class)).f443923g;
        String str = this.f210538d.f210430f;
        StringBuilder sb6 = new StringBuilder("joinLive success:");
        sb6.append(zBooleanValue);
        sb6.append(", errCode:");
        sb6.append(iIntValue);
        sb6.append(" isDestroyed:");
        td2.a aVar2 = this.f210538d.f389172c;
        sb6.append(aVar2 != null ? Boolean.valueOf(aVar2.isDestroyed()) : null);
        sb6.append(" cliBuff:");
        sb6.append(resp.getString(17));
        sb6.append(", isVerifying:");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        td2.a aVar3 = this.f210538d.f389172c;
        if (!(aVar3 != null && aVar3.isDestroyed()) || z16) {
            k4 k4Var = this.f210538d;
            if (zBooleanValue) {
                k4Var.getClass();
                int i17 = w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
                if (i17 != 0 && i17 != -1) {
                    ah0.v.V(new q(k4Var));
                }
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Fa(((zd2.v0) k4Var.c(zd2.v0.class)).f444185n, ((zd2.x0) k4Var.c(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) k4Var.c(zd2.x0.class)).f444313m);
                ((rd5.t0) rd5.t0.f344539d).h(new nd(((zd2.x0) k4Var.c(zd2.x0.class)).f444317q.getLong(0)), "Finder.LiveExceptionMonitor");
                if (md2.k4.f304092a.A1()) {
                    boolean z17 = resp.getInteger(23) != 1;
                    boolean zA3 = ((c6) k4Var.c(c6.class)).A3();
                    com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "handleJoinLiveWxshopResponse haveBindShop:" + zA3 + ", shopping_not_available:" + resp.getInteger(23) + ", canShowShopEntrance:" + z17, null);
                    if (z17) {
                        if (!zA3) {
                            ((c6) k4Var.c(c6.class)).I3(true);
                            bv4.m mVarC = bv4.n0.c(pa.class);
                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                            pa.v3((pa) mVarC, 14, null, 2, null);
                        }
                        if (k4Var.f210456v == null) {
                            k4Var.A(((c6) k4Var.c(c6.class)).A3());
                        }
                    }
                }
                LinkedList linkedList = new LinkedList();
                ih1 ih1Var = (ih1) resp.getCustom(29);
                LinkedList list6 = ih1Var != null ? ih1Var.getList(0) : null;
                boolean z18 = list6 == null || list6.isEmpty();
                String str2 = k4Var.f210430f;
                if (z18) {
                    p81 p81Var = (p81) resp.getCustom(19);
                    LinkedList list7 = p81Var != null ? p81Var.getList(0) : null;
                    if (list7 == null || list7.isEmpty()) {
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "handleCheerIconsInfo skip, no custom cheer info.", null);
                    } else {
                        StringBuilder sb7 = new StringBuilder("handleCheerIconsInfo custom ad cheer info:");
                        p81 p81Var2 = (p81) resp.getCustom(19);
                        sb7.append((p81Var2 == null || (list2 = p81Var2.getList(0)) == null) ? null : Integer.valueOf(list2.size()));
                        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                        p81 p81Var3 = (p81) resp.getCustom(19);
                        if (p81Var3 != null && (list = p81Var3.getList(0)) != null) {
                            linkedList.addAll(list);
                            ((zd2.v0) k4Var.c(zd2.v0.class)).f444223t3.f443951e = 1;
                            integer = 1;
                        }
                    }
                    integer = 0;
                } else {
                    StringBuilder sb8 = new StringBuilder("handleCheerIconsInfo custom cheer info:");
                    ih1 ih1Var2 = (ih1) resp.getCustom(29);
                    sb8.append((ih1Var2 == null || (list5 = ih1Var2.getList(0)) == null) ? null : Integer.valueOf(list5.size()));
                    com.tencent.mm.sdk.platformtools.m2.j(str2, sb8.toString(), null);
                    ih1 ih1Var3 = (ih1) resp.getCustom(29);
                    if (ih1Var3 == null || (list4 = ih1Var3.getList(0)) == null) {
                        integer = 0;
                    } else {
                        linkedList.addAll(list4);
                        ih1 ih1Var4 = (ih1) resp.getCustom(29);
                        integer = ih1Var4 != null ? ih1Var4.getInteger(2) : 0;
                        ((zd2.v0) k4Var.c(zd2.v0.class)).f444223t3.f443951e = 0;
                    }
                    ih1 ih1Var5 = (ih1) resp.getCustom(29);
                    if (ih1Var5 != null) {
                        ((zd2.v0) k4Var.c(zd2.v0.class)).f444229u3 = new zd2.o0(ih1Var5.getString(4), ih1Var5.getInteger(5));
                    }
                }
                zd2.v0 v0Var = (zd2.v0) k4Var.c(zd2.v0.class);
                ih1 ih1Var6 = (ih1) resp.getCustom(29);
                if (ih1Var6 != null) {
                    i16 = 1;
                    string = ih1Var6.getString(1);
                } else {
                    i16 = 1;
                    string = null;
                }
                v0Var.P6(linkedList, string, integer);
                zd2.l0 l0Var = (zd2.l0) k4Var.c(zd2.l0.class);
                ih1 ih1Var7 = (ih1) resp.getCustom(29);
                zd2.i0 i0Var = new zd2.i0(linkedList, ih1Var7 != null ? ih1Var7.getString(i16) : null, integer);
                ih1 ih1Var8 = (ih1) resp.getCustom(29);
                l0Var.B3(i0Var, ih1Var8 != null ? ih1Var8.getList(3) : null);
                av avVar = k4Var.f210454t;
                if (avVar != null) {
                    avVar.C1(((zd2.v0) k4Var.c(zd2.v0.class)).f444223t3.f443948b);
                }
                n6 n6Var = k4Var.f210458x;
                if (n6Var != null) {
                    n6Var.t1(((zd2.v0) k4Var.c(zd2.v0.class)).f444223t3.f443949c);
                }
                w61 w61Var = (w61) resp.getCustom(85);
                if (w61Var != null && (list3 = w61Var.getList(14)) != null) {
                    zd2.x0 x0Var = (zd2.x0) k4Var.c(zd2.x0.class);
                    nl nlVar = nl.f420402a;
                    if (((Boolean) ((q32.a) ((oh5.n) nl.f420521o6).getValue()).p()).booleanValue()) {
                        Iterator it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (((gu1) next).getInteger(0) == 2) {
                                break;
                            }
                        }
                        gu1 gu1Var = (gu1) next;
                        if (gu1Var != null) {
                            int integer2 = gu1Var.getInteger(3);
                            Pattern pattern = ah0.v.f3296a;
                            gu1Var.set(3, Integer.valueOf(integer2 & (-9)));
                        }
                    }
                    x0Var.F = list3;
                }
                ((zd2.v0) k4Var.c(zd2.v0.class)).U3.f422782a.clear();
                ((zd2.v0) k4Var.c(zd2.v0.class)).U3.f422782a.addAll(resp.getList(18));
                ((zd2.v0) k4Var.c(zd2.v0.class)).U3.f422783b = resp.getString(17);
                ((zd2.v0) k4Var.c(zd2.v0.class)).P5(true);
                if (((zd2.x0) k4Var.c(zd2.x0.class)).f444319s == null) {
                    ((zd2.x0) k4Var.c(zd2.x0.class)).a4(new vh0.i(trtcParams, liveRoomInfo, new vh0.h("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI")));
                } else {
                    vh0.i iVar3 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444319s;
                    if (iVar3 != null) {
                        iVar3.f381703a = trtcParams;
                    }
                    vh0.i iVar4 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444319s;
                    if (iVar4 != null) {
                        iVar4.f381704b = liveRoomInfo;
                    }
                    vh0.i iVar5 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444319s;
                    if (iVar5 != null) {
                        iVar5.f381705c = new vh0.h("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI");
                    }
                }
                vh0.i iVar6 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444319s;
                if (iVar6 != null) {
                    iVar6.f381707e = Long.valueOf(((zd2.x0) k4Var.c(zd2.x0.class)).f444313m);
                }
                vh0.i iVar7 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444319s;
                if (iVar7 != null) {
                    th0.q qVar = k4Var.f389174e;
                    if (qVar != null) {
                        sh0.h.j(qVar, iVar7, false, ((Number) ((o32.g) ((oh5.n) nl.f420527p4).getValue()).p()).intValue() == 0, 2, null);
                    }
                    u8.c(u8.f97112a, y8.f97233y.f97187b, null, false, false, 14, null);
                    md2.k4.f304092a.c3(k4Var.f389174e);
                    th0.q qVar2 = k4Var.f389174e;
                    if (qVar2 != null) {
                        qVar2.C(new e0(k4Var, resp));
                    }
                }
                td2.a aVar4 = k4Var.f389172c;
                if (aVar4 != null) {
                    md2.k4.f304092a.E2(k4Var.f389186a, aVar4);
                }
                tb2.e eVar = tb2.e.f363001m;
                if (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) {
                    th0.q qVar3 = k4Var.f389174e;
                    j16 = (qVar3 == null || (iVar = qVar3.C) == null || (gVar = iVar.f381704b) == null) ? -1L : gVar.f381682b;
                } else {
                    j16 = jp1Var.getLong(0);
                }
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h4 h4Var = yc2.h0.f433913i;
                p4 p4Var = h4Var.T;
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strS = fx1.b.s(j16);
                kotlin.jvm.internal.o.f(strS, "long2UnsignedString(...)");
                p4Var.getClass();
                p4Var.f434248a = strS;
                tb2.e eVar2 = tb2.e.f363001m;
                long j17 = ((zd2.x0) (eVar2 != null ? eVar2.a(zd2.x0.class) : k4Var.c(zd2.x0.class))).f444313m;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                p4 p4Var2 = h4Var.T;
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strS2 = fx1.b.s(j17);
                kotlin.jvm.internal.o.f(strS2, "long2UnsignedString(...)");
                p4Var2.getClass();
                p4Var2.f434249b = strS2;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                h4Var.T.f434251d = System.currentTimeMillis();
                q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                int integer3 = bVarV2 != null ? bVarV2.D0().getInteger(20) : 0;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                h4Var.T.f434253f = integer3;
                JSONObject jSONObject = new JSONObject();
                th0.q qVar4 = k4Var.f389174e;
                jSONObject.put("liveid", (qVar4 == null || (iVar2 = qVar4.C) == null || (gVar2 = iVar2.f381704b) == null) ? -1L : gVar2.f381682b);
                nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                long j18 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444313m;
                ((mz.m) rVar).getClass();
                jSONObject.put("feedid", fx1.b.s(j18));
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar = (qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 12L, jSONObject.toString(), null, 4, null);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Sa(yc2.t1.f434527e);
                z8.f97265d = kc.a();
                yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                String strValueOf = String.valueOf(((zd2.x0) k4Var.c(zd2.x0.class)).f444317q.getLong(0));
                long j19 = ((zd2.v0) k4Var.c(zd2.v0.class)).O4 ? 4L : 1L;
                b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) k4Var.c(zd2.v0.class)).f444185n);
                h0Var.jd(strValueOf, j19, s1VarB != null ? s1VarB.G0() : null, true);
                ah0.v.T(200L, new f0(k4Var));
                td2.a aVar5 = k4Var.f389172c;
                if (aVar5 != null) {
                    jp1 jp1Var2 = (jp1) resp.getCustom(3);
                    aVar5.processFinderLiveLayerShowInfo(jp1Var2 != null ? (cr1) jp1Var2.getCustom(25) : null);
                }
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                qa.w4((qa) mVarC3, yc2.r1.f434423e, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
                td2.a aVar6 = k4Var.f389172c;
                if (aVar6 != null && (dVar = (vo2.d) aVar6.business(vo2.d.class)) != null) {
                    dVar.D3(new m(k4Var));
                }
                com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = k4Var.N;
                if (s3Var != null) {
                    s3Var.E1();
                }
                zd2.v0 v0Var2 = (zd2.v0) k4Var.c(zd2.v0.class);
                or0 or0Var = (or0) resp.getCustom(24);
                v0Var2.f444159h5 = or0Var != null ? or0Var.getString(1) : null;
                ((h62.g) k4Var.c(h62.g.class)).B3();
                md2.k4.f304092a.w(k4Var.f389171b, k4Var.f389186a, k4Var.f389172c);
                zd2.v0 v0Var3 = (zd2.v0) k4Var.c(zd2.v0.class);
                ej1 ej1Var = (ej1) resp.getCustom(68);
                v0Var3.I4 = ej1Var != null && ah0.v.z(ej1Var.getLong(0), 65536L);
                q7 q7Var = k4Var.M;
                if (q7Var != null) {
                    boolean z19 = ((zd2.v0) k4Var.c(zd2.v0.class)).I4;
                    com.tencent.mm.plugin.finder.live.view.d2 d2Var = q7Var.S;
                    if (d2Var == null) {
                        kotlin.jvm.internal.o.o("finderLiveApplyLinkAnchorView");
                        throw null;
                    }
                    d2Var.o(z19);
                }
                zd2.d4 d4Var = (zd2.d4) k4Var.c(zd2.d4.class);
                ns1 ns1Var = (ns1) resp.getCustom(4);
                d4Var.f443720y0 = (ns1Var == null || (ms1Var2 = (ms1) ns1Var.getCustom(16)) == null) ? 0 : ms1Var2.getInteger(2);
                zd2.d4 d4Var2 = (zd2.d4) k4Var.c(zd2.d4.class);
                ns1 ns1Var2 = (ns1) resp.getCustom(4);
                d4Var2.f443695l1 = (ns1Var2 == null || (ms1Var = (ms1) ns1Var2.getCustom(16)) == null) ? 0 : ms1Var.getInteger(3);
            } else {
                q7 q7Var2 = k4Var.M;
                if (q7Var2 != null) {
                    com.tencent.mm.plugin.finder.live.view.d2 d2Var2 = q7Var2.S;
                    if (d2Var2 == null) {
                        kotlin.jvm.internal.o.o("finderLiveApplyLinkAnchorView");
                        throw null;
                    }
                    d2Var2.o(false);
                }
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                if (k0Var != null && (data = k0Var.getData()) != null && (liveConfig = data.f422690d) != null) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).Fa(liveConfig.f64545m, liveConfig.f64540e, liveConfig.f64551s);
                }
                u8 u8Var = u8.f97112a;
                String str3 = y8.f97232x.f97187b;
                yx3 yx3Var = new yx3();
                yx3Var.set(1, Integer.valueOf(iIntValue));
                yx3Var.set(2, errMsg);
                u8.c(u8Var, str3, j42.b.a(yx3Var), false, true, 4, null);
                if (iIntValue != -100038 && (ddVarG = k4Var.g()) != null) {
                    dd.d(ddVarG, 0, new g0(k4Var), 1, null);
                }
                k4Var.z(iIntValue2, iIntValue, errMsg, null, (aj1) resp.getCustom(25));
            }
            k4 k4Var2 = this.f210538d;
            k4Var2.getClass();
            ah0.v.V(new s3(k4Var2));
            if (((Boolean) ((q32.a) ((oh5.n) nl.U2).getValue()).p()).booleanValue() && (aVar = this.f210538d.f389172c) != null) {
                aVar.postDelayed(t2.f210526d, 3000L);
            }
            if (!((zd2.x0) this.f210538d.c(zd2.x0.class)).S3()) {
                if (ah0.v.y(((zd2.v0) this.f210538d.c(zd2.v0.class)).f444195p, 8192)) {
                    ((zd2.z0) this.f210538d.c(zd2.z0.class)).K3(1);
                } else {
                    ((zd2.z0) this.f210538d.c(zd2.z0.class)).K3(0);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
