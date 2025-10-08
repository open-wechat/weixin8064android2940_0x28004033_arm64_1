package com.tencent.mm.app;

import android.content.Context;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MATCH_MM' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes11.dex */
public final class o5 {
    private static final /* synthetic */ o5[] $VALUES;
    public static final o5 MATCH_APPBRAND;
    public static final o5 MATCH_APPBRAND1;
    public static final o5 MATCH_BACKTRACE__;
    public static final o5 MATCH_CUPLOADER;
    public static final o5 MATCH_DEXOPT;
    public static final o5 MATCH_EXDEVICE;
    public static final o5 MATCH_EXTMIG;
    public static final o5 MATCH_FALLBACK;
    public static final o5 MATCH_HLD;
    public static final o5 MATCH_HLDFL;
    public static final o5 MATCH_HOTPOT_DOTDOT;
    public static final o5 MATCH_ISOLATED_PROCESS;
    public static final o5 MATCH_JECTL;
    public static final o5 MATCH_LITE;
    public static final o5 MATCH_MAGIC_EMOJI;
    public static final o5 MATCH_MM;
    public static final o5 MATCH_NOSPACE;
    public static final o5 MATCH_NOT_PLAIN_NOT_ISOLATED_PROCESSES;
    public static final o5 MATCH_NOT_PLAIN_PROCESSES;
    public static final o5 MATCH_OPENGL_DETECTOR;
    public static final o5 MATCH_PATCH;
    public static final o5 MATCH_PLAYCORE_MISSING_SPLITS_ACTIVITY;
    public static final o5 MATCH_PUSH;
    public static final o5 MATCH_RECOVERY;
    public static final o5 MATCH_RES_CAN_WORKER;
    public static final o5 MATCH_RUBBISHBIN;
    public static final o5 MATCH_SANDBOX;
    public static final o5 MATCH_SUPPORT;
    public static final o5 MATCH_SWITCH;
    public static final o5 MATCH_TM_ASSISTANT_DOWNLOAD_SDK_SERVICE;
    public static final o5 MATCH_TOOLS;
    public static final o5 MATCH_XWEB_PRIVILEGED_PROCESS;
    public static final o5 MATCH_XWEB_PRIVILEGED_PROCESS_APPBRAND;
    public static final o5 MATCH_XWEB_SANDBOXED_PROCESS;
    public static final o5 MATCH_XWEB_SANDBOXED_PROCESS_EX;
    public static final o5 MATCH_XWEB_SANDBOXED_PROCESS_EX_APPBRAND;
    private final int[] mCachedResult = {-1};
    private final Object mExpected;
    private final n5 mMatchAction;

    private static /* synthetic */ o5[] $values() {
        return new o5[]{MATCH_MM, MATCH_PUSH, MATCH_TOOLS, MATCH_APPBRAND, MATCH_APPBRAND1, MATCH_SANDBOX, MATCH_EXDEVICE, MATCH_SUPPORT, MATCH_CUPLOADER, MATCH_PATCH, MATCH_HOTPOT_DOTDOT, MATCH_FALLBACK, MATCH_DEXOPT, MATCH_RECOVERY, MATCH_NOSPACE, MATCH_JECTL, MATCH_OPENGL_DETECTOR, MATCH_RUBBISHBIN, MATCH_ISOLATED_PROCESS, MATCH_XWEB_SANDBOXED_PROCESS, MATCH_XWEB_SANDBOXED_PROCESS_EX, MATCH_XWEB_SANDBOXED_PROCESS_EX_APPBRAND, MATCH_XWEB_PRIVILEGED_PROCESS, MATCH_XWEB_PRIVILEGED_PROCESS_APPBRAND, MATCH_RES_CAN_WORKER, MATCH_EXTMIG, MATCH_BACKTRACE__, MATCH_TM_ASSISTANT_DOWNLOAD_SDK_SERVICE, MATCH_SWITCH, MATCH_LITE, MATCH_HLD, MATCH_PLAYCORE_MISSING_SPLITS_ACTIVITY, MATCH_HLDFL, MATCH_MAGIC_EMOJI, MATCH_NOT_PLAIN_PROCESSES, MATCH_NOT_PLAIN_NOT_ISOLATED_PROCESSES};
    }

    static {
        n5 n5Var = n5.f50958d;
        MATCH_MM = new o5("MATCH_MM", 0, n5Var, h5.f50836h);
        MATCH_PUSH = new o5("MATCH_PUSH", 1, n5Var, h5.f50837i);
        MATCH_TOOLS = new o5("MATCH_TOOLS", 2, n5Var, h5.f50838m);
        n5 n5Var2 = n5.f50959e;
        MATCH_APPBRAND = new o5("MATCH_APPBRAND", 3, n5Var2, ":appbrand");
        MATCH_APPBRAND1 = new o5("MATCH_APPBRAND1", 4, n5Var, h5.f50839n);
        MATCH_SANDBOX = new o5("MATCH_SANDBOX", 5, n5Var, h5.f50840o);
        MATCH_EXDEVICE = new o5("MATCH_EXDEVICE", 6, n5Var, h5.f50841p);
        MATCH_SUPPORT = new o5("MATCH_SUPPORT", 7, n5Var, h5.f50842q);
        MATCH_CUPLOADER = new o5("MATCH_CUPLOADER", 8, n5Var, h5.f50843r);
        MATCH_PATCH = new o5("MATCH_PATCH", 9, n5Var, h5.f50844s);
        MATCH_HOTPOT_DOTDOT = new o5("MATCH_HOTPOT_DOTDOT", 10, n5Var, h5.f50845t);
        MATCH_FALLBACK = new o5("MATCH_FALLBACK", 11, n5Var, h5.f50846u);
        MATCH_DEXOPT = new o5("MATCH_DEXOPT", 12, n5Var, h5.f50847v);
        MATCH_RECOVERY = new o5("MATCH_RECOVERY", 13, n5Var, h5.f50848w);
        MATCH_NOSPACE = new o5("MATCH_NOSPACE", 14, n5Var, h5.f50849x);
        MATCH_JECTL = new o5("MATCH_JECTL", 15, n5Var, h5.f50850y);
        MATCH_OPENGL_DETECTOR = new o5("MATCH_OPENGL_DETECTOR", 16, n5Var, h5.f50851z);
        MATCH_RUBBISHBIN = new o5("MATCH_RUBBISHBIN", 17, n5Var, h5.A);
        MATCH_ISOLATED_PROCESS = new o5("MATCH_ISOLATED_PROCESS", 18, n5Var2, ":isolated_process");
        MATCH_XWEB_SANDBOXED_PROCESS = new o5("MATCH_XWEB_SANDBOXED_PROCESS", 19, n5Var2, ":xweb_sandboxed_process_");
        MATCH_XWEB_SANDBOXED_PROCESS_EX = new o5("MATCH_XWEB_SANDBOXED_PROCESS_EX", 20, n5Var2, ":xweb_sandboxed_process_ex_");
        MATCH_XWEB_SANDBOXED_PROCESS_EX_APPBRAND = new o5("MATCH_XWEB_SANDBOXED_PROCESS_EX_APPBRAND", 21, n5Var2, ":xweb_sandboxed_process_ex_appbrand_");
        MATCH_XWEB_PRIVILEGED_PROCESS = new o5("MATCH_XWEB_PRIVILEGED_PROCESS", 22, n5Var2, ":xweb_privileged_process_");
        MATCH_XWEB_PRIVILEGED_PROCESS_APPBRAND = new o5("MATCH_XWEB_PRIVILEGED_PROCESS_APPBRAND", 23, n5Var2, ":xweb_privileged_process_appbrand_");
        MATCH_RES_CAN_WORKER = new o5("MATCH_RES_CAN_WORKER", 24, n5Var, h5.B);
        MATCH_EXTMIG = new o5("MATCH_EXTMIG", 25, n5Var, h5.C);
        MATCH_BACKTRACE__ = new o5("MATCH_BACKTRACE__", 26, n5Var, h5.D);
        MATCH_TM_ASSISTANT_DOWNLOAD_SDK_SERVICE = new o5("MATCH_TM_ASSISTANT_DOWNLOAD_SDK_SERVICE", 27, n5Var, h5.E);
        MATCH_SWITCH = new o5("MATCH_SWITCH", 28, n5Var, h5.F);
        MATCH_LITE = new o5("MATCH_LITE", 29, n5Var, h5.H);
        MATCH_HLD = new o5("MATCH_HLD", 30, n5Var, h5.G);
        MATCH_PLAYCORE_MISSING_SPLITS_ACTIVITY = new o5("MATCH_PLAYCORE_MISSING_SPLITS_ACTIVITY", 31, n5Var, h5.I);
        MATCH_HLDFL = new o5("MATCH_HLDFL", 32, n5Var, h5.f50835J);
        MATCH_MAGIC_EMOJI = new o5("MATCH_MAGIC_EMOJI", 33, n5Var, h5.K);
        MATCH_NOT_PLAIN_PROCESSES = new o5("MATCH_NOT_PLAIN_PROCESSES", 34, n5.f50960f, null);
        MATCH_NOT_PLAIN_NOT_ISOLATED_PROCESSES = new o5("MATCH_NOT_PLAIN_NOT_ISOLATED_PROCESSES", 35, n5.f50961g, null);
        $VALUES = $values();
    }

    private o5(String str, int i16, n5 n5Var, Object obj) {
        this.mMatchAction = n5Var;
        this.mExpected = obj;
    }

    public static o5 valueOf(String str) {
        return (o5) Enum.valueOf(o5.class, str);
    }

    public static o5[] values() {
        return (o5[]) $VALUES.clone();
    }

    public final boolean matches(Context context) {
        int[] iArr = this.mCachedResult;
        if (iArr[0] == -1) {
            synchronized (iArr) {
                if (this.mCachedResult[0] == -1) {
                    h5 h5VarA = h5.a(context);
                    if (h5VarA == null) {
                        return false;
                    }
                    this.mCachedResult[0] = this.mMatchAction.a(h5VarA, this.mExpected) ? 1 : 0;
                }
            }
        }
        return this.mCachedResult[0] == 1;
    }
}
