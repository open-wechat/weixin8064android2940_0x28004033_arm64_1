package vz1;

import com.tencent.mm.autogen.events.WebviewReportPublisherIdEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.v20;
import wq4.bm0;
import wq4.lm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class i4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f387350d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f387351e = null;

    /* renamed from: f */
    public final d2 f387352f;

    public i4(d2 d2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.NetSceneAddFav", "NetSceneAddFavItem %s", Long.valueOf(d2Var.field_localId));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.w3();
        lVar.f66575b = new wq4.x3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addfavitem";
        lVar.f66577d = 401;
        lVar.f66578e = 193;
        lVar.f66579f = 1000000193;
        this.f387350d = lVar.a();
        this.f387352f = d2Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f387350d;
        wq4.w3 w3Var = (wq4.w3) oVar.f66620a.f66594a;
        d2 d2Var = this.f387352f;
        w3Var.f413106d = nt0.v1.a(d2Var.field_xml, System.currentTimeMillis());
        w3Var.f413107e = d2Var.field_type;
        w3Var.f413108f = d2Var.field_sourceType;
        if (!x8.K0(d2Var.field_transferCtx)) {
            w3Var.f413111i = d2Var.field_transferCtx;
        }
        d2Var.field_xml = d2.O0(d2Var);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
        w3Var.f413110h = d2Var.field_xml;
        w3Var.f413109g = d2Var.field_sourceId;
        d2Var.F0("MicroMsg.Fav.NetSceneAddFav", d2.f387298z1);
        this.f387351e = u0Var;
        w3Var.f413112m = d2Var.field_subType;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.NetSceneAddFav", "ADD FavItem, sourceId:%s localId:%d favId:%d transferCtx:%s ext:%s xml:%s targetID:%d type = %d subType = %d", d2Var.field_sourceId, Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id), d2Var.field_transferCtx, d2Var.field_ext, d2Var.field_xml, Integer.valueOf(d2Var.field_targetID), Integer.valueOf(d2Var.field_type), Integer.valueOf(d2Var.field_subType));
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 401;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        tl0 tl0Var;
        lm0 lm0Var;
        String str2;
        bm0 bm0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.NetSceneAddFav", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        d2 d2Var = this.f387352f;
        r1.e(d2Var.field_localId, i17, i18, i18 == 0, 0);
        r1.b();
        int i19 = 4;
        if (i17 == 4 && i18 != 0) {
            r1.f(10001, i18, str);
        }
        if ((i17 == 0 && i18 == 0) || i18 == -400) {
            wq4.x3 x3Var = (wq4.x3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.NetSceneAddFav", "fav id %d, local id %d, itemStatus %d, update seq %d", Integer.valueOf(x3Var.f413964d), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_itemStatus), Integer.valueOf(x3Var.f413965e));
            d2Var.field_id = x3Var.f413964d;
            d2Var.field_localSeq = x3Var.f413965e;
            if (d2Var.field_itemStatus == 12) {
                d2Var.field_itemStatus = 13;
            }
            if (d2Var.field_itemStatus == 9) {
                d2Var.field_itemStatus = 10;
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().U5(d2Var.field_localId);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10659, 0, Integer.valueOf(d2Var.field_type), 0, Long.valueOf(o1.K(d2Var)), Long.valueOf(f2.a(d2Var.field_localId)));
            }
            d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().z7(x3Var.f413964d);
            if (d2VarZ7 != null) {
                d2Var.field_updateSeq = d2VarZ7.field_updateSeq;
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().c1(d2VarZ7);
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Pa().a(d2VarZ7, "", 30, 2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.NetSceneAddFav", "onGYNetEnd aleady exist, delete old info, favId:%d", Integer.valueOf(d2VarZ7.field_id));
            }
            nt0.i2 i2VarE = nt0.k2.d().e(d2Var.field_sessionId);
            if (!x8.K0(d2Var.field_sessionId) && d2Var.field_type == 5 && i2VarE != null) {
                WebviewReportPublisherIdEvent webviewReportPublisherIdEvent = new WebviewReportPublisherIdEvent();
                String strF = i2VarE.f("prePublishId", "");
                v20 v20Var = webviewReportPublisherIdEvent.f52336g;
                v20Var.f214316a = strF;
                tl0 tl0Var2 = d2Var.field_favProto;
                if (tl0Var2 != null && (bm0Var = tl0Var2.f410836d) != null) {
                    v20Var.f214320e = bm0Var.f395721y;
                }
                if (x8.K0(v20Var.f214320e) && (tl0Var = d2Var.field_favProto) != null && (lm0Var = tl0Var.f410842m) != null && (str2 = lm0Var.f404222h) != null) {
                    v20Var.f214320e = str2;
                }
                if (x8.K0(v20Var.f214320e)) {
                    v20Var.f214320e = i2VarE.f("url", "");
                }
                v20Var.f214318c = i2VarE.f("preUsername", "");
                v20Var.f214319d = i2VarE.f("preChatName", "");
                v20Var.f214321f = i2VarE.e("preMsgIndex", 0);
                v20Var.f214325j = i2VarE.e("sendAppMsgScene", 0);
                v20Var.f214326k = i2VarE.e("getA8KeyScene", 0);
                v20Var.f214327l = i2VarE.f("referUrl", null);
                v20Var.f214328m = i2VarE.f("adExtStr", null);
                v20Var.f214322g = "";
                v20Var.f214323h = "";
                v20Var.f214324i = 0;
                v20Var.f214317b = "fav_" + nt0.w1.s() + "_" + d2Var.field_id;
                webviewReportPublisherIdEvent.e();
            }
            d2Var.field_sessionId = null;
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2Var, gl.d4.COL_LOCALID);
            o1.z0(x3Var.f413966f);
            a02.l lVar = (a02.l) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).vb();
            us4.i.d(lVar.N3(), null, new a02.i(d2Var.field_localId, x3Var.f413964d, lVar, null), 1, null);
            i19 = 4;
        }
        if (i17 == i19 && i18 == -401) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.NetSceneAddFav", "fav fail, full size", null);
            if (d2Var.R0()) {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(16, d2Var.field_localId);
            } else {
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(6, d2Var.field_localId);
            }
        }
        o1.f(d2Var);
        this.f387351e.onSceneEnd(i17, i18, str, this);
    }
}
