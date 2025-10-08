package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2conference;
import tq4.lf;
import wq4.p40;

/* loaded from: classes13.dex */
public abstract class g0 {

    /* renamed from: a */
    public static final String[] f90468a = {"ilink2", "voipComm", "voipChannel", "voipCodec", "confService"};

    /* renamed from: b */
    public static boolean f90469b = false;

    /* renamed from: c */
    public static final v2conference f90470c = new v2conference();

    public static p40 a(String str, String str2, String str3, int i16, int i17, int i18, int i19, int i26, boolean z16) {
        p40 p40Var = new p40();
        p40Var.f407040d = str;
        p40Var.f407041e = str2;
        p40Var.f407043g = str3;
        p40Var.f407045i = vj0.b.Y() + "/openvoice";
        p40Var.f407046m = 0;
        p40Var.f407049p = 1;
        com.tencent.mm.sdk.platformtools.o2 o2Var = com.tencent.mm.sdk.platformtools.m2.f182329b;
        p40Var.f407051q = o2Var != null ? o2Var.getLogLevel(0L) : 0;
        p40Var.f407053s = i16;
        p40Var.Y = i17;
        p40Var.Z = i18;
        p40Var.f407056v = i26;
        p40Var.f407054t = i19;
        p40Var.H = vn.t.d();
        p40Var.I = x8.O(vn.r.d(), 0);
        p40Var.f407039J = vn.r.a();
        p40Var.L = Build.MANUFACTURER;
        p40Var.M = vn.w0.m();
        String str4 = Build.VERSION.RELEASE;
        p40Var.N = str4;
        p40Var.P = Build.VERSION.INCREMENTAL;
        p40Var.Q = Build.DISPLAY;
        String strG = vn.w0.g(false);
        if (strG == null || strG.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "getDeviceId failed", null);
        } else {
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            p40Var.R = com.tencent.mm.protobuf.g.b(com.tencent.mm.sdk.platformtools.z2.b(strG.getBytes()).getBytes());
        }
        p40Var.D = true;
        p40Var.S = str4;
        p40Var.V = String.format("0x%x", Integer.valueOf(lf.f366626g));
        if (z16) {
            p40Var.U = 0;
        } else {
            p40Var.U = 65536;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "isVoipDoubleLinkSettingOpen false, setsimtype " + p40Var.U, null);
        }
        return p40Var;
    }

    public static int b(int i16, byte[] bArr, int i17) {
        return f90470c.SetAppCmd(i16, bArr, i17);
    }
}
