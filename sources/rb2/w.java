package rb2;

import com.tencent.mm.feature.finder.live.v4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g32.i4;
import java.util.List;
import md2.j4;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.a02;
import wq4.a04;
import wq4.al2;
import wq4.g10;
import wq4.ig1;
import wq4.jg1;
import wq4.kd;
import wq4.n00;
import wq4.oh5;
import wq4.pi1;
import wq4.rq0;
import wq4.u61;
import wq4.v61;
import wq4.x61;
import yc2.h4;

/* loaded from: classes3.dex */
public final class w extends y {

    /* renamed from: u */
    public final String f344065u;

    /* renamed from: v */
    public final String f344066v;

    /* renamed from: w */
    public final u61 f344067w;

    /* renamed from: x */
    public final JSONObject f344068x;

    /* renamed from: y */
    public final JSONObject f344069y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.util.LinkedList, wq4.hy1] */
    public w(long j16, byte[] bArr, String str, long j17, int i16, String str2, String str3, String str4, int i17, al2 al2Var, int i18, x61 x61Var, String str5, String str6, int i19, String str7, a02 a02Var, long j18, int i26, String str8, com.tencent.mm.protobuf.g gVar, String str9, boolean z16, int i27, kotlin.jvm.internal.i iVar) throws JSONException {
        boolean z17;
        String str10;
        ?? r76;
        String str11;
        String string;
        String str12;
        String str13;
        g10 g10Var;
        n00 n00Var;
        String string2;
        ig1 ig1Var;
        a04 a04VarF;
        rq0 rq0Var;
        super(al2Var);
        Object shareUserName = (i27 & 128) != 0 ? "" : str4;
        int i28 = (i27 & 256) != 0 ? 0 : i17;
        int i29 = (i27 & 1024) != 0 ? 0 : i18;
        Object obj = (i27 & 2048) != 0 ? null : x61Var;
        int i36 = (i27 & 16384) != 0 ? 0 : i19;
        String str14 = (32768 & i27) != 0 ? null : str7;
        a02 a02Var2 = (65536 & i27) != 0 ? null : a02Var;
        long j19 = (131072 & i27) != 0 ? 0L : j18;
        int i37 = (262144 & i27) != 0 ? 0 : i26;
        String sourceUrl = (i27 & 524288) != 0 ? "" : str8;
        Object obj2 = (i27 & 1048576) != 0 ? null : gVar;
        String qrcodeUrl = (i27 & 2097152) != 0 ? "" : str9;
        if ((i27 & 4194304) != 0) {
            str10 = "";
            z17 = false;
        } else {
            z17 = z16;
            str10 = "";
        }
        kotlin.jvm.internal.o.g(shareUserName, "shareUserName");
        kotlin.jvm.internal.o.g(sourceUrl, "sourceUrl");
        kotlin.jvm.internal.o.g(qrcodeUrl, "qrcodeUrl");
        this.f344065u = str14;
        this.f344066v = "Finder.CgiFinderJoinLive";
        String str15 = str14;
        u61 u61Var = new u61();
        this.f344067w = u61Var;
        this.f344068x = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f344069y = jSONObject;
        i4 i4Var = i4.f235504a;
        boolean z18 = z17;
        u61Var.set(1, i4Var.b(3539, al2Var));
        StringBuilder sb6 = new StringBuilder("live_identity = ");
        sb6.append(i36);
        sb6.append(", request.finderBasereq?.live_identity = ");
        rq0 rq0Var2 = (rq0) u61Var.getCustom(1);
        sb6.append(rq0Var2 != null ? Integer.valueOf(rq0Var2.getInteger(6)) : null);
        sb6.append(" sourceUrl: ");
        sb6.append(sourceUrl);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", sb6.toString(), null);
        if (i36 > 0 && (rq0Var = (rq0) u61Var.getCustom(1)) != null) {
            rq0Var.set(6, Integer.valueOf(i36));
        }
        u61Var.set(2, Long.valueOf(j16));
        u61Var.set(25, sourceUrl);
        u61Var.set(3, com.tencent.mm.protobuf.g.b(bArr));
        u61Var.set(5, str);
        u61Var.set(4, Long.valueOf(j17));
        u61Var.set(13, Long.valueOf(j19));
        u61Var.set(6, Integer.valueOf(i16));
        u61Var.set(8, str2);
        u61Var.set(9, str3);
        u61Var.set(10, Integer.valueOf(i29));
        u61Var.set(22, obj2);
        u61Var.set(11, shareUserName);
        u61Var.set(12, Integer.valueOf(i28));
        u61Var.set(14, obj);
        u61Var.set(19, a02Var2);
        pi1 pi1Var = new pi1();
        ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
        String strB = i34.b.f266609a.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicLiveCardOuterService", "getFinderLiveGameAppVersion version:".concat(strB), null);
        pi1Var.set(0, strB);
        u61Var.set(23, pi1Var);
        if (str5 != null) {
            u61Var.set(15, com.tencent.mm.protobuf.g.c(str5));
            r76 = 0;
        } else {
            r76 = 0;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.CgiFinderJoinLive", "ljd live sei is empty", null);
        }
        u61Var.set(16, str6 == null ? str10 : str6);
        j4 j4Var = j4.f304079a;
        u61Var.set(17, j4Var.b());
        u61Var.set(20, j4.d(j4Var, r76, r76, 3, r76));
        u61Var.set(21, Integer.valueOf(i37));
        u61Var.set(31, qrcodeUrl);
        u61Var.set(30, Boolean.valueOf(z18));
        xd2.n nVar = nc.D;
        u61Var.set(32, (nVar == null || (a04VarF = nVar.f()) == null) ? null : a04VarF.getByteString(30));
        xd2.n nVar2 = nc.D;
        a04 a04VarF2 = nVar2 != null ? nVar2.f() : null;
        if (a04VarF2 != null) {
            a04VarF2.set(30, null);
        }
        tb2.e eVar = tb2.e.f363001m;
        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
        if (v0Var != null) {
            v0Var.T2 = str6 == null ? str10 : str6;
        }
        jSONObject.put("liveId", j16);
        jSONObject.put("finderUsername", str);
        jSONObject.put("objectId", j17);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        jSONObject.put("joinType", i29);
        tb2.e eVar2 = tb2.e.f363001m;
        if (eVar2 != null) {
            zd2.x0 x0Var = (zd2.x0) eVar2.a(zd2.x0.class);
            str11 = qrcodeUrl;
            jSONObject.put("_cLiveId", x0Var.f444313m);
            jSONObject.put("_liveInfo", x0Var.f444323w);
        } else {
            str11 = qrcodeUrl;
        }
        i4Var.h((rq0) u61Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j17))), null);
        if (i16 == 2) {
            yo3.l.INSTANCE.b(540999693);
        }
        StringBuilder sb7 = new StringBuilder("living context: ");
        tb2.e eVar3 = tb2.e.f363001m;
        sb7.append(eVar3 != null ? ((zd2.x0) eVar3.a(zd2.x0.class)).L3() : null);
        sb7.append(", uniqueId:");
        sb7.append(str15);
        sb7.append(",speed=");
        jg1 jg1Var = (jg1) u61Var.getCustom(17);
        sb7.append((jg1Var == null || (ig1Var = (ig1) jg1Var.getCustom(0)) == null) ? null : Integer.valueOf(ig1Var.getInteger(0)));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", sb7.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", "LiveKeyReport1# cgi enterSessionId:".concat(ah0.v.t(a02Var2 != null ? a02Var2.getLong(2) : 0L)), null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", "refObjectId:".concat(ah0.v.t(j19)), null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", "joinLive with qrcode url :".concat(str11), null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", "ref_comment_scene:".concat((a02Var2 == null || (n00Var = (n00) a02Var2.getCustom(16)) == null || (string2 = n00Var.getString(2)) == null) ? str10 : string2), null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", "needCheckAutoSwipe:" + z18, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = u61Var;
        v61 v61Var = new v61();
        v61Var.set(0, new kd());
        kd kdVar = (kd) v61Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = v61Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderjoinlive";
        lVar.f66577d = 3539;
        k(lVar.a());
        StringBuilder sb8 = new StringBuilder("CgiFinderJoinLive init ");
        sb8.append(u61Var.getLong(2));
        sb8.append(',');
        sb8.append(u61Var.getString(5));
        sb8.append(',');
        sb8.append(u61Var.getInteger(6));
        sb8.append(",liveCookies is null:");
        sb8.append(u61Var.getByteString(3) == null);
        sb8.append(", sessionBuffer:");
        sb8.append(u61Var.getString(9));
        sb8.append(", joinType:");
        sb8.append(u61Var.getInteger(10));
        sb8.append(" contextId:");
        rq0 rq0Var3 = (rq0) u61Var.getCustom(1);
        sb8.append((rq0Var3 == null || (g10Var = (g10) rq0Var3.getCustom(4)) == null) ? null : g10Var.getString(0));
        sb8.append(" ecSource:");
        sb8.append(u61Var.getString(16));
        sb8.append(" uniqueId:");
        sb8.append(str15);
        sb8.append(", isKeepAliveReq:");
        sb8.append(u61Var.getInteger(21));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderJoinLive", sb8.toString(), null);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        kotlin.jvm.internal.o.f(oVar, "getReqResp(...)");
        p0Var.getClass();
        String str16 = "[bindJoinLiveCgiReportInfo] bind page params throw Exception : ";
        if (u61Var.getLong(2) == 1) {
            return;
        }
        if (ym5.l.e(p0Var.f434238z1)) {
            string = str10;
        } else {
            string = new JSONObject(p0Var.f434238z1).getString("appid");
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        try {
            try {
                try {
                    lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                    oh5.l[] lVarArr = new oh5.l[15];
                    nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                    long j26 = u61Var.getLong(2);
                    ((mz.m) rVar).getClass();
                    lVarArr[0] = new oh5.l("live_id", fx1.b.s(j26));
                    nz.r rVar2 = (nz.r) bv4.n0.c(nz.r.class);
                    long j27 = u61Var.getLong(4);
                    ((mz.m) rVar2).getClass();
                    lVarArr[1] = new oh5.l("feed_id", fx1.b.s(j27));
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    String strC = fx1.b.c();
                    oh5.l lVar2 = new oh5.l("finder_context_id", strC == null ? str10 : strC);
                    int i38 = 2;
                    lVarArr[2] = lVar2;
                    str12 = "[bindJoinLiveCgiReportInfo] bind page params throw Exception : ";
                    try {
                        lVarArr[3] = new oh5.l("enter_session_id", Long.valueOf(p0Var.ma(u61Var.getLong(2))));
                        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                        String str17 = ex1.a.f224471n;
                        lVarArr[4] = new oh5.l("comment_scene", str17 == null ? str10 : str17);
                        tb2.e eVar4 = tb2.e.f363001m;
                        lVarArr[5] = new oh5.l("finder_username", eVar4 != null ? ((zd2.v0) eVar4.a(zd2.v0.class)).f444185n : null);
                        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                        lVarArr[6] = new oh5.l("behaviour_session_id", strYa == null ? str10 : strYa);
                        long j28 = p0Var.f434208h;
                        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                        String str18 = ex1.a.f224471n;
                        lVarArr[7] = new oh5.l("session_buffer", p0Var.sa(j28, str18 == null ? str10 : str18));
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                        h4 h4Var = yc2.h0.f433913i;
                        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                        String str19 = ex1.a.f224471n;
                        lVarArr[8] = new oh5.l("live_enter_icon_type", Integer.valueOf((int) h4Var.e(str19 == null ? str10 : str19, p0Var.f434211m)));
                        lVarArr[9] = new oh5.l("live_scenenote_appid", string);
                        tb2.e eVar5 = tb2.e.f363001m;
                        lVarArr[10] = new oh5.l("live_request_id", (eVar5 == null || (str13 = ((zd2.v0) eVar5.a(zd2.v0.class)).E3) == null) ? str10 : str13);
                        lVarArr[11] = new oh5.l("live_chnl_extra", p0Var.L);
                        lVarArr[12] = new oh5.l("live_switch_extra", ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
                        if (!p0Var.R) {
                            i38 = 1;
                        }
                        lVarArr[13] = new oh5.l("live_cur_screen_type", Integer.valueOf(i38));
                        tb2.e eVar6 = tb2.e.f363001m;
                        lVarArr[14] = new oh5.l("live_state", Integer.valueOf(eVar6 != null ? ((zd2.v0) eVar6.a(zd2.v0.class)).X1 : -1));
                        ((kq1.a) vVar).Xd(oVar, ph5.c1.j(lVarArr));
                    } catch (RuntimeException e16) {
                        e = e16;
                        str16 = str12;
                        com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellLiveVisitorReoprter", str16 + e.getMessage(), null);
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).de(oVar, 24, 0, 25561, false, false);
                    } catch (Exception e17) {
                        e = e17;
                        com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellLiveVisitorReoprter", str12 + e.getMessage(), null);
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).de(oVar, 24, 0, 25561, false, false);
                    }
                } catch (RuntimeException e18) {
                    e = e18;
                }
            } catch (Exception e19) {
                e = e19;
                str12 = "[bindJoinLiveCgiReportInfo] bind page params throw Exception : ";
            }
        } catch (RuntimeException e26) {
            e = e26;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).de(oVar, 24, 0, 25561, false, false);
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f344068x;
    }

    @Override // qp2.j
    public List p() {
        u61 u61Var = this.f344067w;
        return ph5.c0.i(new oh5.l("join_type", String.valueOf(u61Var.getInteger(10))), new oh5.l("role", String.valueOf(u61Var.getInteger(6))), new oh5.l("only_plus_uv", String.valueOf(u61Var.getBoolean(27))));
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344069y;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0120  */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r10, int r11, java.lang.String r12, com.tencent.mm.protobuf.f r13, com.tencent.mm.modelbase.n1 r14) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb2.w.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
