package com.tencent.mm.plugin.game.model;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import gl.k5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import vv2.a5;
import vv2.z4;

/* loaded from: classes9.dex */
public class i1 implements i2 {

    /* renamed from: a */
    public final d2 f131901a;

    public i1() {
        d2 d2Var = new d2();
        this.f131901a = d2Var;
        d2Var.f131833f = new WeakReference(this);
    }

    public final void a(String str) {
        e1 e1VarL = l();
        if (e1VarL != null) {
            String str2 = e1VarL.field_gameMsgId;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equals(str)) {
                g();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x00e0, code lost:
    
        if (((r1 == 0 && r2 == 0) || (r1 >= 32 && r1 <= 320 && r2 >= 32 && r2 <= 320)) != false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x011e, code lost:
    
        if (((r1 == 0 && r2 == 0) || (r1 >= 32 && r1 <= 320 && r2 >= 32 && r2 <= 320)) != false) goto L243;
     */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(com.tencent.mm.plugin.game.model.e1 r19) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.i1.b(com.tencent.mm.plugin.game.model.e1):int");
    }

    public void c(int i16) {
        boolean z16 = false;
        if (!kotlin.jvm.internal.o.b(((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).da(iw1.d0.clicfg_game_report_empty_redpoint, "0"), "0")) {
            long jT = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_LAST_EMPTY_REPORT_TIME_SEC_LONG, 0L);
            long jT2 = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_EMPTY_REPORT_MIN_DURATION_SEC_LONG, 86400L);
            x8.i1();
            if (Math.abs(x8.H1(jT)) >= jT2) {
                z16 = true;
            }
        }
        if (z16) {
            z4 z4Var = new z4();
            z4Var.f386946d = "zh_CN";
            z4Var.f386947e = "";
            vv2.g gVar = new vv2.g();
            gVar.f386400d = Build.VERSION.SDK_INT;
            gVar.f386401e = vi.d.e(com.tencent.mm.sdk.platformtools.a3.f181960a).f381907d;
            z4Var.f386948f = gVar;
            z4Var.f386949g = i16;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = z4Var;
            lVar.f66575b = new a5();
            lVar.f66576c = "/cgi-bin/mmgame-bin/gamemsgpushappsvr/reportinactiveuser";
            lVar.f66577d = 5063;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_LAST_EMPTY_REPORT_TIME_SEC_LONG, Long.valueOf(x8.i1()));
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new j1(this));
        }
    }

    public void d() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.GAME_INDEX_BANNER_MSGID_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        e1 e1VarS0 = jLongValue != 0 ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue) : null;
        if (e1VarS0 == null || e1VarS0.field_isHidden != 0) {
            return;
        }
        rg0.j1.u().d().x(y2Var, 0L);
        a(e1VarS0.field_gameMsgId);
    }

    public void e() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.GAME_INDEX_BUBBLE_MSGID_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        e1 e1VarS0 = jLongValue != 0 ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue) : null;
        if (e1VarS0 == null || e1VarS0.field_isHidden != 0) {
            return;
        }
        rg0.j1.u().d().x(y2Var, 0L);
        a(e1VarS0.field_gameMsgId);
    }

    public void f() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.GAME_INDEX_FLOATLAYER_MSGID_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        e1 e1VarS0 = jLongValue != 0 ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue) : null;
        if (e1VarS0 == null || e1VarS0.field_isHidden != 0) {
            return;
        }
        rg0.j1.u().d().x(y2Var, 0L);
        a(e1VarS0.field_gameMsgId);
    }

    public void g() {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.GAME_DISCOVERY_ENTRANCE_MSGID_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        e1 e1VarS0 = jLongValue != 0 ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue) : null;
        if (e1VarS0 == null || e1VarS0.field_isHidden != 0) {
            return;
        }
        rg0.j1.u().d().x(y2Var, 0L);
    }

    public final void h(String str, int i16, boolean z16) {
        long jT = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_LAST_PULL_MSG_TIME_SEC_LONG, 0L);
        long jT2 = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_PULL_MSG_MIN_DURATION_SEC_LONG, 0L);
        if (jT2 != 0 && x8.H1(jT) < jT2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameMessageService", "gamelog.srv_msg, service, reddotScore, pullmsg need pull, but pullMsgMinDurationSec is too close , current interval = %d  , pullMsgMinDurationSec = %d", Long.valueOf(x8.H1(jT)), Long.valueOf(jT2));
            return;
        }
        k5 k5Var = new k5();
        k5Var.field_dateTimeRange = str;
        k5Var.field_pullCount = i16 + 1;
        if (z16) {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ya().insert(k5Var);
        } else {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ya().update(k5Var, new String[0]);
        }
        ((rd5.t0) rd5.t0.f344539d).g(new l1(this, ""));
    }

    public e1 i() {
        e1 e1VarS0;
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.GAME_INDEX_BUBBLE_MSGID_LONG_SYNC, 0L)).longValue();
        if (jLongValue == 0 || (e1VarS0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue)) == null || e1VarS0.field_isHidden != 0 || q(e1VarS0)) {
            return null;
        }
        return e1VarS0;
    }

    public e1 j() {
        e1 e1VarL = l();
        if (e1VarL == null) {
            e1VarL = k();
        }
        if (e1VarL == null) {
            e1VarL = i();
        }
        if (e1VarL == null) {
            long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.GAME_INDEX_BANNER_MSGID_LONG_SYNC, 0L)).longValue();
            if (jLongValue == 0 || (e1VarL = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue)) == null || e1VarL.field_isHidden != 0 || q(e1VarL)) {
                e1VarL = null;
            }
        }
        if (e1VarL != null) {
            e1VarL.y0();
        }
        return e1VarL;
    }

    public e1 k() {
        e1 e1VarS0;
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.GAME_INDEX_FLOATLAYER_MSGID_LONG_SYNC, 0L)).longValue();
        if (jLongValue == 0 || (e1VarS0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue)) == null || e1VarS0.field_isHidden != 0 || q(e1VarS0)) {
            return null;
        }
        return e1VarS0;
    }

    public e1 l() {
        e1 e1VarM = m();
        if (e1VarM == null || q(e1VarM)) {
            return null;
        }
        return e1VarM;
    }

    public e1 m() {
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.GAME_DISCOVERY_ENTRANCE_MSGID_LONG_SYNC, 0L)).longValue();
        e1 e1VarS0 = jLongValue != 0 ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue) : null;
        if (e1VarS0 == null || e1VarS0.field_isHidden != 0) {
            return null;
        }
        return e1VarS0;
    }

    public e1 n() {
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.GAME_DISCOVERY_ENTRANCE_MSGID_LONG_SYNC, 0L)).longValue();
        if (jLongValue != 0) {
            return ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(jLongValue);
        }
        return null;
    }

    public boolean o(e1 e1Var) {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_GAME_MESSAGE_SETTING_HIDE_CONF_STRING, "");
        boolean z16 = x8.f182599a;
        String str2 = str != null ? str : "";
        ArrayList arrayList = new ArrayList();
        if (!x8.K0(str2)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    arrayList.add(p.a(jSONArray.optString(i16)));
                }
            } catch (JSONException unused) {
            }
        }
        long jI1 = x8.i1();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (pVar.f131962a <= jI1 && pVar.f131963b >= jI1) {
                if (e1Var.W1.f131987m == pVar.f131964c) {
                    return true;
                }
                if (((ArrayList) pVar.f131965d).contains(e1Var.field_gameMsgId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(e1 e1Var) {
        if (e1Var == null) {
            return false;
        }
        q0 q0Var = e1Var.W1;
        if (q0Var.f131988n) {
            return false;
        }
        String strValueOf = String.valueOf(q0Var.f131987m);
        String strA = f.a();
        if (x8.K0(strA)) {
            return false;
        }
        for (String str : strA.split(",")) {
            if (str.equals(strValueOf)) {
                return true;
            }
        }
        return false;
    }

    public final boolean q(e1 e1Var) {
        if (e1Var == null) {
            return true;
        }
        return e1Var.field_expireTime < System.currentTimeMillis() / 1000;
    }

    public final void r(e1 e1Var) {
        if (e1Var == null) {
            return;
        }
        q0 q0Var = e1Var.W1;
        if (x8.K0(q0Var.f131976b)) {
            return;
        }
        if (q0Var.f131986l) {
            aw2.f.B(q0Var.f131976b, 0.083333336f);
        } else {
            aw2.f.B(q0Var.f131976b, 0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:489:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:891:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int s(com.tencent.mm.plugin.game.model.e1 r33) throws org.xmlpull.v1.XmlPullParserException, java.lang.IllegalStateException, org.json.JSONException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.i1.s(com.tencent.mm.plugin.game.model.e1):int");
    }

    public final void t(e1 e1Var) {
        if (x8.K0(e1Var.f131867z2.f131954a)) {
            d();
        } else {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_INDEX_BANNER_MSGID_LONG_SYNC, Long.valueOf(e1Var.field_msgId));
        }
    }

    public final void u(e1 e1Var) {
        if (e1Var.X1) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_INDEX_BUBBLE_MSGID_LONG_SYNC, Long.valueOf(e1Var.field_msgId));
        } else {
            e();
        }
    }

    public void v(e1 e1Var) {
        if ((System.currentTimeMillis() - r4.H("game_redot").getLong("red_dot_exit_time", 0L)) / 1000 > com.tencent.mm.plugin.game.commlib.i.j().f386277h) {
            x(e1Var);
            w(e1Var);
            u(e1Var);
            t(e1Var);
        }
    }

    public final void w(e1 e1Var) {
        if (x8.K0(e1Var.f131850i2.f131888a)) {
            f();
        } else {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_INDEX_FLOATLAYER_MSGID_LONG_SYNC, Long.valueOf(e1Var.field_msgId));
        }
    }

    public boolean x(e1 e1Var) {
        if (!e1Var.V1) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_DISCOVERY_ENTRANCE_MSGID_LONG_SYNC, 0L);
            return false;
        }
        if (aw2.f.n(e1Var.D2.f132125s)) {
            return false;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_DISCOVERY_ENTRANCE_MSGID_LONG_SYNC, Long.valueOf(e1Var.field_msgId));
        return true;
    }
}
