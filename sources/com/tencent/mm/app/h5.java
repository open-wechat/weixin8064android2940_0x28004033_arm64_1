package com.tencent.mm.app;

import android.content.Context;
import com.tencent.stubs.logger.Log;

/* loaded from: classes11.dex */
public final class h5 extends Enum {
    public static final h5 A;
    public static final h5 B;
    public static final h5 C;
    public static final h5 D;
    public static final h5 E;
    public static final h5 F;
    public static final h5 G;
    public static final h5 H;
    public static final h5 I;

    /* renamed from: J */
    public static final h5 f50835J;
    public static final h5 K;
    public static final h5[] L;
    public static final /* synthetic */ h5[] M;

    /* renamed from: h */
    public static final h5 f50836h;

    /* renamed from: i */
    public static final h5 f50837i;

    /* renamed from: m */
    public static final h5 f50838m;

    /* renamed from: n */
    public static final h5 f50839n;

    /* renamed from: o */
    public static final h5 f50840o;

    /* renamed from: p */
    public static final h5 f50841p;

    /* renamed from: q */
    public static final h5 f50842q;

    /* renamed from: r */
    public static final h5 f50843r;

    /* renamed from: s */
    public static final h5 f50844s;

    /* renamed from: t */
    public static final h5 f50845t;

    /* renamed from: u */
    public static final h5 f50846u;

    /* renamed from: v */
    public static final h5 f50847v;

    /* renamed from: w */
    public static final h5 f50848w;

    /* renamed from: x */
    public static final h5 f50849x;

    /* renamed from: y */
    public static final h5 f50850y;

    /* renamed from: z */
    public static final h5 f50851z;

    /* renamed from: d */
    public final String f50852d;

    /* renamed from: e */
    public final String f50853e;

    /* renamed from: f */
    public final boolean f50854f;

    /* renamed from: g */
    public final g5 f50855g;

    static {
        g5 g5Var = g5.DEFAULT;
        h5 h5Var = new h5("MM", 0, "", "MM", true, g5Var);
        f50836h = h5Var;
        h5 h5Var2 = new h5("PUSH", 1, ":push", "PUSH", false, g5Var);
        f50837i = h5Var2;
        h5 h5Var3 = new h5("TOOLS", 2, ":tools", "TOOL", true, g5Var);
        f50838m = h5Var3;
        h5 h5Var4 = new h5("APPBRAND0", 3, ":appbrand0", "APPBRAND0", true, g5Var);
        h5 h5Var5 = new h5("APPBRAND1", 4, ":appbrand1", "APPBRAND1", true, g5Var);
        f50839n = h5Var5;
        h5 h5Var6 = new h5("APPBRAND2", 5, ":appbrand2", "APPBRAND2", true, g5Var);
        h5 h5Var7 = new h5("APPBRAND3", 6, ":appbrand3", "APPBRAND3", true, g5Var);
        h5 h5Var8 = new h5("APPBRAND4", 7, ":appbrand4", "APPBRAND4", true, g5Var);
        h5 h5Var9 = new h5("SANDBOX", 8, ":sandbox", "SANDBOX", true, g5Var);
        f50840o = h5Var9;
        h5 h5Var10 = new h5("EXDEVICE", 9, ":exdevice", "EXDEVICE", false, g5Var);
        f50841p = h5Var10;
        h5 h5Var11 = new h5("SUPPORT", 10, ":support", "SUPPORT", true, g5Var);
        f50842q = h5Var11;
        g5 g5Var2 = g5.CLEAN;
        h5 h5Var12 = new h5("CUPLOADER", 11, ":cuploader", null, false, g5Var2);
        f50843r = h5Var12;
        h5 h5Var13 = new h5("PATCH", 12, ":patch", "PATCH", false, g5Var);
        f50844s = h5Var13;
        h5 h5Var14 = new h5("HOTPOT_DOTDOT", 13, ":hotpot..", "HOTPOT..", false, g5Var2);
        f50845t = h5Var14;
        h5 h5Var15 = new h5("FALLBACK", 14, ":fallback", null, false, g5Var2);
        f50846u = h5Var15;
        h5 h5Var16 = new h5("DEXOPT", 15, ":dexopt", null, false, g5Var2);
        f50847v = h5Var16;
        h5 h5Var17 = new h5("RECOVERY", 16, ":recovery", "RECOVERY", true, g5Var2);
        f50848w = h5Var17;
        h5 h5Var18 = new h5("NOSPACE", 17, ":nospace", null, true, g5Var);
        f50849x = h5Var18;
        h5 h5Var19 = new h5("JECTL", 18, ":jectl", "JECTL", false, g5Var2);
        f50850y = h5Var19;
        h5 h5Var20 = new h5("OPENGL_DETECTOR", 19, ":opengl_detector", "OPENGL_DETECTOR", false, g5Var2);
        f50851z = h5Var20;
        h5 h5Var21 = new h5("RUBBISHBIN", 20, ":rubbishbin", "RUBBISHBIN", false, g5Var2);
        A = h5Var21;
        g5 g5Var3 = g5.ISOLATED;
        h5 h5Var22 = new h5("ISOLATED_PROCESS0", 21, ":isolated_process0", null, true, g5Var3);
        h5 h5Var23 = new h5("ISOLATED_PROCESS1", 22, ":isolated_process1", null, true, g5Var3);
        h5 h5Var24 = new h5("ISOLATED_PROCESS2", 23, ":isolated_process2", null, true, g5Var3);
        h5 h5Var25 = new h5("XWEB_SANDBOXED_PROCESS_0", 24, ":xweb_sandboxed_process_0", null, true, g5Var3);
        h5 h5Var26 = new h5("XWEB_SANDBOXED_PROCESS_1", 25, ":xweb_sandboxed_process_1", null, true, g5Var3);
        h5 h5Var27 = new h5("XWEB_SANDBOXED_PROCESS_EX_0", 26, ":xweb_sandboxed_process_ex_0", null, true, g5Var3);
        h5 h5Var28 = new h5("XWEB_SANDBOXED_PROCESS_EX_1", 27, ":xweb_sandboxed_process_ex_1", null, true, g5Var3);
        h5 h5Var29 = new h5("XWEB_SANDBOXED_PROCESS_EX_APPBRAND_0", 28, ":xweb_sandboxed_process_ex_appbrand_0", null, true, g5Var3);
        h5 h5Var30 = new h5("XWEB_PRIVILEGED_PROCESS_0", 29, ":xweb_privileged_process_0", null, true, g5Var3);
        h5 h5Var31 = new h5("XWEB_PRIVILEGED_PROCESS_APPBRAND_0", 30, ":xweb_privileged_process_appbrand_0", null, true, g5Var3);
        h5 h5Var32 = new h5("RES_CAN_WORKER", 31, ":res_can_worker", null, false, g5Var2);
        B = h5Var32;
        h5 h5Var33 = new h5("EXTMIG", 32, ":extmig", "EXTMIG", true, g5Var2);
        C = h5Var33;
        h5 h5Var34 = new h5("BACKTRACE__", 33, ":backtrace__", "BACKTRACE__", false, g5Var2);
        D = h5Var34;
        h5 h5Var35 = new h5("TM_ASSISTANT_DOWNLOAD_SDK_SERVICE", 34, ":TMAssistantDownloadSDKService", null, false, g5Var);
        E = h5Var35;
        h5 h5Var36 = new h5("SWITCH", 35, ":switch", "SWITCH", true, g5Var);
        F = h5Var36;
        h5 h5Var37 = new h5("HLD", 36, ":hld", "HLD", true, g5Var);
        G = h5Var37;
        h5 h5Var38 = new h5("LITE", 37, ":lite", "LITE", true, g5Var);
        H = h5Var38;
        h5 h5Var39 = new h5("PLAYCORE_MISSING_SPLITS_ACTIVITY", 38, ":playcore_missing_splits_activity", null, true, g5Var);
        I = h5Var39;
        h5 h5Var40 = new h5("HLDFL", 39, ":hldfl", "HLDFL", true, g5Var);
        f50835J = h5Var40;
        h5 h5Var41 = new h5("MAGIC_EMOJI", 40, ":magic_emoji", "ME", false, g5Var2);
        K = h5Var41;
        M = new h5[]{h5Var, h5Var2, h5Var3, h5Var4, h5Var5, h5Var6, h5Var7, h5Var8, h5Var9, h5Var10, h5Var11, h5Var12, h5Var13, h5Var14, h5Var15, h5Var16, h5Var17, h5Var18, h5Var19, h5Var20, h5Var21, h5Var22, h5Var23, h5Var24, h5Var25, h5Var26, h5Var27, h5Var28, h5Var29, h5Var30, h5Var31, h5Var32, h5Var33, h5Var34, h5Var35, h5Var36, h5Var37, h5Var38, h5Var39, h5Var40, h5Var41, new h5("KILL_PROCESSS_HELPER", 41, ":killprocesshelper", null, true, g5Var2)};
        L = new h5[]{null};
    }

    public h5(String str, int i16, String str2, String str3, boolean z16, g5 g5Var) {
        super(str, i16);
        this.f50852d = str2;
        this.f50853e = str3;
        this.f50854f = z16;
        this.f50855g = g5Var;
    }

    public static h5 a(Context context) {
        h5[] h5VarArr = L;
        if (h5VarArr[0] == null) {
            synchronized (h5VarArr) {
                if (h5VarArr[0] == null) {
                    String strB = v55.u0.b(context);
                    for (h5 h5Var : values()) {
                        String str = h5Var.f50852d;
                        if (!str.equals(strB)) {
                            if (h5Var != f50836h) {
                                if (strB.startsWith(str + ":")) {
                                }
                            }
                        }
                        L[0] = h5Var;
                        break;
                    }
                    if (L[0] == null) {
                        Log.e("MicroMsg.ProcessDescriptor", "Fail to get current process descriptor, curr_process_suffix: %s", strB);
                    }
                }
            }
        }
        return L[0];
    }

    public static h5 valueOf(String str) {
        return (h5) Enum.valueOf(h5.class, str);
    }

    public static h5[] values() {
        return (h5[]) M.clone();
    }
}
