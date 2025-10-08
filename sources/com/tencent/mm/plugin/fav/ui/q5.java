package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;
import wq4.al0;
import wq4.cl0;
import wq4.jl0;
import wq4.u26;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class q5 {
    public static void a(Context context, String str, zk0 zk0Var) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vz1.o1.x(zk0Var));
        u26 u26Var = null;
        if (!r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "sendShortVideo, error! data not existed", null);
            return;
        }
        String strD = d(zk0Var);
        r6Var.o();
        cl0 cl0Var = zk0Var.F1;
        if (cl0Var != null) {
            u26Var = new u26();
            u26Var.f411254i = cl0Var.f396536i;
            u26Var.f411253h = cl0Var.f396535h;
            u26Var.f411250e = cl0Var.f396532e;
            u26Var.f411249d = cl0Var.f396531d;
            u26Var.f411251f = cl0Var.f396533f;
            u26Var.f411255m = cl0Var.f396537m;
            u26Var.f411256n = cl0Var.f396538n;
            u26Var.f411252g = cl0Var.f396534g;
        }
        u26 u26Var2 = u26Var;
        if (u26Var2 != null) {
            ((b45.u5) p53.s1.a()).Ka(context, str, r6Var.o(), strD, 62, zk0Var.f416120y, u26Var2, false, false, zk0Var.I1, zk0Var.f416086h2, null);
        } else {
            ((b45.u5) p53.s1.a()).Na(context, str, r6Var.o(), strD, 62, zk0Var.f416120y, false, false, zk0Var.I1, zk0Var.f416086h2);
        }
    }

    public static void b(Context context, String toUser, zk0 zk0Var) throws Throwable {
        rn0.g1 g1Var;
        jl0 jl0Var;
        String string;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vz1.o1.x(zk0Var));
        u26 u26Var = null;
        if (r6Var.m()) {
            com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(vz1.o1.U(zk0Var));
            if (r6Var2.m()) {
                string = r6Var2.o();
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(vz1.o1.F());
                String str = zk0Var.G;
                sb6.append(rj.k.g((str != null ? str : "").getBytes()));
                string = sb6.toString();
            }
            String str2 = string;
            r6Var.o();
            cl0 cl0Var = zk0Var.F1;
            if (cl0Var != null) {
                u26Var = new u26();
                u26Var.f411254i = cl0Var.f396536i;
                u26Var.f411253h = cl0Var.f396535h;
                u26Var.f411250e = cl0Var.f396532e;
                u26Var.f411249d = cl0Var.f396531d;
                u26Var.f411251f = cl0Var.f396533f;
                u26Var.f411255m = cl0Var.f396537m;
                u26Var.f411256n = cl0Var.f396538n;
            }
            u26 u26Var2 = u26Var;
            if (u26Var2 != null) {
                ((b45.u5) p53.s1.a()).Ka(context, toUser, r6Var.o(), str2, 1, zk0Var.f416120y, u26Var2, false, false, zk0Var.I1, zk0Var.f416086h2, null);
                return;
            } else {
                ((b45.u5) p53.s1.a()).Na(context, toUser, r6Var.o(), str2, 1, zk0Var.f416120y, false, false, zk0Var.I1, zk0Var.f416086h2);
                return;
            }
        }
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (jl0Var = al0Var.f394877x) == null) {
            g1Var = null;
        } else {
            g1Var = new rn0.g1();
            g1Var.f399814d = jl0Var.f402515s;
            g1Var.f399815e = jl0Var.f402516t;
            g1Var.f399816f = jl0Var.f402509m;
            g1Var.f399817g = zk0Var.f416077d;
            g1Var.f399818h = jl0Var.f402514r;
            g1Var.f399819i = jl0Var.f402508i;
            g1Var.f399820m = jl0Var.f402505f;
            g1Var.f399821n = jl0Var.f402506g;
            g1Var.f399822o = zk0Var.A;
            g1Var.f399823p = jl0Var.f402510n;
            g1Var.f399824q = jl0Var.f402511o;
        }
        if (g1Var != null) {
            sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
            v5 v5Var = new v5();
            ((rj1.f0) uVar).getClass();
            kotlin.jvm.internal.o.g(toUser, "toUser");
            com.tencent.mm.plugin.webview.ui.tools.media.j0.f175731a.a(toUser, g1Var, "", v5Var);
            return;
        }
        String str3 = zk0Var.A;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return;
        }
        WXVideoObject wXVideoObject = new WXVideoObject();
        wXVideoObject.videoUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXVideoObject);
        String str4 = zk0Var.f416077d;
        String string2 = context.getResources().getString(R.string.cdy);
        if (str4 == null) {
            str4 = string2;
        }
        wXMediaMessage.mediaObject = wXVideoObject;
        wXMediaMessage.title = str4;
        wXMediaMessage.description = zk0Var.f416081f;
        byte[] bArrX1 = com.tencent.mm.sdk.platformtools.x8.x1(vz1.o1.U(zk0Var));
        wXMediaMessage.thumbData = bArrX1;
        if (bArrX1 == null) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(vz1.o1.F());
            String str5 = zk0Var.G;
            sb7.append(rj.k.g((str5 != null ? str5 : "").getBytes()));
            wXMediaMessage.thumbData = com.tencent.mm.sdk.platformtools.x8.x1(sb7.toString());
        }
        rn0.q qVar = new rn0.q();
        qVar.f347471r = 3;
        cl0 cl0Var2 = zk0Var.F1;
        if (cl0Var2 != null) {
            qVar.f347414c2 = cl0Var2.f396536i;
            qVar.Z1 = cl0Var2.f396535h;
            qVar.Y1 = cl0Var2.f396532e;
            qVar.X1 = cl0Var2.f396531d;
            qVar.f347406a2 = cl0Var2.f396533f;
            qVar.f347418d2 = cl0Var2.f396537m;
            qVar.f347422e2 = cl0Var2.f396538n;
        }
        ((b12.z) ((vz1.x3) bv4.n0.c(vz1.x3.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.t0.G(qVar, wXMediaMessage, toUser, null, 0, null);
    }

    public static void c(String str, vz1.d2 d2Var, zk0 zk0Var) throws NoSuchAlgorithmException {
        String strX = vz1.o1.x(zk0Var);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.f416077d)) {
            String str2 = zk0Var.G;
            if (str2 == null) {
                str2 = "";
            }
            String strKa = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Ka(zk0Var.f416077d, str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSendLogic", "copy file from:" + strX + "to:" + strKa + "with ret: " + com.tencent.mm.vfs.w6.d(strX, strKa, false), null);
            strX = strKa;
        }
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.setFilePath(strX);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXFileObject;
        String str3 = zk0Var.f416077d;
        wXMediaMessage.title = str3;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            wXMediaMessage.title = d2Var.field_favProto.f410846q;
        }
        wXMediaMessage.description = zk0Var.f416081f;
        wXMediaMessage.thumbData = com.tencent.mm.sdk.platformtools.x8.x1(vz1.o1.U(zk0Var));
        ((b12.z) ((vz1.x3) bv4.n0.c(vz1.x3.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, "", "", str, 3, null);
    }

    public static String d(zk0 zk0Var) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vz1.o1.U(zk0Var));
        if (r6Var.m()) {
            return r6Var.o();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vz1.o1.F());
        String str = zk0Var.G;
        if (str == null) {
            str = "";
        }
        sb6.append(rj.k.g(str.getBytes()));
        return sb6.toString();
    }

    public static boolean e(zk0 zk0Var) {
        if (zk0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.K)) {
            return false;
        }
        return com.tencent.mm.sdk.platformtools.x8.D0(zk0Var.K, ".htm") || com.tencent.mm.sdk.platformtools.x8.D0(zk0Var.K, "htm");
    }

    public static void f(Context context, String str, vz1.d2 d2Var, zk0 zk0Var, Runnable runnable) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav file, but context is null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav file, but to user is null", null);
            return;
        }
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav file, but info is null", null);
        }
        if (zk0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav file, but dataItem is null", null);
        } else {
            rg0.j1.e().j(new u5(str, d2Var, zk0Var, runnable));
        }
    }

    public static void g(String str, String str2, String str3, String str4, String str5) {
        String strO;
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.setFilePath(str2);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXFileObject;
        wXMediaMessage.title = str3;
        wXMediaMessage.description = str4;
        com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            strO = "";
        } else {
            String strT = vz1.o1.T(str5);
            strO = new com.tencent.mm.vfs.r6(vz1.o1.r(strT), strT).o();
        }
        wXMediaMessage.thumbData = com.tencent.mm.sdk.platformtools.x8.x1(strO);
        ((b12.z) ((vz1.x3) bv4.n0.c(vz1.x3.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, "", "", str, 3, null);
    }

    public static void h(Context context, y5 y5Var, Runnable runnable) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav msg, but context is null", null);
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(y5Var.f95940b)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav msg, but to user is null", null);
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
            return;
        }
        List list = y5Var.f95943e;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav msg, but info is null", null);
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new r5(y5Var, context, runnable));
        }
    }

    public static void i(Context context, String str, String str2, boolean z16, vz1.d2 d2Var, Runnable runnable) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(d2Var);
        linkedList.forEach(new q5$$a());
        y5 y5Var = new y5();
        y5Var.f95940b = str;
        y5Var.f95941c = str2;
        y5Var.f95943e = linkedList;
        y5Var.f95942d = z16;
        h(context, y5Var, runnable);
    }

    public static void j(Context context, String str, String str2, String str3, int i16, String str4, Runnable runnable, String str5) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav video, but context is null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav video, but to user is null", null);
            return;
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str2);
        String str6 = z7VarA.f199965f;
        if (str6 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str6, false, false);
            if (!str6.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav video, but datapath is null or is not exist ", null);
                return;
            }
        }
        rg0.j1.e().j(new w5(context, str, str2, str3, i16, str4, str5, runnable));
    }

    public static void k(Context context, String str, zk0 zk0Var, Runnable runnable) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav video, but context is null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav video, but to user is null", null);
        } else if (zk0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "want to send fav video, but dataItem is null", null);
        } else {
            rg0.j1.e().j(new t5(zk0Var, context, str, runnable));
        }
    }
}
