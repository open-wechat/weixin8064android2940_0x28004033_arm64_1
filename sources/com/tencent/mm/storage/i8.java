package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.ReceiveMsgEvent;
import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.autogen.events.SendMsgSuccessEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import wq4.gd;

/* loaded from: classes7.dex */
public class i8 extends rn0.k1 implements Cloneable {

    /* renamed from: g2 */
    public static final /* synthetic */ int f183483g2 = 0;
    public c8 X1;
    public g8 Y1;

    /* renamed from: c2 */
    public String f183486c2;

    /* renamed from: d2 */
    public String f183487d2;
    public d8 W1 = null;
    public gd Z1 = null;

    /* renamed from: a2 */
    public boolean f183484a2 = false;

    /* renamed from: b2 */
    public long f183485b2 = -1;

    /* renamed from: e2 */
    public String f183488e2 = "";

    /* renamed from: f2 */
    public int f183489f2 = 0;

    public i8() {
    }

    public static void M1(long j16) {
        nh5.a.g("msgId: " + j16 + " not in the reasonable scope", 1500000001 > j16 && -10 < j16);
    }

    public static i8 P1(i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        i8 i8Var2 = new i8();
        i8Var2.setMsgId(i8Var.getMsgId());
        i8Var2.v1(i8Var.P0());
        i8Var2.setType(super.getType());
        i8Var2.C1(i8Var.S0());
        i8Var2.p1(i8Var.J0());
        i8Var2.h1(i8Var.getCreateTime());
        i8Var2.G1(i8Var.V0());
        i8Var2.g1(super.j());
        super.m1(i8Var.I0());
        i8Var2.y1(i8Var.Q0());
        i8Var2.r1(i8Var.K0());
        i8Var2.K1(i8Var.c1());
        i8Var2.t1(i8Var.F);
        i8Var2.r3(i8Var.G);
        return i8Var2;
    }

    public boolean A2() {
        return super.getType() == 1107296305;
    }

    public boolean B2() {
        String str = this.G;
        return !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.contains("announcement@all");
    }

    @Override // gl.v7
    public void C1(int i16) {
        super.C1(i16);
        if (J0() == 1) {
            if ((a3() || O2() || H2()) ? false : true) {
                if (S0() != 5) {
                    if (S0() == 2) {
                        SendMsgSuccessEvent sendMsgSuccessEvent = new SendMsgSuccessEvent();
                        sendMsgSuccessEvent.f52097g.f213874a = this;
                        sendMsgSuccessEvent.e();
                        return;
                    }
                    return;
                }
                Long lValueOf = Long.valueOf(getMsgId());
                Integer numValueOf = Integer.valueOf(super.getType());
                String strV0 = V0();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "set msg status fail, msgId:%d, type:%d, userName:%s %s", lValueOf, numValueOf, strV0, new com.tencent.mm.sdk.platformtools.c4());
                SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
                sendMsgFailEvent.f52095g.f213711a = this;
                sendMsgFailEvent.e();
                return;
            }
        }
        if (J0() == 0) {
            ReceiveMsgEvent receiveMsgEvent = new ReceiveMsgEvent();
            receiveMsgEvent.f52002g.f214593a = this;
            receiveMsgEvent.e();
        }
    }

    public boolean C2() {
        return (this.f253141J & 1) > 0;
    }

    @Override // gl.v7
    public String D0() {
        nt0.o9 o9VarW;
        return (!sn0.g0.U0.h() || (o9VarW = nt0.g9.w(this.G)) == null || com.tencent.mm.sdk.platformtools.x8.K0(o9VarW.f314378o)) ? super.D0() : o9VarW.f314378o;
    }

    public boolean D2() {
        return super.getType() == -2097151951;
    }

    @Override // gl.v7
    public String E0() {
        nt0.o9 o9VarW;
        return (!sn0.g0.U0.h() || (o9VarW = nt0.g9.w(this.G)) == null) ? super.E0() : o9VarW.f314368e;
    }

    public boolean E2() {
        return super.getType() == 1191182385;
    }

    public boolean F2() {
        return super.getType() == 47;
    }

    @Override // gl.v7
    public String G0() {
        String strG0 = super.G0();
        return TextUtils.isEmpty(strG0) ? J0() == 1 ? (String) rg0.j1.u().d().l(2, "") : V0() : strG0;
    }

    public boolean G2() {
        return super.getType() == 486539313 && this.f183484a2 && this.Z1 != null;
    }

    @Override // gl.v7
    public void H1(int i16) {
        if (sn0.g0.U0.h()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "[setTalkerId] not support, talkerId: %d", Integer.valueOf(i16));
        } else {
            super.H1(i16);
        }
    }

    public boolean H2() {
        return super.getType() == 42 || super.getType() == 66;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0096 -> B:158:0x00a5). Please report as a decompilation issue!!! */
    @Override // gl.v7
    public String I0() {
        String strD;
        sn0.f0 f0Var = sn0.g0.U0;
        String strI0 = super.I0();
        f0Var.getClass();
        ((ww.j1) ((sn0.g0) bv4.n0.c(sn0.g0.class))).getClass();
        if (!(strI0 == null || strI0.length() == 0)) {
            return strI0;
        }
        String str = null;
        aw0.t2 t2Var = null;
        aw0.t2 t2Var2 = null;
        if (v55.n.a(this) != v55.m.f378937g) {
            if (v55.n.a(this) == v55.m.f378942o) {
                ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).getClass();
                if (!(strI0 == null || strI0.length() == 0)) {
                    return strI0;
                }
                dw0.w0 w0VarX0 = dw0.r0.ga().x0(P0());
                if (w0VarX0 == null) {
                    w0VarX0 = dw0.r0.ga().G0(V0(), getMsgId());
                }
                str = w0VarX0 != null ? w0VarX0.f216734b : null;
                if (str == null) {
                    if (strI0 == null) {
                        strI0 = dw0.g1.s0(P0());
                    }
                    kotlin.jvm.internal.o.d(strI0);
                    return strI0;
                }
            } else {
                if (v55.n.a(this) != v55.m.f378941n) {
                    return strI0;
                }
                ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).getClass();
                if (!TextUtils.isEmpty(strI0)) {
                    return strI0;
                }
                if (getMsgId() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EmojiFeatureService", "getEmoticonMd5 fail, msg is null ", null);
                } else {
                    rn0.q qVarU = rn0.q.u(j());
                    strD = (qVarU == null || TextUtils.isEmpty(qVarU.f347463p)) ? new c4(j()).f183300d : qVarU.f347463p;
                }
            }
            return str;
        }
        ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).getClass();
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.u2 u2VarYa = aw0.m2.ya();
        u2VarYa.getClass();
        ?? arrayList = new ArrayList();
        if (strI0 == null || TextUtils.isEmpty(strI0)) {
            try {
                arrayList = P0() > 0 ? u2VarYa.j(V0(), Long.valueOf(P0())) : u2VarYa.i(V0(), Long.valueOf(getMsgId()));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByMsg error[%s]", e16.toString());
                arrayList = arrayList;
            }
        } else {
            aw0.t2 t2VarG = u2VarYa.g(strI0);
            if (t2VarG != null) {
                arrayList.add(t2VarG);
            }
        }
        if (arrayList != 0) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ?? next = it.next();
                kotlin.jvm.internal.o.f(((aw0.t2) next).d(), "getFileName(...)");
                if (!wk5.i0.l(r5, oa.b.ORIGIN, false)) {
                    t2Var = next;
                    break;
                }
            }
            t2Var2 = t2Var;
        }
        if (t2Var2 == null || (strD = t2Var2.d()) == null) {
            return strI0;
        }
        return strD;
    }

    public boolean I2() {
        Map mapC;
        return (com.tencent.mm.sdk.platformtools.x8.K0(this.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(this.G, "msgsource", null)) == null || com.tencent.mm.sdk.platformtools.x8.K0((String) mapC.get(".msgsource.watchuser"))) ? false : true;
    }

    @Override // gl.v7
    public void J1(String str) {
        if (sn0.g0.U0.h()) {
            l8 l8VarD = p53.o1.f324448a.d(this);
            if (l8VarD.f183609i == null) {
                l8VarD.f183609i = new y7();
            }
            l8VarD.f183609i.f184797d = str;
            p53.p1.a(l8VarD, this);
        }
        super.J1(str);
    }

    public boolean J2() {
        return super.getType() == 805306417;
    }

    @Override // gl.v7
    public void K1(String str) {
        if (sn0.g0.U0.h()) {
            l8 l8VarD = p53.o1.f324448a.d(this);
            if (l8VarD.f183609i == null) {
                l8VarD.f183609i = new y7();
            }
            l8VarD.f183609i.f184798e = str;
            p53.p1.a(l8VarD, this);
        }
        super.K1(str);
    }

    public boolean K2() {
        int i16 = this.F;
        return ((i16 & 128) == 0 && (i16 & 768) == 0) ? false : true;
    }

    public boolean L1() {
        return (S0() <= 3 || S0() == 8) && J0() == 1;
    }

    public boolean L2() {
        int type = super.getType();
        return type == 3 || type == 13 || type == 23 || type == 33 || type == 39;
    }

    public boolean M2() {
        return (this.F & 1048576) != 0;
    }

    public boolean N2() {
        return super.getType() == 67;
    }

    public boolean O2() {
        return super.getType() == 48;
    }

    public boolean P2() {
        return super.getType() == 486539313;
    }

    @Override // gl.v7
    public String Q0() {
        String strG;
        String strQ0 = super.Q0();
        sn0.f0 f0Var = sn0.g0.U0;
        f0Var.getClass();
        ((ww.j1) ((sn0.g0) bv4.n0.c(sn0.g0.class))).getClass();
        if (v55.n.a(this) == v55.m.f378937g) {
            if (!(strQ0 == null || strQ0.length() == 0)) {
                return strQ0;
            }
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.t2 t2VarG = aw0.m2.ya().g(I0());
            strG = t2VarG != null ? t2VarG.g() : null;
            return !(strG == null || strG.length() == 0) ? strG : strQ0;
        }
        if (!A2()) {
            return strQ0;
        }
        String strV1 = V1();
        if (strV1 == null || strV1.length() == 0) {
            return strQ0;
        }
        rn0.q qVarU = rn0.q.u(V1());
        tn0.d dVar = qVarU != null ? (tn0.d) qVarU.x(tn0.d.class) : null;
        String str = dVar != null ? dVar.f365973b : null;
        if (!(str == null || str.length() == 0)) {
            return V1();
        }
        i8 i8VarK = f0Var.k(V0(), getMsgId());
        rn0.q qVarU2 = rn0.q.u(i8VarK != null ? i8VarK.V1() : null);
        tn0.d dVar2 = qVarU2 != null ? (tn0.d) qVarU2.x(tn0.d.class) : null;
        strG = dVar2 != null ? dVar2.f365973b : null;
        return ((strG == null || strG.length() == 0) || i8VarK == null) ? strQ0 : i8VarK.V1();
    }

    public boolean Q2() {
        return super.getType() == 64;
    }

    public boolean R2() {
        return super.getType() == 10002 || super.getType() == 268445458;
    }

    public boolean S2() {
        return super.getType() == 889192497 || super.getType() == 922746929;
    }

    public int T1() {
        nt0.o9 o9VarW;
        return (!sn0.g0.U0.h() || (o9VarW = nt0.g9.w(this.G)) == null) ? this.W : o9VarW.f314370g;
    }

    public boolean T2() {
        return super.getType() == 822083633;
    }

    public String U1() {
        if (sn0.g0.U0.h()) {
            nt0.o9 o9VarW = nt0.g9.w(this.G);
            String str = o9VarW == null ? null : o9VarW.f314369f;
            if (str != null) {
                return str;
            }
        }
        return this.P;
    }

    public boolean U2() {
        String strJ = j();
        return strJ != null && strJ.contains("tmpl_type_recommend_remark_sys_tip");
    }

    public String V1() {
        return super.j();
    }

    public boolean V2() {
        return super.getType() == 268445456 || super.getType() == 268445458;
    }

    @Override // gl.v7
    public int W0() {
        return sn0.g0.U0.h() ? (int) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().u(V0()) : super.W0();
    }

    public long W1() {
        return super.getCreateTime();
    }

    public boolean W2() {
        return super.getType() == 301989937;
    }

    public String X1() {
        if (J0() != 0 || com.tencent.mm.sdk.platformtools.x8.K0(j()) || !d3.E4(V0())) {
            return j();
        }
        int iIndexOf = j().indexOf(58);
        return (iIndexOf < 0 || iIndexOf >= j().length()) ? j() : j().substring(0, iIndexOf).contains("<") ? j() : j().substring(iIndexOf + 1).trim();
    }

    public boolean X2() {
        return super.getType() == 62;
    }

    @Override // gl.v7
    public String Y0() {
        String strY0 = super.Y0();
        return TextUtils.isEmpty(strY0) ? J0() == 1 ? V0() : (String) rg0.j1.u().d().l(2, "") : strY0;
    }

    public String Y1() {
        int iIndexOf;
        if (J0() != 0 || com.tencent.mm.sdk.platformtools.x8.K0(j()) || !d3.E4(V0()) || (iIndexOf = j().indexOf(58)) < 0 || iIndexOf >= j().length() || j().substring(0, iIndexOf).contains("<")) {
            return null;
        }
        return j().substring(0, iIndexOf).trim();
    }

    public boolean Y2() {
        return super.getType() == 10000;
    }

    @Override // gl.v7
    public String Z0() {
        l8 l8VarD = p53.o1.f324448a.d(this);
        y7 y7Var = l8VarD.f183609i;
        return (y7Var == null || com.tencent.mm.sdk.platformtools.x8.K0(y7Var.f184797d)) ? super.Z0() : l8VarD.f183609i.f184797d;
    }

    public String Z1() {
        l8 l8VarD = p53.o1.f324448a.d(this);
        return !com.tencent.mm.sdk.platformtools.x8.K0(l8VarD.f183606f) ? l8VarD.f183606f : this.U;
    }

    public boolean Z2() {
        return super.getType() == 318767153 || E2();
    }

    public String a2() {
        l8 l8VarD = p53.o1.f324448a.d(this);
        return !com.tencent.mm.sdk.platformtools.x8.K0(l8VarD.f183605e) ? l8VarD.f183605e : this.V;
    }

    public boolean a3() {
        int type = super.getType();
        return type == 1 || type == 11 || type == 21 || type == 31 || type == 36 || type == 1107296305;
    }

    public String b2() {
        ep3.a aVar;
        ArrayList arrayList;
        sn0.g0.U0.getClass();
        ((ap3.e) ((r53.t3) bv4.n0.c(r53.t3.class))).getClass();
        Cursor cursorK = ((zo3.e) bv4.n0.c(zo3.e.class)).aa().f223013d.k("SelectRecord", ep3.a.f223010t.f264827c, "msgId=? and talker=?", new String[]{String.valueOf(getMsgId()), V0()}, null, null, null, 2);
        if (cursorK != null) {
            try {
                arrayList = new ArrayList();
                while (cursorK.moveToNext()) {
                    ep3.a aVar2 = new ep3.a();
                    aVar2.convertFrom(cursorK);
                    arrayList.add(aVar2);
                }
            } finally {
                try {
                } finally {
                }
            }
            aVar = arrayList.size() == 0 ? null : (ep3.a) arrayList.get(0);
        }
        return aVar != null ? aVar.field_historyId : "";
    }

    public boolean b3() {
        return super.getType() == 10000 && (F0() & 2097152) != 0;
    }

    @Override // gl.v7
    public String c1() {
        l8 l8VarD = p53.o1.f324448a.d(this);
        y7 y7Var = l8VarD.f183609i;
        return (y7Var == null || com.tencent.mm.sdk.platformtools.x8.K0(y7Var.f184798e)) ? super.c1() : l8VarD.f183609i.f184798e;
    }

    public int c2() {
        return (J0() != 1 || 3 == S0()) ? 1 : 0;
    }

    public boolean c3() {
        return super.getType() == 1426063409;
    }

    public Object clone() {
        return super.clone();
    }

    @Override // gl.v7, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
        String strJ = j();
        if (strJ != null && strJ.length() > 2097152) {
            long msgId = getMsgId();
            StringBuilder sb6 = new StringBuilder(1024);
            sb6.append("Very big message: \nmsgId = ");
            sb6.append(msgId);
            sb6.append("\nmsgSvrId = ");
            sb6.append(P0());
            sb6.append("\ntype = ");
            sb6.append(super.getType());
            sb6.append("\ncreateTime = ");
            sb6.append(getCreateTime());
            sb6.append("\ntalker = ");
            sb6.append(V0());
            sb6.append("\nflag = ");
            sb6.append(F0());
            sb6.append("\ncontent.length() = ");
            sb6.append(strJ.length());
            sb6.append("\ncontent = ");
            sb6.append(strJ.substring(0, 256));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", sb6.toString(), null);
            setType(1);
            g1("");
            rg0.j1.e().j(new a8(this, msgId, P1(this)));
        }
        M1(getMsgId());
    }

    @Override // gl.v7, ht4.f0
    public ContentValues convertTo() {
        M1(getMsgId());
        return super.convertTo();
    }

    @Override // gl.v7
    public void d1(long j16) {
        if (sn0.g0.U0.h()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "[setBizChatId] not support, bizChatId: %d", Long.valueOf(j16));
        }
        super.d1(j16);
    }

    public boolean d2() {
        return (this.F & 64) != 0;
    }

    public boolean d3() {
        return super.getType() == 1409286193;
    }

    @Override // gl.v7
    public void e1(String str) {
        if (sn0.g0.U0.h()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "[setBizChatUserId] not support, bizChatUserId: %s", str);
        } else {
            super.e1(str);
        }
    }

    public boolean e2() {
        return l2() && (this.F & 16) > 0;
    }

    public boolean e3() {
        return super.getType() == 34;
    }

    @Override // gl.v7
    public void f1(String str) {
        if (sn0.g0.U0.h()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "[setBizClientMsgId] not support, bizClientMsgId: %s", str);
        } else {
            super.f1(str);
        }
    }

    public int f2() {
        int i16 = p53.o1.f324448a.d(this).f183608h;
        return i16 != 0 ? i16 : this.M;
    }

    public boolean f3() {
        return super.getType() == -1879048189;
    }

    @Override // gl.v7
    public void g1(String str) {
        sn0.g0.U0.getClass();
        if (A2()) {
            ((ww.j1) ((sn0.g0) bv4.n0.c(sn0.g0.class))).getClass();
            String strV1 = V1();
            if (!(strV1 == null || strV1.length() == 0) && !kotlin.jvm.internal.o.b(V1(), str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgFeatureService", "no same content! type: " + getType() + ", oldContent: " + V1() + ", newContent: " + str, null);
            }
        }
        super.g1(str);
    }

    public String g2() {
        try {
            if (this.X1 == null) {
                this.X1 = new c8();
                this.X1.f183302a = (String) com.tencent.mm.sdk.platformtools.da.c(j(), "sysmsg", null).get(".sysmsg.sysmsgtemplate.content_template.link_list.link2.msgcount");
            }
        } catch (Throwable unused) {
        }
        c8 c8Var = this.X1;
        return c8Var != null ? c8Var.f183302a : "";
    }

    public boolean g3() {
        return super.getType() == -1879048190;
    }

    @Override // gl.v7
    public long getCreateTime() {
        Map mapC;
        try {
            if (this.Y1 == null) {
                g8 g8Var = new g8();
                this.Y1 = g8Var;
                g8Var.f183409a = this.G.contains("<share_msg>");
                g8 g8Var2 = this.Y1;
                if (g8Var2.f183409a) {
                    String str = this.G;
                    int i16 = nt0.s9.f314453a;
                    g8Var2.f183410b = (str == null || com.tencent.mm.sdk.platformtools.x8.K0(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msgsource", null)) == null) ? -1L : com.tencent.mm.sdk.platformtools.x8.E1((String) mapC.get(".msgsource.share_msg.createtime")) * 1000;
                }
            }
        } catch (Throwable unused) {
        }
        g8 g8Var3 = this.Y1;
        if (g8Var3 != null && g8Var3.f183409a) {
            long j16 = g8Var3.f183410b;
            if (j16 != -1) {
                return j16;
            }
        }
        return super.getCreateTime();
    }

    @Override // gl.v7
    public int getType() {
        return super.getType();
    }

    public String h2() {
        if (!R2()) {
            return "";
        }
        if (this.f183486c2 == null) {
            l3();
        }
        return this.f183486c2;
    }

    public boolean h3() {
        return super.getType() == -1879048191;
    }

    public String i2() {
        l8 l8VarD = p53.o1.f324448a.d(this);
        return !com.tencent.mm.sdk.platformtools.x8.K0(l8VarD.f183611n) ? l8VarD.f183611n : this.f253161x0;
    }

    public boolean i3() {
        return super.getType() == 50 || super.getType() == 53;
    }

    public boolean isVideo() {
        return super.getType() == 43;
    }

    @Override // gl.v7
    public String j() {
        sn0.g0.U0.getClass();
        if (!A2()) {
            return V1();
        }
        ((ww.j1) ((sn0.g0) bv4.n0.c(sn0.g0.class))).getClass();
        String strV1 = V1();
        boolean z16 = true;
        if (!(strV1 == null || strV1.length() == 0)) {
            rn0.q qVarU = rn0.q.u(V1());
            tn0.d dVar = qVarU != null ? (tn0.d) qVarU.x(tn0.d.class) : null;
            String str = dVar != null ? dVar.f365973b : null;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                StringBuilder sb6 = new StringBuilder();
                String strV12 = V1();
                kotlin.jvm.internal.o.f(strV12, "getDBContent(...)");
                String strV13 = V1();
                kotlin.jvm.internal.o.f(strV13, "getDBContent(...)");
                String strSubstring = strV12.substring(0, wk5.n0.H(strV13, '<', 0, false, 6, null));
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
                sb6.append(dVar != null ? dVar.f365973b : null);
                return sb6.toString();
            }
        }
        return V1();
    }

    public int j2() {
        return this.F & 4;
    }

    public boolean j3() {
        return super.getType() == 52;
    }

    public int k2() {
        return (S0() < 3 || S0() > 6) ? 0 : 1;
    }

    public boolean k3() {
        return super.getType() == 1627390001;
    }

    @Override // gl.v7
    public void l1(String str) {
        super.l1(str);
    }

    public boolean l2() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("TranslateMsgOff");
        return (com.tencent.mm.sdk.platformtools.x8.K0(strD) || com.tencent.mm.sdk.platformtools.x8.D1(strD, 0) == 0) && !com.tencent.mm.sdk.platformtools.x8.K0(c1());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kv0.c l3() {
        /*
            r5 = this;
            java.lang.String r0 = "MicroMsg.MsgInfo"
            java.lang.String r1 = "[parseNewXmlSysMsg]"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.String r0 = r5.j()
            int r1 = super.getType()
            r3 = 268445458(0x10002712, float:2.5273648E-29)
            if (r1 != r3) goto L19
            java.lang.String r0 = r5.i2()
        L19:
            java.lang.String r1 = "sysmsg"
            java.util.Map r0 = com.tencent.mm.sdk.platformtools.da.c(r0, r1, r2)
            java.util.HashMap r1 = kv0.a.f294185a
            if (r0 != 0) goto L2e
            java.lang.String r0 = "MicroMsg.BaseNewXmlMsg"
            java.lang.String r1 = "values is null !!!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
        L2c:
            r0 = r2
            goto L5e
        L2e:
            java.lang.String r1 = ".sysmsg.$type"
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = ""
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto L3d
            r1 = r3
        L3d:
            java.util.HashMap r3 = kv0.a.f294185a
            monitor-enter(r3)
            java.lang.String r4 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r4 = r3.get(r4)     // Catch: java.lang.Throwable -> L7b
            kv0.a r4 = (kv0.a) r4     // Catch: java.lang.Throwable -> L7b
            if (r4 != 0) goto L59
            java.lang.String r0 = "MicroMsg.BaseNewXmlMsg"
            java.lang.String r4 = "TYPE %s is unDefine"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L7b
            com.tencent.mm.sdk.platformtools.m2.s(r0, r4, r1)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7b
            goto L2c
        L59:
            kv0.c r0 = r4.a(r0, r5)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7b
        L5e:
            if (r0 == 0) goto L73
            java.lang.String r1 = "MicroMsg.MsgInfo"
            java.lang.String r2 = "BaseNewXmlMsg:%s"
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            r0.a()
            java.lang.String r1 = r0.f294192e
            r5.f183486c2 = r1
            goto L7a
        L73:
            java.lang.String r1 = "MicroMsg.MsgInfo"
            java.lang.String r3 = "[parseNewXmlSysMsg] null == pBaseNewXmlMsg"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r2)
        L7a:
            return r0
        L7b:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.i8.l3():kv0.c");
    }

    @Override // gl.v7
    public void m1(String str) {
        super.m1(str);
    }

    public boolean m2() {
        return super.getType() == 10000 || super.getType() == 10002 || super.getType() == 570425393 || super.getType() == 64 || super.getType() == 603979825 || super.getType() == 889192497 || super.getType() == 922746929 || super.getType() == 268445456 || super.getType() == 268445458 || super.getType() == -1879048191 || super.getType() == 1077936177;
    }

    public void m3(int i16) {
        if (sn0.g0.U0.h()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "[setBizKfType] not support, bizKfType: %d", Integer.valueOf(i16));
        } else {
            this.W = i16;
            this.f253154r = true;
        }
    }

    public boolean n2() {
        return (super.getType() & 65535) == 49 && super.getType() != 1107296305;
    }

    public void n3(String str) {
        if (sn0.g0.U0.h()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfo", "[setBizKfWorker] not support, bizKfWorker: %s", str);
        } else {
            this.P = str;
            this.f253154r = true;
        }
    }

    public boolean o2() {
        return super.getType() == 503316529;
    }

    public void o3(int i16) {
        if (i16 == 0 || i16 == 1) {
            t1(i16 | this.F);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfo", "Illgeal forwardflag !!!", null);
        }
    }

    public boolean p2() {
        return super.getType() == 1048625;
    }

    public void p3(String str) {
        if (sn0.g0.U0.g()) {
            l8 l8VarD = p53.o1.f324448a.d(this);
            l8VarD.f183606f = str;
            p53.p1.a(l8VarD, this);
        }
        this.U = str;
        this.f253154r = true;
    }

    public boolean q2() {
        return super.getType() == 1090519089;
    }

    public void q3(String str) {
        if (sn0.g0.U0.g()) {
            l8 l8VarD = p53.o1.f324448a.d(this);
            l8VarD.f183605e = str;
            p53.p1.a(l8VarD, this);
        }
        this.V = str;
        this.f253154r = true;
    }

    public boolean r2() {
        return super.getType() == 268435505;
    }

    public void r3(String str) {
        this.G = str;
        this.f253154r = true;
        this.Y1 = null;
    }

    public boolean s2() {
        return super.getType() == 855638065;
    }

    public void s3(boolean z16) {
        if (z16) {
            t1(this.F | 524288);
        } else {
            t1(this.F & (-524289));
        }
    }

    public boolean t2() {
        return super.getType() == 16777265;
    }

    public void t3(String str) {
        if (sn0.g0.U0.h()) {
            l8 l8VarD = p53.o1.f324448a.d(this);
            l8VarD.f183611n = str;
            p53.p1.a(l8VarD, this);
        }
        this.f253161x0 = str;
        this.f253154r = true;
    }

    public boolean u2() {
        return !com.tencent.mm.sdk.platformtools.x8.K0(this.G) && this.G.contains("notify@all");
    }

    public void u3() {
        t1(this.F | 4194304);
    }

    public void unsetOmittedFailResend() {
        int i16 = this.F;
        if ((i16 & 32) > 0) {
            t1(i16 & (-33));
        }
    }

    public boolean v2(String str) {
        Map mapC;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.G) || com.tencent.mm.sdk.platformtools.x8.K0(str) || !this.G.contains(str) || (mapC = com.tencent.mm.sdk.platformtools.da.c(this.G, "msgsource", null)) == null) {
            return false;
        }
        String str2 = (String) mapC.get(".msgsource.atuserlist");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            for (String str3 : str2.split(",")) {
                if (str3.trim().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean w2() {
        return super.getType() == 285212721;
    }

    public boolean x2() {
        int type = super.getType();
        return type == 55 || type == 57;
    }

    @Override // gl.v7
    public long y0() {
        sn0.g0.U0.h();
        return super.y0();
    }

    @Override // gl.v7
    public void y1(String str) {
        sn0.f0 f0Var = sn0.g0.U0;
        f0Var.getClass();
        ((ww.j1) ((sn0.g0) bv4.n0.c(sn0.g0.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgFeatureService", "setReserved, businessType: " + v55.n.a(this) + ", msgId: " + getMsgId() + ", talker: " + P0() + ", reserved:" + str, null);
        if (f0Var.h()) {
            if (v55.n.a(this) != v55.m.f378937g && A2()) {
                if (!(str == null || str.length() == 0)) {
                    rn0.q qVarU = rn0.q.u(str);
                    tn0.d dVar = qVarU != null ? (tn0.d) qVarU.x(tn0.d.class) : null;
                    String str2 = dVar != null ? dVar.f365973b : null;
                    if (!(str2 == null || str2.length() == 0)) {
                        g1(str);
                    }
                }
            }
            z = true;
        }
        if (z) {
            return;
        }
        super.y1(str);
    }

    public boolean y2() {
        return super.getType() == 436207665;
    }

    public boolean z2() {
        return super.getType() == 469762097;
    }

    public i8(String str) {
        G1(str);
    }
}
