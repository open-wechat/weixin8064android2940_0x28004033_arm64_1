package com.tencent.mm.modelsimple;

import android.text.TextUtils;
import android.util.Base64;
import aw0.b3;
import aw0.t2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupToolsResetEvent;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.repairer.config.revoke.RepairerConfigSimulateRevokeResult;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import dl.es;
import nt0.g9;
import nt0.kc;
import nt0.n8;
import wq4.lg5;

/* loaded from: classes7.dex */
public class d1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: n */
    public static final q3 f67165n = new q3("deleteRevokeMessageThread");

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67166d;

    /* renamed from: e */
    public final long f67167e;

    /* renamed from: f */
    public final String f67168f;

    /* renamed from: g */
    public final String f67169g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f67170h;

    /* renamed from: i */
    public final String f67171i;

    /* renamed from: m */
    public final long f67172m;

    /* JADX WARN: Removed duplicated region for block: B:58:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d1(com.tencent.mm.storage.i8 r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelsimple.d1.<init>(com.tencent.mm.storage.i8, java.lang.String, java.lang.String):void");
    }

    public static boolean K(i8 i8Var) {
        if (i8Var != null) {
            return i8Var.getType() == 1 || i8Var.getType() == 16777265 || i8Var.getType() == 822083633 || i8Var.getType() == 805306417 || i8Var.getType() == 1107296305;
        }
        return false;
    }

    public static void L(String str, String str2, i8 i8Var, String str3) {
        if (!K(i8Var)) {
            i8Var.setType(268445456);
            i8Var.g1(str);
            i8Var.t3(str);
            p53.o1.f324448a.j(i8Var);
            return;
        }
        if (i8Var.getType() == 822083633) {
            str3 = M(str3);
        }
        String strM = M(i8Var.G);
        int type = i8Var.getType();
        i8Var.setType(268445458);
        String str4 = String.format("<sysmsg type=\"invokeMessage\"><invokeMessage><text><![CDATA[%s]]></text><timestamp><![CDATA[%s]]></timestamp><link><text><![CDATA[%s]]></text></link><preContent><![CDATA[%s]]></preContent><type><![CDATA[%s]]></type><msgSource><![CDATA[%s]]></msgSource></invokeMessage></sysmsg>", str, Long.valueOf(kc.a()), str2, "", Integer.valueOf(type), strM);
        i8Var.g1(str3);
        i8Var.t3(str4);
    }

    public static String M(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Base64.encodeToString(str.getBytes(), 0);
        } catch (Throwable th6) {
            m2.n("MicroMsg.NetSceneRevokeMsg", th6, "safeBase64Encode err:%s", str);
            return "";
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67166d = u0Var;
        return dispatch(sVar, this.f67170h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 594;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (((Integer) v55.c1.f378898a.c(new RepairerConfigSimulateRevokeResult())).intValue() == 1) {
            lg5 lg5Var = (lg5) this.f67170h.f66621b.f66604a;
            if (lg5Var != null) {
                lg5Var.f404053e = null;
            }
            i18 = -1;
            i17 = 4;
        }
        i8 msgInfo = sn0.g0.ch(this.f67168f, this.f67167e);
        o80.l lVar = o80.l.f317306a;
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        if (i17 == 0 && i18 == 0) {
            lVar.a(msgInfo, 1);
        } else {
            lVar.a(msgInfo, 2);
        }
        if ((i17 == 0 && i18 == 0) || !x8.K0(this.f67171i)) {
            long msgId = msgInfo.getMsgId();
            long j16 = this.f67167e;
            if (msgId == j16) {
                if (msgInfo.getType() == 1090519089) {
                    ((rd5.t0) rd5.t0.f344539d).g(new a1(this, msgInfo.j(), msgInfo));
                } else {
                    g9.e(msgInfo, false);
                }
                i8 i8VarP1 = i8.P1(msgInfo);
                lg5 lg5Var2 = (lg5) this.f67170h.f66621b.f66604a;
                if (lg5Var2 == null) {
                    return;
                }
                m2.j("MicroMsg.NetSceneRevokeMsg", "[oneliang][doSceneEnd.revokeMsg] msgId:%s,msgSvrId:%s,responseSysWording:%s\uff0c type:%s", Long.valueOf(msgInfo.getMsgId()), Long.valueOf(msgInfo.P0()), lg5Var2.f404053e, Integer.valueOf(msgInfo.getType()));
                int type = msgInfo.getType();
                L(this.f67169g, "  " + a3.f181960a.getString(R.string.g3_), msgInfo, msgInfo.j());
                msgInfo.p1(0);
                msgInfo.t1(4 | msgInfo.F);
                RevokeNativeMsgEvent revokeNativeMsgEvent = new RevokeNativeMsgEvent();
                es esVar = revokeNativeMsgEvent.f52061g;
                esVar.f212741a = this.f67167e;
                esVar.f212743c = this.f67168f;
                revokeNativeMsgEvent.e();
                ((k8) n8.b().v()).vb(msgInfo.getMsgId(), msgInfo, true);
                ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).ya(msgInfo.V0(), msgInfo.getMsgId(), msgInfo.P0());
                Object objL = n8.b().q().l(290818, 0);
                n8.b().q().w(290818, Integer.valueOf((objL != null ? x8.O(objL.toString(), 0) : 0) + 1));
                msgInfo.setType(type);
                boolean zN2 = msgInfo.n2();
                com.tencent.mm.modelstat.g gVar = com.tencent.mm.modelstat.g.revoke;
                if (zN2) {
                    j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
                    int iA = rn0.u.a(msgInfo);
                    ((i50.a) vVar).getClass();
                    com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
                    if (hVar.b()) {
                        hVar.c(msgInfo, gVar, iA);
                    }
                } else {
                    ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
                    com.tencent.mm.modelstat.h hVar2 = com.tencent.mm.modelstat.h.f67379f;
                    if (hVar2.b()) {
                        hVar2.c(msgInfo, gVar, 0);
                    }
                }
                f67165n.postDelayed(new b1(this, msgInfo), 300000L);
                if (km.l0.a(i8VarP1)) {
                    NotifyGroupToolsResetEvent notifyGroupToolsResetEvent = new NotifyGroupToolsResetEvent();
                    notifyGroupToolsResetEvent.f51893g.f214103a = i8VarP1;
                    notifyGroupToolsResetEvent.e();
                }
                if (b3.s() && msgInfo.isVideo()) {
                    hb0.v0 v0Var2 = (hb0.v0) bv4.n0.c(hb0.v0.class);
                    String strI0 = msgInfo.I0();
                    ((gb0.i1) v0Var2).getClass();
                    t2 t2VarG = b3.g(strI0);
                    if (t2VarG != null && t2VarG.f9965c != this.f67172m) {
                        ((rd5.t0) rd5.t0.f344539d).g(new c1(this, msgInfo, t2VarG));
                    }
                }
            } else {
                m2.e("MicroMsg.NetSceneRevokeMsg", "cannot find the msg:%d after revoke.", Long.valueOf(j16));
            }
        } else if (K(msgInfo)) {
            msgInfo.t1(msgInfo.F & (-5));
            ((k8) n8.b().v()).vb(msgInfo.getMsgId(), msgInfo, true);
        }
        this.f67166d.onSceneEnd(i17, i18, str, this);
    }
}
