package rb2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.live.plugin.dg0;
import com.tencent.mm.plugin.finder.live.plugin.fg0;
import com.tencent.mm.plugin.finder.live.plugin.jg;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCommentPostRealNamePanel;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import fe2.l5;
import fe2.n4;
import g32.i4;
import gl.d4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.p8;
import qb2.qc;
import qb2.rc;
import tw4.u7;
import wq4.kd;
import wq4.me1;
import wq4.ne1;
import wq4.oh5;
import wq4.xa1;
import yc2.a4;
import yc2.z3;

/* loaded from: classes3.dex */
public final class g extends y {

    /* renamed from: u, reason: collision with root package name */
    public final f f343958u;

    /* renamed from: v, reason: collision with root package name */
    public final String f343959v;

    /* renamed from: w, reason: collision with root package name */
    public final JSONObject f343960w;

    /* renamed from: x, reason: collision with root package name */
    public final JSONObject f343961x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j16, long j17, String str, byte[] bArr, int i16, xa1 msg, f fVar) throws JSONException {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f343958u = fVar;
        this.f343959v = "Finder.CgiFinderApplyLiveMic";
        me1 me1Var = new me1();
        this.f343960w = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f343961x = jSONObject;
        me1Var.set(4, Long.valueOf(j16));
        me1Var.set(1, i4.f235504a.a(5227));
        me1Var.set(5, Long.valueOf(j17));
        me1Var.set(6, str);
        me1Var.set(8, np2.c.f(this.f338750n));
        me1Var.set(7, Integer.valueOf(i16));
        me1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        me1Var.set(3, msg);
        jSONObject.put("liveId", j16);
        jSONObject.put("objectId", j17);
        jSONObject.put(d4.COL_USERNAME, me1Var.getString(8));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderApplyLiveMic", "apply live id:" + j16 + " objectId:" + j17 + " objectNonceId:" + str, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = me1Var;
        ne1 ne1Var = new ne1();
        ne1Var.set(0, new kd());
        kd kdVar = (kd) ne1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ne1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveapplymicwithaudience";
        lVar.f66577d = 5227;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f343960w;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f343961x;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        int i18;
        td2.c cVar;
        String string = str;
        ne1 resp = (ne1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343959v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + string + " thread=" + Thread.currentThread(), null);
        f fVar2 = this.f343958u;
        if (fVar2 != null) {
            n4 n4Var = (n4) fVar2;
            l5 l5Var = n4Var.f228243a;
            com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "ApplyLinkMic errCode:" + i17 + " errType:" + i16 + "  errMsg:" + string, null);
            StringBuilder sb6 = new StringBuilder("[linkApplyMic result] ");
            sb6.append(i17);
            String string2 = sb6.toString();
            String str2 = l5Var.f228160f;
            com.tencent.mm.sdk.platformtools.m2.j(str2, string2, null);
            String string3 = resp.getString(1);
            if (i16 == 0 && i17 == 0) {
                d9 d9Var = d9.f96622a;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(d9.f96629h, 70L);
                ((zd2.d4) l5Var.c(zd2.d4.class)).C = n4Var.f228244b == 1 ? 1 : 2;
                fg0 fg0Var = l5Var.f228176k0;
                if (fg0Var != null) {
                    ah0.v.V(new dg0(fg0Var));
                }
                ld0 ld0Var = l5Var.f228200s0;
                if (ld0Var != null) {
                    ld0Var.B1();
                }
                zd2.d4 d4Var = (zd2.d4) l5Var.c(zd2.d4.class);
                String string4 = resp.getString(3);
                if (string4 == null) {
                    string4 = "";
                }
                d4Var.B4(string4);
                long j16 = (resp.getLong(4) * 1000) - kc.c();
                Long lValueOf = Long.valueOf(j16);
                if (!(lValueOf.longValue() > 0)) {
                    lValueOf = null;
                }
                long jLongValue = lValueOf != null ? lValueOf.longValue() : 60000L;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "[linkApplyMic result] success, respSessionId: " + resp.getString(3) + " offestTime: " + j16 + " confirm_expired_time: " + resp.getLong(4) + " applyTime: " + jLongValue, null);
                zb2.h hVar = zb2.h.f443354a;
                StringBuilder sb7 = new StringBuilder("startApplyMicTimer delay:");
                sb7.append(jLongValue);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LinkMicTimeoutTimer", sb7.toString(), null);
                zb2.c cVar2 = zb2.h.f443355b;
                x3.l(cVar2);
                x3.i(cVar2, jLongValue);
                return;
            }
            ah0.v.V(new fe2.g0(l5Var));
            AppCompatActivity appCompatActivity = l5Var.f389182b;
            switch (i17) {
                case -200302:
                    u7.g(appCompatActivity, x8.K0(str) ? appCompatActivity.getResources().getString(R.string.lz7) : string);
                    i18 = -1;
                    break;
                case -200108:
                    u7.g(appCompatActivity, x8.K0(str) ? appCompatActivity.getResources().getString(R.string.duq) : string);
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0.Xd((yc2.p0) mVarC, a4.f433747s, null, 0, 6, null);
                    z3[] z3VarArr = z3.f434738d;
                    i18 = 2;
                    break;
                case -200105:
                    u7.g(appCompatActivity, x8.K0(str) ? appCompatActivity.getResources().getString(R.string.dus) : string);
                    bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.p0.Xd((yc2.p0) mVarC2, a4.f433746r, null, 0, 6, null);
                    z3[] z3VarArr2 = z3.f434738d;
                    td2.c cVar3 = l5Var.f389183c;
                    if (cVar3 != null) {
                        rc.b(rc.f334874a, cVar3, ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0), qc.f334830d, false, 8, null);
                    }
                    i18 = 1;
                    break;
                case -200104:
                    u7.g(appCompatActivity, x8.K0(str) ? appCompatActivity.getResources().getString(R.string.duv) : string);
                    bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    yc2.p0.Xd((yc2.p0) mVarC3, a4.f433745q, null, 0, 6, null);
                    z3[] z3VarArr3 = z3.f434738d;
                    i18 = 0;
                    break;
                case -200018:
                    String string5 = x8.K0(str) ? appCompatActivity.getResources().getString(R.string.dn6) : string;
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(appCompatActivity);
                    r1Var.n(appCompatActivity.getResources().getString(R.string.f46425vi));
                    r1Var.g(string5);
                    r1Var.o();
                    i18 = -1;
                    break;
                case -200017:
                case -200010:
                    String string6 = x8.K0(str) ? appCompatActivity.getResources().getString(R.string.dn7) : string;
                    com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(appCompatActivity);
                    r1Var2.n(appCompatActivity.getResources().getString(R.string.f46425vi));
                    r1Var2.g(string6);
                    r1Var2.o();
                    i18 = -1;
                    break;
                case -200016:
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "[linkApplyMic Err] need realname, url:" + string3, null);
                    if (string3 != null && (cVar = l5Var.f389183c) != null) {
                        cVar.forceScreenToPortrait();
                        new jg(new FinderLiveCommentPostRealNamePanel(appCompatActivity), cVar).s1(new fe2.h0(l5Var));
                    }
                    i18 = -1;
                    break;
                case -200009:
                case -100064:
                    String string7 = x8.K0(str) ? appCompatActivity.getResources().getString(R.string.dn8) : string;
                    com.tencent.mm.ui.widget.dialog.r1 r1Var3 = new com.tencent.mm.ui.widget.dialog.r1(appCompatActivity);
                    r1Var3.n(appCompatActivity.getResources().getString(R.string.f46425vi));
                    r1Var3.g(string7);
                    r1Var3.o();
                    i18 = -1;
                    break;
                default:
                    if (x8.K0(str)) {
                        string = appCompatActivity.getResources().getString(R.string.lz8);
                    }
                    u7.g(appCompatActivity, string);
                    long j17 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
                    d9 d9Var2 = d9.f96622a;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(d9.f96629h, 71L);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicWatcher", "onVisitorApplyMicFail errCode: " + i17 + " errType: " + i16 + " liveId: " + j17, null);
                    ah0.z.a(np2.b.f313277b, "mic_visitorApplyMicFail", false, null, null, false, false, new p8(i17, i16, j17), 60, null);
                    StringBuilder sb8 = new StringBuilder("[linkApplyMic Err] unkonwn errCode:$");
                    sb8.append(i17);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, sb8.toString(), null);
                    i18 = -1;
                    break;
            }
            if (i18 != -1) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_link_err_event", l5Var.f389183c, ph5.b1.d(new oh5.l("link_err_type", Integer.valueOf(i18))), 25561);
            }
        }
    }
}
