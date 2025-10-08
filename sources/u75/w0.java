package u75;

import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.Map;
import nt0.ac;
import nt0.f8;
import nt0.kc;
import nt0.w7;
import wq4.fn6;

/* loaded from: classes13.dex */
public final class w0 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        String string;
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "onRecieveMsg: msgInfo is null", null);
            return;
        }
        if (((s95.o) bv4.n0.c(s95.o.class)).E8()) {
            String strG = yy0.j1.g(p0Var.f66635a.f395287h);
            if (strG == null) {
                return;
            }
            Map mapC = da.c(strG, "sysmsg", null);
            String str = (String) mapC.get(".sysmsg.$type");
            if (str == null) {
                return;
            }
            boolean zN = wk5.i0.n("voipmt", str, true);
            wk5.i0.n("ilinkvoip", str, true);
            StringBuilder sb6 = new StringBuilder("onRecieveMsg: content ");
            sb6.append(strG);
            sb6.append(',');
            sb6.append(p0Var.f66635a.f395291o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIP.ILinkVoIPExtension", sb6.toString(), null);
            if (gp.b.H()) {
                String str2 = (String) mapC.get(".sysmsg.voipmt.invite");
                String str3 = str2 == null ? "" : str2;
                boolean z16 = x8.f182599a;
                byte[] bytes = str3.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                ((t50.t) ((t50.q) bv4.n0.c(t50.q.class))).aa(Base64.decode(bytes, 0));
                return;
            }
            if (!zN) {
                s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
                wq4.b4 b4Var = p0Var.f66635a;
                long j16 = b4Var.f395291o;
                String str4 = b4Var.f395284e.f406577d;
                kotlin.jvm.internal.o.f(str4, "toString(...)");
                oVar.x5(str, strG, j16, str4, de4.b.CONF_NOTIFY_FROM_NEW_SYNC);
                return;
            }
            String str5 = (String) mapC.get(".sysmsg.voipmt.invite");
            String str6 = str5 == null ? "" : str5;
            long j17 = p0Var.f66635a.f395291o;
            boolean z17 = x8.f182599a;
            byte[] bytes2 = str6.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            byte[] bArrDecode = Base64.decode(bytes2, 0);
            boolean zH = gp.b.H();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "parseMTInvite: " + zH + " busy ", null);
            if (zH) {
                ((t50.t) ((t50.q) bv4.n0.c(t50.q.class))).aa(bArrDecode);
                return;
            } else {
                ((s95.o) bv4.n0.c(s95.o.class)).Wf(str, strG, j17);
                return;
            }
        }
        long jA = kc.a() / 1000;
        long j18 = jA - p0Var.f66635a.f395291o;
        if (jA == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "onRecieveMsg: svr time warning", null);
        }
        if (j18 < 0 || j18 > 60) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "onRecieveMsg: msg delay " + j18, null);
            return;
        }
        String strG2 = yy0.j1.g(p0Var.f66635a.f395287h);
        String strG3 = yy0.j1.g(p0Var.f66635a.f395284e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "onRecieveMsg: content " + strG2 + ", fromUser " + strG3 + ", toUser " + yy0.j1.g(p0Var.f66635a.f395285f), null);
        Map mapC2 = da.c(strG2, "sysmsg", null);
        boolean zN2 = wk5.i0.n("voipmt", (String) mapC2.get(".sysmsg.$type"), true);
        if (mapC2.containsKey(".sysmsg.voipmt.invite")) {
            g4 g4Var = g4.f370968a;
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_ilink_forbid_notify_invitemsg, false)) {
                String str7 = (String) mapC2.get(".sysmsg.voipmt.invite");
                b(str7 == null ? "" : str7, zN2);
                return;
            }
            kotlin.jvm.internal.o.d(strG2);
            v0 v0Var = new v0(this);
            if (ho.b.q() || com.tencent.mm.app.x.INSTANCE.f51246n) {
                Map mapC3 = da.c(strG2, "sysmsg", null);
                boolean zN3 = wk5.i0.n("voipmt", (String) mapC3.get(".sysmsg.$type"), true);
                String str8 = (String) mapC3.get(".sysmsg.voipmt.invite");
                v0Var.invoke(str8 == null ? "" : str8, Boolean.valueOf(zN3));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPInviteMsgDealHelper", "NotificationConfig.isNewVoipMsgNotification() is false and is not in foreground, now return.", null);
            if (kotlin.jvm.internal.o.b(g4.f370969b, "")) {
                com.tencent.mm.sdk.platformtools.e4 e4Var = g4.f370972e;
                if (e4Var.e()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPInviteMsgDealHelper", "voipGetRoomInfoResp is null and time is stopped.", null);
                    g4.f370969b = strG2;
                    e4Var.c(2000L, 2000L);
                    g4.f370970c = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPInviteMsgDealHelper", "steve:voip roominfo stored!! inviteContent :".concat(g4.f370969b), null);
                    g4.f370971d = v0Var;
                    return;
                }
                return;
            }
            return;
        }
        if (mapC2.containsKey(".sysmsg.voipmt.cancel")) {
            String str9 = (String) mapC2.get(".sysmsg.voipmt.cancel");
            String str10 = str9 == null ? "" : str9;
            boolean z18 = x8.f182599a;
            byte[] bytes3 = str10.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
            byte[] bArrDecode2 = Base64.decode(bytes3, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "parseCancel: ", null);
            bv4.m mVarC = bv4.n0.c(s95.m.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.d(bArrDecode2);
            ((s95.m) mVarC).q7(bArrDecode2, true, 0, zN2);
            kotlin.jvm.internal.o.d(strG3);
            i8 i8Var = new i8();
            i8Var.setType(50);
            i8Var.h1(System.currentTimeMillis());
            i8Var.C1(6);
            i8Var.p1(2);
            i8Var.G1(strG3);
            if (ho.b.a()) {
                string = "[" + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mdh) + ']';
            } else {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mdi);
                kotlin.jvm.internal.o.d(string);
            }
            i8Var.g1(string);
            w7 w7Var = ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d;
            kotlin.jvm.internal.o.e(w7Var, "null cannot be cast to non-null type com.tencent.mm.model.IOnNewMsgNotify");
            ((f8) w7Var).a(i8Var);
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }

    public final void b(String str, boolean z16) {
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        byte[] bArrDecode = Base64.decode(bytes, 0);
        boolean z18 = yc4.v.fa().f166578e;
        boolean zH = gp.b.H();
        boolean zAa = ((kb0.r) ((lb0.n) bv4.n0.c(lb0.n.class))).aa();
        int i16 = com.tencent.mm.sdk.platformtools.p5.fa() ? 1 : zAa ? 2 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIP.ILinkVoIPExtension", "parseInvite: inVoIP " + z18 + " inMultitalk " + zH + " busy in wechat " + zAa, null);
        kotlin.jvm.internal.o.d(bArrDecode);
        boolean z19 = i16 == 0;
        fn6 fn6Var = new fn6();
        try {
            fn6Var.parseFrom(bArrDecode);
            ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).da(String.valueOf(fn6Var.f399222e), 2);
            ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).ga(String.valueOf(fn6Var.f399222e), z19, 2);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ILinkVoIP.ILinkVoIPExtension", e16, "hy: unable to parse from data", new Object[0]);
        }
        if (zH) {
            ((t50.t) ((t50.q) bv4.n0.c(t50.q.class))).aa(bArrDecode);
        } else {
            ((s95.m) bv4.n0.c(s95.m.class)).q7(bArrDecode, false, i16, z16);
        }
    }
}
