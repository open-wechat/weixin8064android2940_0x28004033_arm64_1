package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.net.ConnectivityManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2conference;
import java.io.IOException;
import java.lang.reflect.Method;
import tq4.lf;
import wq4.p40;
import wq4.u46;

/* loaded from: classes13.dex */
public abstract class g0 {

    /* renamed from: a */
    public static final String[] f140782a = {"ilink2", "voipComm", "voipChannel", "voipCodec", "confService"};

    /* renamed from: b */
    public static boolean f140783b = false;

    /* renamed from: c */
    public static final v2conference f140784c = new v2conference();

    public static String a() throws NoSuchMethodException, SecurityException {
        boolean zBooleanValue;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            zBooleanValue = ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "mobile network not connectedorconnecting", null);
            return "";
        }
        String simOperator = ((TelephonyManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("phone")).getSimOperator();
        if (simOperator == null || simOperator.length() < 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "nic_op NULL", null);
            return "";
        }
        return simOperator.substring(0, 3) + ":" + simOperator.substring(3, simOperator.length());
    }

    public static p40 b(String str, String str2, int i16, int i17, int i18) {
        p40 p40Var = new p40();
        p40Var.f407040d = "wechat";
        p40Var.f407041e = "voip-mt";
        p40Var.f407045i = vj0.b.Y() + "/ilink";
        p40Var.f407057w = 1;
        p40Var.f407046m = 0;
        p40Var.f407049p = 1;
        com.tencent.mm.sdk.platformtools.o2 o2Var = com.tencent.mm.sdk.platformtools.m2.f182329b;
        p40Var.f407051q = o2Var != null ? o2Var.getLogLevel(0L) : 0;
        p40Var.f407053s = i16;
        p40Var.f407054t = i17;
        p40Var.f407055u = i18;
        p40Var.H = vn.t.d();
        p40Var.I = x8.O(vn.r.d(), 0);
        p40Var.f407039J = vn.r.a();
        p40Var.L = Build.MANUFACTURER;
        p40Var.M = vn.w0.m();
        String str3 = Build.VERSION.RELEASE;
        p40Var.N = str3;
        p40Var.P = Build.VERSION.INCREMENTAL;
        p40Var.Q = Build.DISPLAY;
        p40Var.T = a();
        p40Var.f407050p0 = true;
        p40Var.f407060z = 1;
        p40Var.C = x8.q1((Integer) rg0.j1.u().f345454a.a(1));
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ilink_codeclist_param, 2);
        p40Var.D = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "iCodecListParam: " + iSa, null);
        p40Var.f407056v = 1;
        if (iSa == 1) {
            p40Var.f407056v = 5;
        } else if (iSa == 0) {
            p40Var.f407056v = 21;
        }
        if (r83.j.g()) {
            p40Var.f407056v = p40Var.f407056v | 65536 | 4194304;
        }
        int iDa = ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).da(2);
        int i19 = iDa != 3 ? iDa : 1;
        if (yc4.v.ma()) {
            p40Var.U = i19;
        } else {
            p40Var.U = i19 + 65536;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "isVoipDoubleLinkSettingOpen false, setsimtype " + p40Var.U, null);
        }
        String strG = vn.w0.g(false);
        if (strG == null || strG.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkNativeEngine", "getDeviceId failed", null);
        } else {
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            p40Var.R = com.tencent.mm.protobuf.g.b(com.tencent.mm.sdk.platformtools.z2.b(strG.getBytes()).getBytes());
        }
        p40Var.S = str3;
        p40Var.V = String.format("0x%x", Integer.valueOf(lf.f366626g));
        return p40Var;
    }

    public static int c(int i16, byte[] bArr, int i17) {
        return f140784c.SetAppCmd(i16, bArr, i17);
    }

    public static int d(u46 u46Var) {
        int iSubscribeVideo = -1;
        if (u46Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkNativeEngine", "steve: videoResParam is null", null);
            return -1;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "videoResParam:" + u46Var + ",length:" + u46Var.toByteArray().length, null);
            iSubscribeVideo = f140784c.SubscribeVideo(u46Var.toByteArray(), u46Var.toByteArray().length);
            StringBuilder sb6 = new StringBuilder("steve: subScribeVideoAndResList ret:");
            sb6.append(iSubscribeVideo);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", sb6.toString(), null);
            return iSubscribeVideo;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkNativeEngine", e16, "SetVideoResolution exception", new Object[0]);
            return iSubscribeVideo;
        }
    }
}
