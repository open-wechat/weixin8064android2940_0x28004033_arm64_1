package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.repairer.config.ilink_voip.RepairConfigVoIPMPMultiPathUsingCellularTipTime;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.IConfCallBack;
import com.tencent.wxmm.v2conference;
import com.tencent.wxmm.v2helper;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import wq4.fn6;
import wq4.gn6;
import wq4.hn6;
import wq4.in6;
import wq4.j40;
import wq4.ln6;
import wq4.mn6;
import wq4.nn6;
import wq4.on6;
import wq4.p40;
import wq4.q40;
import wq4.u46;
import wq4.v40;
import wq4.w40;
import wq4.zm6;

/* loaded from: classes13.dex */
public enum i4 {
    INSTANCE;


    /* renamed from: k2 */
    public static boolean f140812k2 = false;
    public e0 A;
    public final int[] A1;
    public e0 B;
    public int B1;
    public e0 C;
    public boolean C1;
    public e0 D;
    public boolean D1;
    public e0 E;
    public final u[] E1;
    public e0 F;
    public final u[] F1;
    public e0 G;
    public final a G1;
    public e0 H;
    public final boolean H1;
    public e0 I;
    public LinkedList I1;

    /* renamed from: J */
    public e0 f140814J;
    public final LinkedList J1;
    public e0 K;
    public boolean K1;
    public e0 L;
    public final u46 L1;
    public e0 M;
    public boolean M1;
    public e0 N;
    public Network N1;
    public ConnectivityManager.NetworkCallback O1;
    public e0 P;
    public final LinkedList P1;
    public e0 Q;
    public final Object Q1;
    public e0 R;
    public int R1;
    public boolean S;
    public int S1;
    public boolean T;
    public int T1;
    public boolean U;
    public int U1;
    public d4 V;
    public int V1;
    public int W;
    public int W1;
    public boolean X;
    public int X1;
    public final c Y;
    public int Y1;
    public u4 Z;
    public int Z1;

    /* renamed from: a2 */
    public long f140815a2;

    /* renamed from: b2 */
    public long f140816b2;

    /* renamed from: c2 */
    public long f140817c2;

    /* renamed from: d */
    public final n4 f140818d;

    /* renamed from: d2 */
    public final boolean f140819d2;

    /* renamed from: e */
    public final f0 f140820e;

    /* renamed from: e2 */
    public final Map f140821e2;

    /* renamed from: f */
    public final c0 f140822f;

    /* renamed from: f2 */
    public boolean f140823f2;

    /* renamed from: g */
    public final s f140824g;

    /* renamed from: g2 */
    public boolean f140825g2;

    /* renamed from: h */
    public final s4 f140826h;

    /* renamed from: h2 */
    public boolean f140827h2;

    /* renamed from: i */
    public final v f140828i;

    /* renamed from: i2 */
    public final Runnable f140829i2;

    /* renamed from: l1 */
    public long f140830l1;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.q3 f140831m;

    /* renamed from: n */
    public int f140832n;

    /* renamed from: o */
    public c4 f140833o;

    /* renamed from: p */
    public String f140834p;

    /* renamed from: p0 */
    public boolean f140835p0;

    /* renamed from: q */
    public final int f140837q;

    /* renamed from: r */
    public final int f140839r;

    /* renamed from: s */
    public final int f140841s;

    /* renamed from: t1 */
    public boolean f140844t1;

    /* renamed from: u */
    public e0 f140845u;

    /* renamed from: v */
    public e0 f140847v;

    /* renamed from: v1 */
    public LinkedList f140848v1;

    /* renamed from: w */
    public e0 f140849w;

    /* renamed from: w1 */
    public e4 f140850w1;

    /* renamed from: x */
    public e0 f140851x;

    /* renamed from: x1 */
    public int f140853x1;

    /* renamed from: y */
    public e0 f140854y;

    /* renamed from: y0 */
    public String f140855y0;

    /* renamed from: y1 */
    public int f140856y1;

    /* renamed from: z */
    public e0 f140857z;

    /* renamed from: z1 */
    public final int[] f140858z1;

    /* renamed from: t */
    public int f140843t = 0;

    /* renamed from: x0 */
    public int f140852x0 = 0;

    /* renamed from: p1 */
    public String f140836p1 = "";

    /* renamed from: q1 */
    public String f140838q1 = "";

    /* renamed from: r1 */
    public int f140840r1 = 4;

    /* renamed from: s1 */
    public boolean f140842s1 = false;

    /* renamed from: u1 */
    public String f140846u1 = null;

    i4() {
        this.f140837q = 1;
        this.f140839r = 2;
        this.f140841s = 160;
        this.Y = null;
        this.f140835p0 = false;
        this.f140844t1 = false;
        e4 e4Var = e4.ILinkMemberRoleUnknown;
        this.f140850w1 = e4Var;
        this.f140853x1 = 640;
        this.f140856y1 = 480;
        this.f140858z1 = null;
        this.A1 = null;
        this.B1 = 0;
        this.C1 = false;
        this.D1 = true;
        this.E1 = null;
        this.F1 = null;
        this.G1 = null;
        this.I1 = null;
        this.J1 = null;
        this.K1 = false;
        this.L1 = null;
        this.M1 = true;
        this.N1 = null;
        this.O1 = null;
        LinkedList linkedList = new LinkedList();
        this.P1 = linkedList;
        this.Q1 = new Object();
        this.R1 = -1;
        this.S1 = -1;
        this.T1 = -1;
        this.U1 = -1;
        this.V1 = -1;
        this.W1 = -1;
        this.X1 = -1;
        this.Y1 = -1;
        this.Z1 = -1;
        this.f140815a2 = 0L;
        this.f140816b2 = 0L;
        this.f140817c2 = 0L;
        this.f140819d2 = false;
        this.f140821e2 = new ConcurrentHashMap();
        this.f140823f2 = false;
        this.f140825g2 = false;
        this.f140827h2 = false;
        this.f140829i2 = new e3(this);
        this.f140818d = new n4();
        this.f140820e = new f0();
        c0 c0Var = new c0();
        this.f140822f = c0Var;
        this.f140824g = new s(c0Var);
        this.f140826h = new s4(c0Var);
        this.f140828i = new v();
        this.Y = new c(com.tencent.mm.plugin.multitalk.model.e3.sa());
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3("ILink_voip_worker");
        this.f140831m = q3Var;
        q3Var.setLogging(false);
        this.f140832n = 0;
        this.f140834p = null;
        Bundle bundle = (Bundle) com.tencent.mm.ipcinvoker.d0.f("com.tencent.mm", null, f4.class);
        if (bundle != null) {
            vn.v1.a(bundle.getString("device_info", ""));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "hy: can not get device info from mm", null);
        }
        this.S = false;
        this.U = false;
        this.T = false;
        this.V = d4.ILinkErrUnKnown;
        this.W = 0;
        this.f140837q = 1;
        this.f140839r = 2;
        this.f140841s = 160;
        this.f140858z1 = new int[2];
        this.A1 = new int[2];
        this.F1 = new u[2];
        this.E1 = new u[2];
        this.f140853x1 = 640;
        this.f140856y1 = 480;
        this.X = false;
        this.H1 = true;
        this.G1 = new a();
        this.f140850w1 = e4Var;
        this.f140844t1 = false;
        this.I1 = null;
        this.J1 = new LinkedList();
        this.K1 = false;
        this.f140835p0 = false;
        this.L1 = new u46();
        this.N1 = null;
        this.O1 = null;
        linkedList.clear();
        this.M1 = true;
        this.f140815a2 = 0L;
        this.f140817c2 = 0L;
        this.f140816b2 = 0L;
        this.f140819d2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_ilink_not_send_banner_switch, false);
    }

    public static void j(i4 i4Var, b bVar) {
        i4Var.getClass();
        ((my2.v) ((y20.r) bv4.n0.c(y20.r.class))).sa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: initsession : mIsInitedEngine :%b mIsInitingEngine %b mCurrentStatus %d mIsJoiningRoom %b", Boolean.valueOf(i4Var.T), Boolean.valueOf(i4Var.U), Integer.valueOf(i4Var.f140832n), Boolean.valueOf(i4Var.S));
        if (i4Var.U) {
            bVar.a(0, -66, "repeat init engine", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danialguo: initEngine repeat", null);
            return;
        }
        i4Var.U = true;
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("appbrand");
        f0 f0Var = i4Var.f140820e;
        IConfCallBack iConfCallBackA = f0Var.a(false);
        String str = i4Var.f140834p;
        int i16 = i4Var.f140839r;
        int i17 = i4Var.f140841s;
        String[] strArr = g0.f140782a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "hy: init voip", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "prepareOpenVoiceEnv, hasInit " + g0.f140783b, null);
        if (!g0.f140783b) {
            g0.f140783b = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "hy: load so", null);
            String[] strArr2 = g0.f140782a;
            for (int i18 = 0; i18 < 5; i18++) {
                String str2 = strArr2[i18];
                g0.class.getClassLoader();
                eo.d0.n(str2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "load so end", null);
        }
        int iInitSDK = -1;
        try {
            p40 p40VarB = g0.b(null, str, 0, i16, i17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "envInfo:" + new String(p40VarB.toByteArray()) + ",length:" + p40VarB.toByteArray().length, null);
            v2conference v2conferenceVar = g0.f140784c;
            iInitSDK = v2conferenceVar.InitSDK(p40VarB.toByteArray(), p40VarB.toByteArray().length, iConfCallBackA);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "qipengfeng VoipModelResMgr init", null);
            com.tencent.mm.plugin.voip.model.t1 t1Var = com.tencent.mm.plugin.voip.model.t1.f166754a;
            t1Var.d();
            StringBuilder sb6 = new StringBuilder(1024);
            t1Var.b(sb6);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "get ModelRoot: " + sb6.toString() + ", len: " + sb6.toString().length(), null);
            v2conferenceVar.SetAppCmd(com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX, sb6.toString().getBytes(), sb6.toString().length());
            StringBuilder sb7 = new StringBuilder(1024);
            if (v2conferenceVar.audioSampleRate[0] <= 16000) {
                t1Var.c(sb7, 112, 3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "qipengfeng, cln model md5: " + sb7.toString(), null);
                if (sb7.toString().length() > 0 && sb7.toString().length() <= 256) {
                    v2conferenceVar.SetAppCmd(951, sb7.toString().getBytes(), sb7.toString().length());
                }
                sb7.setLength(0);
                t1Var.c(sb7, 112, 13);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "qipengfeng, cfn model md5: " + sb7.toString(), null);
                if (sb7.toString().length() > 0 && sb7.toString().length() <= 256) {
                    v2conferenceVar.SetAppCmd(970, sb7.toString().getBytes(), sb7.toString().length());
                }
            } else {
                t1Var.c(sb7, 112, 4);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "qipengfeng, cln model md5: " + sb7.toString(), null);
                if (sb7.toString().length() > 0 && sb7.toString().length() <= 256) {
                    v2conferenceVar.SetAppCmd(951, sb7.toString().getBytes(), sb7.toString().length());
                }
            }
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_mt_jbm3_params, "unused", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "qipengfeng, Jbm3_mt_params: " + strFa, null);
            if (!strFa.equals("unused")) {
                v2conferenceVar.SetAppCmd(com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g.CTRL_INDEX, strFa.getBytes(), strFa.getBytes().length);
            }
            StringBuilder sb8 = new StringBuilder(1024);
            if (v2conferenceVar.audioSampleRate[0] <= 16000) {
                t1Var.c(sb8, 112, 8);
            } else {
                t1Var.c(sb8, 112, 9);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "dennyliang, HowlSup Model Md5: " + sb8.toString(), null);
            if (sb8.toString().length() > 0 && sb8.toString().length() <= 256) {
                v2conferenceVar.SetAppCmd(952, sb8.toString().getBytes(), sb8.toString().length());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "init ret:" + iInitSDK, null);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkNativeEngine", e16, "envInfo exception", new Object[0]);
        }
        f0Var.b(27, new f1(i4Var));
        if (iInitSDK == 0) {
            i4Var.U = false;
            i4Var.T = true;
            l0 l0Var = l0.INSTANCE;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNetworkMgr", "hy: start listen to network change", null);
            l0Var.a(0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "init engine success", null);
            if (bVar != null) {
                bVar.a(0, 0, null, null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "initEngine failed ret=%d", Integer.valueOf(iInitSDK));
        if (bVar != null) {
            if (iInitSDK == -2) {
                i4Var.V = d4.ILinkErrInitEngineRepeated;
                bVar.a(0, -66, "repeat init engine", null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danialguo: initEngine repeat", null);
            } else {
                i4Var.V = d4.ILinkErrInitEngineFail;
                bVar.a(-10086, -3, "initengine failed", "");
            }
        }
        i4Var.U = false;
        i4Var.W = iInitSDK;
        i4Var.R();
    }

    public static LinkedList k(i4 i4Var, List list, int i16) {
        i4Var.getClass();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nn6 nn6Var = (nn6) it.next();
            if (nn6Var.f405855f == i16) {
                linkedList.add(nn6Var.f405853d);
            }
        }
        return linkedList;
    }

    public static void l(i4 i4Var, w40 w40Var, LinkedList linkedList) {
        LinkedList linkedList2;
        String str = i4Var.f140855y0;
        String str2 = i4Var.f140846u1;
        c0 c0Var = i4Var.f140822f;
        c0Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (w40Var == null || (linkedList2 = w40Var.f413142f) == null || linkedList2.size() == 0) {
            c0Var.f140716a.clear();
        } else {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                v40 v40Var = (v40) it.next();
                w wVar = new w();
                wVar.f141039a = v40Var.f412221d;
                String str3 = v40Var.f412222e;
                wVar.f141040b = str3;
                wVar.f141043e = v40Var.f412224g;
                wVar.f141041c = "";
                x xVarC = c0Var.c(str3);
                if (xVarC != null) {
                    String str4 = xVarC.f141051b;
                    wVar.f141041c = str4;
                    if (str4.equals(str)) {
                        wVar.f141042d = str2;
                    }
                }
                arrayList.add(wVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkMemberMgr", "steve: add member, memberid:%d openid:%s, username:%s, status %d, inviteName:%s", Integer.valueOf(wVar.f141039a), wVar.f141040b, wVar.f141041c, Integer.valueOf(wVar.f141043e), wVar.f141042d);
            }
        }
        c0Var.f140716a = arrayList;
        c0Var.f140720e = arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: updateMembers done! %d, %d, %s, videoMidLst:%s", 0, 0, null, i4Var.I1);
        c0Var.f140722g = w40Var.f413143g;
        LinkedList linkedList3 = w40Var.f413142f;
        if (linkedList3.size() == 0) {
            i4Var.J(0);
            i4Var.K1 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "no member in room. remove the banner", null);
            return;
        }
        LinkedList linkedList4 = i4Var.I1;
        if (linkedList4 != null && linkedList4.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkMemberMgr", "yuemwang videoIdList: " + linkedList4, null);
            Iterator it5 = linkedList4.iterator();
            while (it5.hasNext()) {
                j40 j40Var = (j40) it5.next();
                int i16 = j40Var.f402073e;
                c0Var.g(j40Var.f402072d, (i16 & 4) != 0 ? 101 : (i16 & 8) != 0 ? 102 : 104);
            }
        }
        Iterator it6 = linkedList3.iterator();
        int i17 = 0;
        int i18 = 0;
        while (it6.hasNext()) {
            v40 v40Var2 = (v40) it6.next();
            String str5 = v40Var2.f412222e;
            if (str5 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "member %s memberid %d status %d", str5, Integer.valueOf(v40Var2.f412221d), Integer.valueOf(v40Var2.f412224g));
                int i19 = v40Var2.f412224g;
                if (i19 == 1) {
                    i17++;
                }
                if (i19 == 2 || i19 == 3) {
                    i18++;
                }
            }
        }
        c cVar = i4Var.Y;
        if (i17 == 0) {
            w wVarB = c0Var.b(c0Var.f140721f);
            if (wVarB != null && wVarB.f141043e == 5) {
                cVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onCancelCreateMultiTalk", null);
                com.tencent.mm.sdk.platformtools.x3.h(new i(cVar));
                i4Var.u();
                i4Var.f140831m.postDelayed(new h4(i4Var.f140829i2), 2000L);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "joinedMemberCnt %d joiningMemberCnt %d remove the banner", Integer.valueOf(i17), Integer.valueOf(i18));
            i4Var.J(0);
        } else {
            int i26 = w40Var.f413144h;
            if (i26 == 1 || i26 == 2) {
                if (i4Var.f140855y0.equals(c0Var.f140721f) && w40Var.f413144h == 1) {
                    i4Var.J(1);
                } else {
                    i4Var.J(2);
                }
            }
        }
        int i27 = w40Var.f413144h;
        if (i27 == 2) {
            i4Var.u();
            return;
        }
        if (i27 == 3) {
            i4Var.J(2);
        }
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new h(cVar, c0Var));
        i4Var.K1 = false;
        LinkedList linkedList5 = i4Var.I1;
        if (linkedList5 != null) {
            cVar.e(c0Var, linkedList5);
        }
        if (i4Var.f140832n != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: not in room. do not notify", null);
            return;
        }
        if (i4Var.f140842s1 || i17 <= 1) {
            return;
        }
        i4Var.f140842s1 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve:readyToTalk", null);
        if (i4Var.f140850w1 == e4.ILinkMemberRoleCreate && i4Var.f140855y0.equals(c0Var.f140721f)) {
            i4Var.T(new r1(i4Var));
        }
        i4Var.H(new s1(i4Var));
    }

    public static int m(i4 i4Var, boolean z16) {
        i4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: reset sync, sdkReset %b", Boolean.valueOf(z16));
        if (z16) {
            i4Var.V();
        }
        i4Var.f140818d.b(i4Var.f140834p);
        m0.f140898a = 0;
        m0.f140899b = 0;
        m0.f140900c = 0;
        m0.f140901d = -1;
        m0.f140902e = -1;
        m0.f140903f = -1;
        m0.f140904g = -1;
        m0.f140905h = -1;
        m0.f140906i = -1;
        m0.f140907j = -1;
        m0.f140908k = 0;
        m0.f140909l = -1;
        m0.f140910m = -1;
        m0.f140911n = 0;
        m0.f140912o = 0;
        m0.f140913p = 0;
        m0.f140914q = 0;
        i4Var.f140834p = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danial: cleanUpLongTermCallbacks", null);
        i4Var.f140822f.f140716a.clear();
        c0 c0Var = i4Var.f140822f;
        synchronized (c0Var.f140726k) {
            c0Var.f140726k.clear();
        }
        de5.c cVar = c0Var.f140727l;
        if (cVar != null) {
            cVar.cancel(false);
        }
        i4Var.f140824g.c();
        i4Var.f140826h.a();
        synchronized (i4Var.f140820e) {
            i4Var.f140820e.c(24, i4Var.f140845u);
            i4Var.f140820e.c(28, i4Var.f140854y);
            i4Var.f140820e.c(26, i4Var.f140847v);
            i4Var.f140820e.c(34, i4Var.f140849w);
            i4Var.f140820e.c(20, i4Var.f140851x);
            i4Var.f140820e.c(32, i4Var.f140857z);
            i4Var.f140845u = null;
            i4Var.f140847v = null;
            i4Var.f140851x = null;
            i4Var.f140854y = null;
            i4Var.f140857z = null;
        }
        i4Var.U = false;
        i4Var.f140844t1 = false;
        i4Var.S = false;
        i4Var.f140815a2 = 0L;
        i4Var.f140817c2 = 0L;
        i4Var.f140816b2 = 0L;
        l0 l0Var = l0.INSTANCE;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNetworkMgr", "hy: stop listen to network change", null);
        l0Var.a(1);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:388:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x06c4  */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int B(byte[] r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 1800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ilinkservice.i4.B(byte[], int, int, int):int");
    }

    public int D(int i16, byte[] bArr, int i17) {
        return g0.c(i16, bArr, i17);
    }

    public void E() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "In networkRequestViaCellular", null);
        if (eo.h.c(21)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addTransportType(0);
            builder.addCapability(12);
            NetworkRequest networkRequestBuild = builder.build();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "NetworkRequest toString: " + networkRequestBuild.toString() + " hashCode: " + networkRequestBuild.hashCode(), null);
            try {
                connectivityManager.requestNetwork(networkRequestBuild, new t3(this));
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "missing the appropriate permissions", null);
            }
        }
    }

    public void F() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: onCameraStop", null);
        H(new o3(this));
    }

    public void G(boolean z16) {
        Object[] objArr = new Object[1];
        objArr[0] = z16 ? "yes" : "no";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "onMicSwitch: %s", objArr);
        H(new m3(this, z16));
    }

    public void H(Runnable runnable) {
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f140831m;
        if (q3Var.getSerialTag().equals(ee5.b.e())) {
            runnable.run();
        } else {
            q3Var.post(new h4(runnable));
        }
    }

    public void I(byte[] bArr, int i16) {
        fn6 fn6Var = new fn6();
        try {
            fn6Var.parseFrom(bArr);
            long j16 = fn6Var.f399222e;
            if (j16 == 0 && fn6Var.f399226i == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "invalid inviteMsg, ignore", null);
                return;
            }
            Map map = this.f140821e2;
            if (map != null) {
                if (((ConcurrentHashMap) map).get(Long.valueOf(j16)) == null) {
                    ((ConcurrentHashMap) map).put(Long.valueOf(fn6Var.f399222e), fn6Var);
                }
            }
            this.S = true;
            this.f140816b2 = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recvnotify roomid %d", Long.valueOf(fn6Var.f399222e));
            H(new o0(this, fn6Var));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkService", e16, "hy: unable to parse from data", new Object[0]);
        }
    }

    public final void J(int i16) {
        if (this.f140819d2) {
            return;
        }
        c0 c0Var = this.f140822f;
        ArrayList arrayListA = c0Var.a();
        LinkedList linkedList = new LinkedList();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "send banner msg for wxgroupid %s sdkgroupid %s roomid %d seq %d bannerstatus %d", c0Var.f140719d, c0Var.f140723h, Long.valueOf(c0Var.f140717b), Long.valueOf(c0Var.f140722g), Integer.valueOf(i16));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            on6 on6Var = new on6();
            nn6 nn6Var = new nn6();
            nn6Var.f405853d = wVar.f141041c;
            nn6Var.f405854e = wVar.f141040b;
            on6Var.f406691d = nn6Var;
            on6Var.f406692e = wVar.f141043e;
            linkedList.add(on6Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "sendBannerMsg:username %s, openid %s, status %d", wVar.f141041c, wVar.f141040b, Integer.valueOf(wVar.f141043e));
        }
        zm6 zm6Var = new zm6();
        zm6Var.f416223d = c0Var.f140719d;
        zm6Var.f416224e = c0Var.f140717b;
        String str = c0Var.f140723h;
        zm6Var.f416225f = str;
        zm6Var.f416226g = linkedList;
        zm6Var.f416227h = c0Var.f140722g;
        zm6Var.f416228i = i16;
        zm6Var.f416229m = c0Var.f140721f;
        if ((str == null || str.equals("")) && zm6Var.f416228i != 0) {
            return;
        }
        this.Y.d(zm6Var);
        w wVarB = c0Var.b(this.f140855y0);
        String str2 = wVarB != null ? wVarB.f141040b : null;
        com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
        String str3 = c0Var.f140719d;
        long j16 = c0Var.f140717b;
        String str4 = this.f140855y0;
        this.f140828i.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ln6();
        lVar.f66575b = new mn6();
        lVar.f66577d = 3878;
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipmtsendbannermsg";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        nn6 nn6Var2 = new nn6();
        nn6Var2.f405853d = str4;
        nn6Var2.f405854e = str2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ln6 ln6Var = (ln6) oVarA.f66620a.f66594a;
        ln6Var.f404281f = nn6Var2;
        ln6Var.f404279d = str3;
        try {
            ln6Var.f404280e = com.tencent.mm.protobuf.g.b(zm6Var.toByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkCGIImp", e16, "hy: error when convert to byte array", new Object[0]);
        }
        ((z30.i) xVar).aa(oVarA, new p2(this));
    }

    public void L(long j16, String str) {
        this.f140855y0 = str;
        this.f140830l1 = j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "set name=%s, uin=%d", str, Long.valueOf(j16));
    }

    public void M(boolean z16) {
        s sVar = this.f140824g;
        try {
            sVar.c();
            if (z16 && this.f140832n == 1) {
                sVar.b();
                boolean zE = sVar.e();
                boolean zF = sVar.f(this.M1);
                if (zE && zF) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "setRecordDevActive restart audio device OK!", null);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "setRecordDevActive active: " + z16, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "setRecordDevActive active: " + z16 + ", error:" + th6, null);
        }
    }

    public final void O() {
        w1 w1Var = new w1(this);
        this.f140851x = w1Var;
        this.f140820e.b(20, w1Var);
        this.f140820e.b(21, new y1(this));
        a2 a2Var = new a2(this);
        this.f140845u = a2Var;
        this.f140820e.b(24, a2Var);
        c2 c2Var = new c2(this);
        this.f140847v = c2Var;
        this.f140820e.b(26, c2Var);
        h2 h2Var = new h2(this);
        this.f140849w = h2Var;
        this.f140820e.b(34, h2Var);
        c0 c0Var = this.f140822f;
        j2 j2Var = new j2(this);
        synchronized (c0Var.f140726k) {
            c0Var.f140726k.add(j2Var);
        }
        c0 c0Var2 = this.f140822f;
        c0Var2.f140727l = ((rd5.t0) rd5.t0.f344539d).d(c0Var2.f140728m, 1000L, 1000L);
        l2 l2Var = new l2(this);
        this.f140854y = l2Var;
        this.f140820e.b(28, l2Var);
        n2 n2Var = new n2(this);
        this.f140857z = n2Var;
        this.f140820e.b(32, n2Var);
    }

    public void P(v4 v4Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "setVideoFrameCallback: " + v4Var, null);
        f0 f0Var = this.f140820e;
        if (f0Var != null) {
            f0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeCallbackMgr", "setFrameCallback: " + v4Var, null);
            f0Var.f140774c = v4Var;
        }
    }

    public final void Q(b bVar) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: require exit. try exit exit again", null);
        r(bVar, -10086, -9, "interrupted because already cancelled or entered background");
        w(this.f140833o);
        this.X = false;
    }

    public final void R() {
        String str = this.f140855y0;
        c0 c0Var = this.f140822f;
        w wVarB = c0Var.b(str);
        String str2 = "," + c0Var.f140719d + "," + c0Var.f140723h + "," + c0Var.f140717b + "," + c0Var.f140718c + "," + this.f140823f2 + "," + this.f140825g2 + "," + this.f140827h2 + "," + this.f140832n + "," + this.T + "," + this.f140815a2 + "," + this.f140817c2 + "," + this.f140816b2 + "," + this.W + "," + this.V.ordinal() + "," + (wVarB != null ? wVarB.f141039a : -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "do svr report logid20434: %s", str2);
        this.V = d4.ILinkErrUnKnown;
        gn6 gn6Var = new gn6();
        gn6Var.f400101d = 20434;
        gn6Var.f400102e = str2;
        LinkedList linkedList = new LinkedList();
        linkedList.add(gn6Var);
        w wVarB2 = c0Var.b(this.f140855y0);
        String str3 = wVarB2 != null ? wVarB2.f141040b : null;
        com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
        String str4 = c0Var.f140719d;
        String str5 = c0Var.f140723h;
        String str6 = this.f140855y0;
        this.f140828i.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hn6();
        lVar.f66575b = new in6();
        lVar.f66577d = 4237;
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipmtreportlog";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        hn6 hn6Var = (hn6) oVarA.f66620a.f66594a;
        nn6 nn6Var = new nn6();
        nn6Var.f405853d = str6;
        nn6Var.f405854e = str3;
        hn6Var.f400927f = nn6Var;
        hn6Var.f400925d = str4;
        hn6Var.f400926e = str5;
        hn6Var.f400928g = linkedList;
        ((z30.i) xVar).aa(oVarA, new o2(this));
    }

    public final void S(b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: try trigger AcceptSucc: %b %b %b", Boolean.valueOf(this.f140823f2), Boolean.valueOf(this.f140825g2), Boolean.valueOf(this.f140827h2));
        if (this.f140823f2 && this.f140827h2 && this.f140825g2) {
            if (this.X) {
                Q(bVar);
                return;
            }
            this.f140826h.b();
            s sVar = this.f140824g;
            boolean zE = sVar.e();
            boolean zF = sVar.f(this.M1);
            m0.f140898a = (zE && zF) ? 0 : 1;
            m0.f140900c = zE ? 0 : sVar.a();
            m0.f140899b = (zF || sVar.f140959b == null) ? 0 : sVar.f140959b.f392673a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danial: start play playRet %b recordRet %b", Boolean.valueOf(zE), Boolean.valueOf(zF));
            if (zE && zF) {
                o(bVar, 0, 0, "ok");
            } else {
                p(bVar);
            }
        }
    }

    public final void T(b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: try trigger InviteSucc: %b %b %b %b %b", Boolean.valueOf(this.f140823f2), Boolean.valueOf(this.f140825g2), Boolean.valueOf(this.f140827h2), Boolean.valueOf(this.f140842s1), Boolean.valueOf(this.f140844t1));
        if (this.f140823f2 && this.f140827h2 && this.f140825g2 && this.f140842s1 && !this.f140844t1) {
            if (this.X) {
                Q(bVar);
                return;
            }
            this.f140826h.b();
            s sVar = this.f140824g;
            boolean zE = sVar.e();
            boolean zF = sVar.f(this.M1);
            m0.f140898a = (zE && zF) ? 0 : 1;
            m0.f140900c = zE ? 0 : sVar.a();
            m0.f140899b = zF ? 0 : sVar.f140959b == null ? 0 : sVar.f140959b.f392673a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danial: start play playRet %b recordRet %b", Boolean.valueOf(zE), Boolean.valueOf(zF));
            if (!zE || !zF) {
                p(bVar);
            } else {
                q(bVar, 0, 0, "ok", null);
                this.f140844t1 = true;
            }
        }
    }

    public final void U(b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: try trigger JoinSucc: %b %b %b", Boolean.valueOf(this.f140823f2), Boolean.valueOf(this.f140825g2), Boolean.valueOf(this.f140827h2));
        if (this.f140823f2 && this.f140827h2 && this.f140825g2) {
            if (this.X) {
                Q(bVar);
                return;
            }
            this.f140826h.b();
            s sVar = this.f140824g;
            boolean zE = sVar.e();
            boolean zF = sVar.f(this.M1);
            m0.f140898a = (zE && zF) ? 0 : 1;
            m0.f140900c = zE ? 0 : sVar.a();
            m0.f140899b = (zF || sVar.f140959b == null) ? 0 : sVar.f140959b.f392673a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danial: start play playRet %b recordRet %b", Boolean.valueOf(zE), Boolean.valueOf(zF));
            if (zE && zF) {
                r(bVar, 0, 0, "ok");
            } else {
                p(bVar);
            }
        }
    }

    public final void V() {
        if (this.T) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "uninitEngine called!", null);
            this.f140818d.b(this.f140834p);
            this.f140822f.e();
            this.f140824g.c();
            this.f140826h.a();
            this.f140843t = 0;
            f140812k2 = false;
            this.f140820e.a(true);
            this.U = false;
            this.V = d4.ILinkErrUnKnown;
            this.W = 0;
            l0 l0Var = l0.INSTANCE;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNetworkMgr", "hy: stop listen to network change", null);
            l0Var.a(1);
            this.f140842s1 = false;
            this.f140844t1 = false;
            this.S = false;
            LinkedList linkedList = this.I1;
            if (linkedList != null) {
                linkedList.clear();
                this.I1 = null;
            }
            h();
            this.N1 = null;
            this.O1 = null;
            this.P1.clear();
            this.M1 = true;
            u();
            this.T = false;
            for (int i16 = 0; i16 < 2; i16++) {
                StringBuilder sb6 = new StringBuilder("mScreenEncStatusList[");
                sb6.append(i16);
                sb6.append("] = ");
                int[] iArr = this.f140858z1;
                sb6.append(iArr[i16]);
                sb6.append(", mHWScreenEncoderList[");
                sb6.append(i16);
                sb6.append("] = ");
                u[] uVarArr = this.E1;
                sb6.append(uVarArr[i16]);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", sb6.toString(), null);
                iArr[i16] = 0;
                uVarArr[i16] = null;
            }
            for (int i17 = 0; i17 < 2; i17++) {
                StringBuilder sb7 = new StringBuilder("mVideoEncStatusList[");
                sb7.append(i17);
                sb7.append("] = ");
                int[] iArr2 = this.A1;
                sb7.append(iArr2[i17]);
                sb7.append(", mHWVideoEncoderList[");
                sb7.append(i17);
                sb7.append("] = ");
                u[] uVarArr2 = this.F1;
                sb7.append(uVarArr2[i17]);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", sb7.toString(), null);
                iArr2[i17] = 0;
                uVarArr2[i17] = null;
            }
            this.B1 = 0;
            this.C1 = false;
            this.D1 = true;
        }
    }

    public void W() {
        int i16 = w4.o(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 1 : w4.p(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 3 : w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 4 : (w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a) || w4.r(com.tencent.mm.sdk.platformtools.a3.f181960a)) ? 5 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNetworkMgr", "hy: current network type is: %d", Integer.valueOf(i16));
        this.f140840r1 = i16;
    }

    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "try to UnregisterCellularNetwork", null);
        if (eo.h.c(21)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            if (this.O1 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "unregister networkcallback hashCode: " + this.O1.hashCode(), null);
                try {
                    connectivityManager.unregisterNetworkCallback(this.O1);
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "unregisterNetworkCallback Error", null);
                }
                this.O1 = null;
                this.N1 = null;
            }
        }
    }

    public void i() {
        if (this.f140823f2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: already accept!!!", null);
            return;
        }
        this.f140850w1 = e4.ILinkMemberRoleAccept;
        this.f140835p0 = false;
        v2 v2Var = new v2(this);
        this.M = v2Var;
        this.N = new x2(this);
        this.C = new a3(this);
        this.D = new c3(this);
        f0 f0Var = this.f140820e;
        f0Var.b(14, v2Var);
        f0Var.b(15, this.N);
        f0Var.b(22, this.C);
        f0Var.b(23, this.D);
        u();
        if (yc4.v.ma()) {
            E();
        }
        int iAccept = g0.f140784c.Accept(1);
        if (iAccept == 0) {
            this.f140823f2 = true;
            S(new d3(this));
        } else {
            o(null, -10086, -4, "accept room sdk failed: " + iAccept);
        }
    }

    public void n(int i16, boolean z16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "start bindSocket " + i16 + " ToNetwork " + this.N1 + " rebind " + z16, null);
        if (i16 == -1) {
            h();
        }
        if (!z16) {
            this.P1.add(Integer.valueOf(i16));
        }
        if (this.N1 == null || !eo.h.c(23)) {
            return;
        }
        FileDescriptor fileDescriptor = new FileDescriptor();
        try {
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.setInt(fileDescriptor, i16);
            this.N1.bindSocket(fileDescriptor);
            Objects.toString(this.N1);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "bindSocketToNetwork Error", null);
        }
    }

    public final void o(b bVar, int i16, int i17, String str) {
        this.S = false;
        synchronized (this.f140820e) {
            this.f140820e.c(14, this.M);
            this.f140820e.c(15, this.N);
            this.f140820e.c(22, this.C);
            this.f140820e.c(23, this.D);
            this.M = null;
            this.N = null;
            this.C = null;
            this.D = null;
            t();
        }
        ArrayList arrayListA = this.f140822f.a();
        if (bVar != null) {
            bVar.a(i16, i17, str, arrayListA);
        }
        if (i16 == 0 && i17 == 0) {
            this.f140832n = 1;
        } else {
            this.V = d4.ILinkErrCallbackAcceptFail;
            this.Y.c(2, this.f140836p1, null);
        }
    }

    public final void p(b bVar) {
        this.Y.c(4, this.f140836p1, null);
        r(bVar, -10086, -7, "start audio device failed");
        this.V = d4.ILinkErrDeviceFailed;
        w(c4.ReasonDevice);
    }

    public final void q(b bVar, int i16, int i17, String str, byte[] bArr) {
        String str2;
        this.S = false;
        synchronized (this.f140820e) {
            this.f140820e.c(5, this.E);
            this.f140820e.c(6, this.F);
            this.f140820e.c(22, this.C);
            this.f140820e.c(23, this.D);
            this.f140820e.c(7, this.G);
            str2 = null;
            this.E = null;
            this.F = null;
            this.C = null;
            this.D = null;
            this.G = null;
        }
        ArrayList arrayListA = this.f140822f.a();
        if (bVar != null) {
            bVar.a(i16, i17, str, arrayListA);
        }
        if (i16 == 0 && i17 == 0) {
            this.f140832n = 1;
            return;
        }
        this.V = d4.ILinkErrCallbackInviteFail;
        if (i17 == 18 && bArr != null) {
            this.Y.c(11, this.f140836p1, bArr);
            return;
        }
        if (i17 == 7) {
            u4 u4Var = this.Z;
            if (u4Var != null) {
                u4Var.a(92003, null);
                return;
            }
            return;
        }
        if (i17 != 51) {
            this.Y.c(16, this.f140836p1, null);
            return;
        }
        if (this.Z != null) {
            q40 q40Var = new q40();
            try {
                q40Var.parseFrom(bArr);
                str2 = new String(Base64.decode(q40Var.f407993e, 0));
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkService", e16, "hy: unable to parse from data", new Object[0]);
            }
            this.Z.a(92006, str2);
        }
    }

    public final void r(b bVar, int i16, int i17, String str) {
        this.S = false;
        synchronized (this.f140820e) {
            this.f140820e.c(3, this.A);
            this.f140820e.c(4, this.B);
            this.f140820e.c(22, this.C);
            this.f140820e.c(23, this.D);
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = null;
        }
        ArrayList arrayListA = this.f140822f.a();
        if (bVar != null) {
            bVar.a(i16, i17, str, arrayListA);
        }
        if (i16 == 0 && i17 == 0) {
            this.f140832n = 1;
            return;
        }
        this.V = d4.ILinkErrCallbackJoinFail;
        if (i17 == 15) {
            c cVar = this.Y;
            cVar.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new o(cVar));
        } else {
            if (i17 != 7) {
                this.Y.c(2, this.f140836p1, null);
                return;
            }
            u4 u4Var = this.Z;
            if (u4Var != null) {
                u4Var.a(92003, null);
            }
        }
    }

    public boolean s() {
        int iG = v55.c1.f378898a.g(new RepairConfigVoIPMPMultiPathUsingCellularTipTime());
        if (iG == 0) {
            iG = 3600;
        }
        if (this.f140843t < iG || f140812k2) {
            return false;
        }
        f140812k2 = true;
        return true;
    }

    public final void t() {
        synchronized (this.f140820e) {
            this.f140820e.c(8, this.H);
            this.f140820e.c(9, this.I);
            this.f140820e.c(11, this.f140814J);
            this.f140820e.c(16, this.P);
            this.H = null;
            this.I = null;
            this.f140814J = null;
            this.P = null;
        }
    }

    public final void u() {
        this.f140823f2 = false;
        this.f140825g2 = false;
        this.f140827h2 = false;
    }

    public final int w(c4 c4Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: trigger exit with reason: %s", c4Var);
        this.f140833o = c4Var;
        if (this.S) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: current joining room. waiting for exiting after joining", null);
            this.X = true;
            return -9999;
        }
        if (this.f140832n == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: not in room! maybe is joining room", null);
            return 0;
        }
        int iOrdinal = c4Var.ordinal();
        int iHangup = g0.f140784c.Hangup(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 5 ? 0 : 7 : 6 : 8 : 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "Hangup ret:" + iHangup, null);
        this.f140831m.postDelayed(new h4(this.f140829i2), 180000L);
        return iHangup;
    }

    public int x(int i16) {
        c0 c0Var = this.f140822f;
        if (c0Var.f140716a.size() == 0) {
            return -1;
        }
        Iterator it = c0Var.f140716a.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (wVar.f141039a == i16) {
                return wVar.f141044f;
            }
        }
        return -1;
    }

    public List y() {
        int iB;
        ArrayList arrayListA = this.f140822f.a();
        ArrayList arrayList = new ArrayList();
        if (arrayListA != null && arrayListA.size() > 0 && this.f140832n == 1) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                byte[] bArr = new byte[4];
                if (Objects.equals(wVar.f141041c, this.f140855y0)) {
                    byte[] bArr2 = new byte[4];
                    boolean z16 = false;
                    if (g0.f140784c.SetAppCmd(v2helper.EMethodGetNetworkQuality, bArr2, wVar.f141039a) >= 0 && bArr2[0] == 1) {
                        z16 = true;
                    }
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "current in weak net", null);
                        return Collections.singletonList(wVar.f141041c);
                    }
                } else if (g0.f140784c.SetAppCmd(10, bArr, wVar.f141039a) >= 0 && (iB = x8.b(bArr)) != -1 && iB <= 3) {
                    arrayList.add(wVar.f141041c);
                }
            }
        }
        return arrayList;
    }

    public void z(int i16) throws NoSuchMethodException, SecurityException {
        this.f140840r1 = i16;
        g0.f140784c.OnNetworkChange(i16, g0.a().getBytes());
    }
}
