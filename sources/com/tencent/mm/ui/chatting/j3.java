package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.storage.emotion.EmojiInfo;
import dl.hq;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class j3 {
    public static void A(Context context, String str, com.tencent.mm.storage.i8 i8Var, boolean z16, boolean z17) {
        int i16;
        String str2;
        Object obj;
        String str3;
        String str4 = str;
        if (!D(context, str4, i8Var, "appmsg")) {
            return;
        }
        Object obj2 = null;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "getReaderAppMsgContent: context is null", null);
            return;
        }
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "getReaderAppMsgContent: msg is null", null);
            return;
        }
        if (!nt0.n8.b().F()) {
            return;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        int i17 = 0;
        String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), false);
        if (!yy0.t1.b(strP3) && !strP3.endsWith("hd") && com.tencent.mm.vfs.w6.k(strP3.concat("hd"))) {
            strP3 = strP3.concat("hd");
        }
        try {
            rn0.k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j());
            LinkedList linkedList = k0VarGa.f347349i;
            if (linkedList != null && linkedList.size() > 0) {
                int i18 = 0;
                while (i18 < linkedList.size()) {
                    rn0.q0 q0Var = (rn0.q0) linkedList.get(i18);
                    rn0.q qVar = new rn0.q();
                    if (vt0.m.a(q0Var.f347520r)) {
                        try {
                            w3.c(str4, z16, w3.a(str4, q0Var), q0Var.f347525w);
                            obj = obj2;
                            str3 = strP3;
                        } catch (Exception e16) {
                            e = e16;
                            i16 = i17;
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingEditModeLogic", e, "", new Object[i16]);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "send app msg error : %s", e.getLocalizedMessage());
                            return;
                        }
                    } else {
                        qVar.f347423f = q0Var.f347508d;
                        qVar.f347427g = q0Var.f347515n;
                        qVar.f347431h = "view";
                        qVar.f347435i = 5;
                        qVar.f347439j = q0Var.f347509e;
                        qVar.f347487v = k0VarGa.f347346f;
                        qVar.f347491w = k0VarGa.f347347g;
                        qVar.f347495x = k0VarGa.f347348h;
                        qVar.f347499y = rn0.f0.j(q0Var);
                        rn0.f fVar = new rn0.f();
                        int i19 = q0Var.f347516o;
                        fVar.f347255b = i19;
                        fVar.f347261h = q0Var.I;
                        if (i19 == 5) {
                            fVar.f347263j = q0Var.G;
                            str3 = strP3;
                            fVar.f347256c = (int) q0Var.f347512h;
                            fVar.f347257d = q0Var.f347519q;
                            fVar.f347258e = q0Var.E;
                            fVar.f347259f = q0Var.F;
                        } else {
                            str3 = strP3;
                        }
                        qVar.f(fVar);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347499y) && !com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347487v)) {
                            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(qVar.f347487v);
                            if (q0VarQ0 != null) {
                                qVar.f347499y = q0VarQ0.c();
                            }
                        }
                        String strT = rn0.q.t(qVar, null, null);
                        if (q0Var.f347516o == 19) {
                            xi1.h hVar = xi1.h.f423997a;
                            rn0.o0 o0VarE = hVar.e(i8Var.j(), i18);
                            FinderObject finderObjectD = hVar.d(o0VarE.f347380g, o0VarE.f347379f);
                            if (finderObjectD != null) {
                                strT = rn0.q.t(((f12.m2) ((pp2.w9) bv4.n0.c(pp2.w9.class))).aa(finderObjectD), null, null);
                            }
                        }
                        obj = null;
                        ((b45.u5) p53.s1.a()).da(str4, com.tencent.mm.sdk.platformtools.x8.x1(str3), strT, null);
                    }
                    i18++;
                    obj2 = obj;
                    strP3 = str3;
                    i17 = 0;
                }
                return;
            }
            String str5 = strP3;
            boolean z18 = true;
            if (i8Var.n2() || i8Var.w2()) {
                String strA = nt0.k2.a("" + i8Var.P0());
                nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
                i2VarC.i("prePublishId", "msg_" + i8Var.P0());
                i2VarC.i("preUsername", com.tencent.mm.ui.chatting.viewitems.a0.r(i8Var, z16, false));
                i2VarC.i("preChatName", i8Var.V0());
                i2VarC.i("preMsgIndex", 0);
                i2VarC.i("sendAppMsgScene", 1);
                ((pq3.o4) ((cw3.k0) bv4.n0.c(cw3.k0.class))).aa("adExtStr", i2VarC, i8Var);
                str2 = strA;
            } else {
                str2 = null;
            }
            if (i8Var.q2()) {
                ww.v0 v0Var = ww.v0.f417734a;
                bn4.b bVarB = v0Var.b(i8Var);
                String strC = v0Var.c(bVarB);
                if (!com.tencent.mm.vfs.w6.k(strC) && (!v0Var.a(bVarB) || com.tencent.mm.ui.chatting.component.w3.b(i8Var, strC))) {
                    z18 = false;
                }
                if (!z18) {
                    ((b45.u5) p53.s1.a()).Fa(str4, context.getResources().getString(R.string.uv), nt0.b2.A(str), 0);
                    return;
                }
            }
            if (!i8Var.q2() || !((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
                ((b45.u5) p53.s1.a()).fa(str, com.tencent.mm.sdk.platformtools.x8.x1(str5), i8Var.j(), str2, nt0.s9.u(i8Var.G), p53.k1.a(i8Var), pz4.x0.b(i8Var), z17);
                return;
            }
            nt0.u6 u6Var = new nt0.u6();
            u6Var.f314487b = i8Var.getMsgId();
            u6Var.f314488c = i8Var.V0();
            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str4 == null) {
                str4 = "";
            }
            js.b0 b0Var = new js.b0(str4, "");
            b0Var.f283268g = u6Var;
            b0Var.f283266e = "multi_forward_file_msg";
            b45.z.f12482a.c(b0Var);
        } catch (Exception e17) {
            e = e17;
            i16 = 0;
        }
    }

    public static void B(Context context, String str, String str2, int i16, boolean z16) {
        try {
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            i8Var.g1(str2);
            i8Var.p1(i16);
            A(context, str, i8Var, z16, !com.tencent.mm.sdk.platformtools.x8.K0(str2));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingEditModeLogic", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "retransmit sigle app msg error : %s", e16.getLocalizedMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void C(android.content.Context r26, java.lang.String r27, com.tencent.mm.storage.i8 r28) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.j3.C(android.content.Context, java.lang.String, com.tencent.mm.storage.i8):void");
    }

    public static boolean D(Context context, String str, com.tencent.mm.storage.i8 i8Var, String str2) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "send %s fail, context is null", str2);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "send %s fail, username is null", str2);
            return false;
        }
        if (i8Var != null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "send %s fail, msg is null", str2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(aw0.t2 r28, java.lang.String r29, java.lang.String r30, int r31, int r32, java.lang.String r33, int r34, g73.a r35) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.j3.a(aw0.t2, java.lang.String, java.lang.String, int, int, java.lang.String, int, g73.a):void");
    }

    public static String b(String str, int i16, boolean z16) {
        return (z16 && str != null && i16 == 0) ? nt0.g9.u(str) : str;
    }

    public static int c(List list) {
        int i16 = 0;
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "get invalid send to friend msg num error, select item empty", null);
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            if (i8Var.e3() || y(i8Var) || i8Var.O2() || t(i8Var) || x(i8Var) || j(i8Var)) {
                i16++;
            }
        }
        return i16;
    }

    public static boolean d(boolean z16, List list, String str, rn0.i1 i1Var) {
        char c16;
        char c17;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "check contain invalid send to friend msg error, select item empty", null);
            return false;
        }
        char c18 = '1';
        int i16 = 977272881;
        if (list.size() == 1 && ((i1Var != null && i1Var.x6()) || z16)) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) list.get(0);
            return ((l(i8Var) && (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_forward_card, 0) == 1) || m(i8Var) || u(i8Var, str) || v(i8Var))) || i8Var.e3() || y(i8Var) || t(i8Var) || x(i8Var) || i8Var.getType() == -1879048186 || i8Var.getType() == 318767153 || i8Var.getType() == 977272881 || (i8Var.getType() == 486539313 && z16) || o(i8Var) || j(i8Var) || k(i8Var) || i(i8Var) || h(i8Var) || f(i8Var, z16) || g(i8Var) || i8Var.getType() == 788529201 || i8Var.getType() == 1076887601 || i8Var.getType() == 889192497 || i8Var.getType() == -2130706383 || i8Var.getType() == -2113929167 || i8Var.getType() == 922746929) ? false : true;
        }
        Iterator it = list.iterator();
        boolean z17 = true;
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) it.next();
            if ((i1Var == null || !i1Var.x6()) && !z16) {
                c16 = c18;
                if (w(i8Var2) || i8Var2.getType() == 788529201 || i8Var2.getType() == 1076887601) {
                    c17 = '1';
                } else {
                    c17 = '1';
                    if (i8Var2.getType() == 889192497 || i8Var2.getType() == 922746929) {
                    }
                }
                it.remove();
                z17 = false;
            } else {
                boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_forward_card, 0) == 1;
                if (i8Var2.e3() || y(i8Var2) || t(i8Var2) || x(i8Var2) || i8Var2.getType() == -1879048186 || ((i8Var2.getType() == 486539313 && z16) || o(i8Var2) || j(i8Var2) || ((w(i8Var2) && ((i1Var == null || !i1Var.x6()) && !z16)) || i8Var2.getType() == 318767153 || i8Var2.getType() == i16 || ((l(i8Var2) && (!z18 || m(i8Var2) || u(i8Var2, str) || v(i8Var2))) || k(i8Var2) || i(i8Var2) || h(i8Var2) || f(i8Var2, z16) || g(i8Var2) || i8Var2.getType() == 788529201 || i8Var2.getType() == 1076887601 || i8Var2.getType() == 889192497 || i8Var2.getType() == 922746929 || i8Var2.getType() == 536936497)))) {
                    c16 = '1';
                } else {
                    c16 = '1';
                    if (i8Var2.getType() == -2130706383 || i8Var2.getType() == -2113929167) {
                    }
                    c17 = '1';
                }
                it.remove();
                z17 = false;
                c17 = '1';
            }
            c18 = c16;
            i16 = 977272881;
        }
        return z17;
    }

    public static void e(EmojiInfo emojiInfo, String str, rn0.q qVar) {
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        String strX0 = emojiInfo.X0();
        if (com.tencent.mm.vfs.w6.l(strX0 + "_thumb") > 0) {
            wXMediaMessage.thumbData = com.tencent.mm.vfs.w6.O(strX0 + "_thumb", 0, (int) com.tencent.mm.vfs.w6.l(strX0 + "_thumb"));
        } else {
            try {
                InputStream inputStreamF = com.tencent.mm.vfs.w6.F(strX0);
                wXMediaMessage.setThumbImage(com.tencent.mm.sdk.platformtools.j.c(inputStreamF, 1.0f));
                inputStreamF.close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingEditModeLogic", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "sendAppMsgEmoji Fail cause there is no thumb", null);
            }
        }
        wXMediaMessage.mediaObject = new WXEmojiObject(strX0);
        if (qVar != null) {
            com.tencent.mm.pluginsdk.model.app.t0.H(qVar, wXMediaMessage, str, emojiInfo.getMd5(), null, 0, null, null, null, null, null, null);
        } else {
            com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, emojiInfo.field_app_id, null, str, 1, emojiInfo.getMd5());
        }
    }

    public static boolean f(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        rn0.q qVarU;
        return z16 && i8Var != null && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 33 && qVarU.f347438i2 == 1;
    }

    public static boolean g(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        rn0.q qVarU = rn0.q.u(i8Var.J0() == 0 ? nt0.g9.u(i8Var.j()) : i8Var.j());
        if (qVarU != null) {
            return qVarU.B2 == 1;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "isAppbrandForbidForwardMsg, parse app message content fail", null);
        return false;
    }

    public static boolean h(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "isAppbrandForbidForwardMsg, check msg error, msg is null", null);
            return true;
        }
        rn0.q qVarU = rn0.q.u(i8Var.J0() == 0 ? nt0.g9.u(i8Var.j()) : i8Var.j());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "isAppbrandForbidForwardMsg, parse app message content fail", null);
            return false;
        }
        if (qVarU.f347462o2 != 0) {
            return true;
        }
        int i16 = qVarU.f347435i;
        if (i16 == 33 && qVarU.f347438i2 == 3) {
            return true;
        }
        if (i16 == 36 && qVarU.f347438i2 == 3) {
            return true;
        }
        if (i16 == 46 && qVarU.f347438i2 == 3) {
            return true;
        }
        if (i16 != 44 || (qVarU.f347438i2 != 3 && qVarU.r(false))) {
            return qVarU.f347435i == 48 && qVarU.f347438i2 == 3;
        }
        return true;
    }

    public static boolean i(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null || !i8Var.w2()) {
            return false;
        }
        long msgId = i8Var.getMsgId();
        String strJ = i8Var.j();
        rj.j jVar = rn0.f0.f347272a;
        return strJ != null && ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(msgId, strJ).f347350m == 1;
    }

    public static boolean j(com.tencent.mm.storage.i8 i8Var) {
        return i8Var.getType() == 436207665 || i8Var.getType() == 469762097;
    }

    public static boolean k(com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        return i8Var != null && i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 6 && qVarU.f347447l >= 1073741824;
    }

    public static boolean l(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.N2() || !i8Var.H2()) {
            return false;
        }
        com.tencent.mm.storage.b8 b8VarP3 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j());
        return com.tencent.mm.sdk.platformtools.x8.K0(b8VarP3.f183259a) || !nt0.b2.E(b8VarP3.f183259a);
    }

    public static boolean m(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.N2()) {
            return false;
        }
        com.tencent.mm.storage.b8 b8VarP3 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j());
        String str = b8VarP3.f183259a;
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "getView : parse possible friend msg failed", null);
        }
        int i16 = b8VarP3.f183275q;
        Set set = nt0.b2.f314095a;
        return !com.tencent.mm.storage.d3.C3(i16) && i8Var.getType() == 42 && (i8Var.F & 512) > 0;
    }

    public static boolean n(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.storage.b8 b8VarP3 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j());
        String str = b8VarP3.f183259a;
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "getView : parse possible friend msg failed", null);
        }
        int i16 = b8VarP3.f183275q;
        Set set = nt0.b2.f314095a;
        return !com.tencent.mm.storage.d3.C3(i16) && i8Var.getType() == 42 && (i8Var.F & 2048) > 0;
    }

    public static boolean o(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null || qVarU.f347435i != 16) {
            return qVarU != null && qVarU.f347435i == 34;
        }
        return true;
    }

    public static boolean p(List list) {
        aw0.h3 h3VarD;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                if (i8Var.isVideo() && (h3VarD = aw0.h3.f9767h.d(i8Var.Q0())) != null && h3VarD.f9771b) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean q(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                if (i8Var.isVideo() && com.tencent.mm.pluginsdk.model.q2.d(i8Var.I0())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean r(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((com.tencent.mm.storage.i8) it.next()).X2()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean s(java.util.List r17) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.j3.s(java.util.List):boolean");
    }

    public static boolean t(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeLogic", "check is game msg error, msg is null", null);
            return true;
        }
        if (i8Var.n2()) {
            return false;
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeLogic", "parse app message content fail", null);
            return false;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        return mVarI != null && mVarI.k();
    }

    public static boolean u(com.tencent.mm.storage.i8 i8Var, String str) {
        String str2 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j()).f183259a;
        if (str2 == null || str2.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "getView : parse possible friend msg failed", null);
            return false;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_forward_card, 0) == 1) {
            return com.tencent.mm.storage.d3.d4(str) || com.tencent.mm.storage.d3.e4(str) || i8Var.getType() == 66;
        }
        return false;
    }

    public static boolean v(com.tencent.mm.storage.i8 i8Var) {
        return (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_forward_card, 0) == 1) && i8Var.getType() == 67;
    }

    public static boolean w(com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        if (i8Var == null || (qVarU = rn0.q.u(i8Var.j())) == null || qVarU.f347435i != 19) {
            return false;
        }
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 0;
        hqVar.f213061b = qVarU.f347428g0;
        recordOperationEvent.e();
        s95 s95Var = recordOperationEvent.f52013h.f213178a;
        if (s95Var != null) {
            Iterator it = s95Var.f409735f.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.X1)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeLogic", "record type subDataItem contain tpurl, type:%d", Integer.valueOf(zk0Var.I));
                    return true;
                }
            }
        }
        String str = qVarU.f347428g0;
        return str != null && str.contains("<recordxml>");
    }

    public static boolean x(com.tencent.mm.storage.i8 i8Var) {
        return i8Var.getType() == 419430449;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x007e, code lost:
    
        if (((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).T(r5.field_groupId) != false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean y(com.tencent.mm.storage.i8 r5) {
        /*
            r0 = 1
            if (r5 != 0) goto Lc
            r5 = 0
            java.lang.String r1 = "MicroMsg.ChattingEditModeLogic"
            java.lang.String r2 = "check is store emoji error, msg is null"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r2, r5)
            return r0
        Lc:
            boolean r1 = r5.p2()
            java.lang.Class<qt1.s> r2 = qt1.s.class
            if (r1 == 0) goto L45
            com.tencent.mm.storage.c4 r1 = new com.tencent.mm.storage.c4
            java.lang.String r3 = r5.j()
            r1.<init>(r3)
            java.lang.String r5 = r5.X1()
            rn0.q r5 = rn0.q.u(r5)
            if (r5 != 0) goto L30
            rn0.q r5 = new rn0.q
            r5.<init>()
            java.lang.String r1 = r1.f183300d
            r5.f347463p = r1
        L30:
            bv4.m r1 = bv4.n0.c(r2)
            qt1.s r1 = (qt1.s) r1
            gz.g r1 = (gz.g) r1
            uo4.a r1 = r1.aa()
            java.lang.String r5 = r5.f347463p
            cu1.h r1 = (cu1.h) r1
            com.tencent.mm.storage.emotion.EmojiInfo r5 = r1.N(r5)
            goto L57
        L45:
            bv4.m r1 = bv4.n0.c(r2)
            qt1.s r1 = (qt1.s) r1
            gz.g r1 = (gz.g) r1
            uo4.a r1 = r1.aa()
            cu1.h r1 = (cu1.h) r1
            com.tencent.mm.storage.emotion.EmojiInfo r5 = r1.M(r5)
        L57:
            r1 = 0
            if (r5 == 0) goto L81
            int r3 = r5.field_catalog
            ht4.e0 r4 = com.tencent.mm.storage.emotion.EmojiInfo.f183366z2
            r4 = 81
            if (r3 == r4) goto L80
            java.lang.String r3 = r5.field_groupId
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 != 0) goto L81
            bv4.m r2 = bv4.n0.c(r2)
            qt1.s r2 = (qt1.s) r2
            gz.g r2 = (gz.g) r2
            uo4.a r2 = r2.aa()
            java.lang.String r3 = r5.field_groupId
            cu1.h r2 = (cu1.h) r2
            boolean r2 = r2.T(r3)
            if (r2 == 0) goto L81
        L80:
            return r1
        L81:
            if (r5 == 0) goto L8a
            boolean r5 = r5.I0()
            if (r5 == 0) goto L8a
            return r0
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.j3.y(com.tencent.mm.storage.i8):boolean");
    }

    public static boolean z(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "isTeenModeAuthForbidForwardMsg, check msg error, msg is null", null);
            return true;
        }
        rn0.q qVarU = rn0.q.u(i8Var.J0() == 0 ? nt0.g9.u(i8Var.j()) : i8Var.j());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeLogic", "isTeenModeAuthForbidForwardMsg, parse app message content fail", null);
            return false;
        }
        int i16 = qVarU.f347435i;
        return i16 == 83 || i16 == 102 || i16 == 103 || i16 == 84;
    }
}
