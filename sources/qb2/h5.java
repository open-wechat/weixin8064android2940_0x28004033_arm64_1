package qb2;

import android.os.Bundle;
import com.tencent.trtc.TRTCCloudDef;
import wq4.jp1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.u {

    /* renamed from: d */
    public final /* synthetic */ di5.t f334450d;

    /* renamed from: e */
    public final /* synthetic */ n5 f334451e;

    /* renamed from: f */
    public final /* synthetic */ tb2.e f334452f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(di5.t tVar, n5 n5Var, tb2.e eVar) {
        super(7);
        this.f334450d = tVar;
        this.f334451e = n5Var;
        this.f334452f = eVar;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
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
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "joinLive success:" + zBooleanValue + ", errCode:" + iIntValue + " cliBuff:" + resp.getString(17), null);
        this.f334450d.I(Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), errMsg, new Bundle(), null);
        if (zBooleanValue) {
            n5 n5Var = this.f334451e;
            n5Var.getClass();
            boolean zA1 = md2.k4.f304092a.A1();
            tb2.e eVar = this.f334452f;
            if (zA1) {
                boolean z16 = resp.getInteger(23) != 1;
                boolean zA3 = ((zd2.c6) eVar.a(zd2.c6.class)).A3();
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "handleJoinLiveWxshopResponse haveBindShop:" + zA3 + ", shopping_not_available:" + resp.getInteger(23) + ", canShowShopEntrance:" + z16, null);
                if (z16 && !zA3) {
                    ((zd2.c6) eVar.a(zd2.c6.class)).I3(true);
                }
                bv4.m mVarC = bv4.n0.c(dz0.pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                dz0.pa.v3((dz0.pa) mVarC, 14, null, 2, null);
            }
            ((zd2.v0) eVar.a(zd2.v0.class)).U3.f422782a.clear();
            ((zd2.v0) eVar.a(zd2.v0.class)).U3.f422782a.addAll(resp.getList(18));
            ((zd2.v0) eVar.a(zd2.v0.class)).U3.f422783b = resp.getString(17);
            ((zd2.v0) eVar.a(zd2.v0.class)).P5(true);
            if (((zd2.x0) eVar.a(zd2.x0.class)).f444319s == null) {
                ((zd2.x0) eVar.a(zd2.x0.class)).a4(new vh0.i(trtcParams, liveRoomInfo, new vh0.h("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI")));
            } else {
                vh0.i iVar = ((zd2.x0) eVar.a(zd2.x0.class)).f444319s;
                if (iVar != null) {
                    iVar.f381703a = trtcParams;
                }
                vh0.i iVar2 = ((zd2.x0) eVar.a(zd2.x0.class)).f444319s;
                if (iVar2 != null) {
                    iVar2.f381704b = liveRoomInfo;
                }
                vh0.i iVar3 = ((zd2.x0) eVar.a(zd2.x0.class)).f444319s;
                if (iVar3 != null) {
                    iVar3.f381705c = new vh0.h("com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI");
                }
            }
            n5Var.f334662b.set(0, Integer.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getInteger(4)));
            n5Var.f334662b.set(1, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
            nc ncVar = nc.f334681a;
            ncVar.D();
            jp1 jp1Var = (jp1) resp.getCustom(3);
            ncVar.v(0L, jp1Var != null ? jp1Var.getLong(0) : 0L);
        }
        return oh5.f0.f319900a;
    }
}
