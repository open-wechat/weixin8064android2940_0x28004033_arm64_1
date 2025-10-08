package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class MMCrashReportContents {
    public static final e4 A;
    public static final e4 B;
    public static final e4 C;
    public static final c4 D;
    public static final c4 E;
    public static final c4 F;
    public static final c4 G;
    public static final c4 H;
    private static final e4 I;

    /* renamed from: J, reason: collision with root package name */
    public static final e4 f50585J;
    public static final e4 K;
    public static final e4 L;
    public static final e4 M;
    public static final e4 N;
    public static final e4 O;
    public static final e4 P;
    public static final e4 Q;
    public static final e4 R;
    public static final e4 S;
    public static final e4 T;
    public static final e4 U;
    public static final e4 V;
    public static final e4 W;
    public static final e4 X;
    public static final e4 Y;
    public static final e4 Z;

    /* renamed from: a, reason: collision with root package name */
    public static final String f50586a = "#crashContent=";

    /* renamed from: a0, reason: collision with root package name */
    public static final e4 f50587a0;

    /* renamed from: b, reason: collision with root package name */
    public static final String f50588b = "@@crash-patch-id@@";

    /* renamed from: b0, reason: collision with root package name */
    public static final e4 f50589b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final e4 f50591c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final e4 f50593d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final e4 f50595e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final e4 f50597f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final e4 f50599g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final e4 f50601h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final e4 f50603i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final e4 f50605j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final d4 f50607k0;

    /* renamed from: v, reason: collision with root package name */
    private static final e4 f50618v;

    /* renamed from: w, reason: collision with root package name */
    private static final e4 f50619w;

    /* renamed from: x, reason: collision with root package name */
    private static final e4 f50620x;

    /* renamed from: y, reason: collision with root package name */
    public static final e4 f50621y;

    /* renamed from: z, reason: collision with root package name */
    public static final e4 f50622z;

    /* renamed from: c, reason: collision with root package name */
    private static final StringBuilder f50590c = new StringBuilder(1024);

    /* renamed from: d, reason: collision with root package name */
    private static final List<d> f50592d = Collections.synchronizedList(new ArrayList(64));

    /* renamed from: e, reason: collision with root package name */
    public static final e4 f50594e = new e4("#build.info=", false, false, null, null);

    /* renamed from: f, reason: collision with root package name */
    public static final e4 f50596f = new e4("#client.version=", false, false, null, null);

    /* renamed from: g, reason: collision with root package name */
    public static final e4 f50598g = new e4("#client.verHistory=", false, false, null, null);

    /* renamed from: h, reason: collision with root package name */
    public static final e4 f50600h = new e4("#client.revision=", false, false, null, null);

    /* renamed from: i, reason: collision with root package name */
    public static final e4 f50602i = new e4("#client.uin=", false, false, null, null);

    /* renamed from: j, reason: collision with root package name */
    public static final e4 f50604j = new e4("#client.dev=", false, false, null, null);

    /* renamed from: k, reason: collision with root package name */
    public static final c4 f50606k = new c4(null);

    /* renamed from: l, reason: collision with root package name */
    public static final c4 f50608l = new c4(null);

    /* renamed from: m, reason: collision with root package name */
    public static final c4 f50609m = new c4(null);

    /* renamed from: n, reason: collision with root package name */
    private static final e4 f50610n = new e4("#client.build=", false, false, new MMCrashReportContents$$a(), null);

    /* renamed from: o, reason: collision with root package name */
    public static final c4 f50611o = new c4(null);

    /* renamed from: p, reason: collision with root package name */
    public static final c4 f50612p = new c4(null);

    /* renamed from: q, reason: collision with root package name */
    public static final c4 f50613q = new c4(null);

    /* renamed from: r, reason: collision with root package name */
    private static final e4 f50614r = new e4("#client.runtime=", false, false, new MMCrashReportContents$$l(), null);

    /* renamed from: s, reason: collision with root package name */
    public static final e4 f50615s = new e4("#client.IMEI=", false, false, null, null);

    /* renamed from: t, reason: collision with root package name */
    public static final e4 f50616t = new e4("#client.abi=", false, false, null, null);

    /* renamed from: u, reason: collision with root package name */
    public static final e4 f50617u = new e4("#flutter_revision=", false, false, null, null);

    static {
        e4 e4Var = new e4("#crash.patchid=", false, false, null, null);
        e4Var.e(f50588b);
        f50618v = e4Var;
        e4 e4Var2 = new e4("#qbrwoser.coreVersion=", false, false, null, null);
        e4Var2.e("0");
        f50619w = e4Var2;
        e4 e4Var3 = new e4("#qbrwoser.ver=", false, false, null, null);
        e4Var3.e("0");
        f50620x = e4Var3;
        f50621y = new e4("#xsdkver=", false, false, null, null);
        f50622z = new e4("#accinfo.foreground=", false, true, null, null);
        A = new e4("#accinfo.currentThread=", false, true, null, null);
        B = new e4("#accinfo.currentActivity=", false, true, null, null);
        e4 e4Var4 = new e4("#accinfo.crashTime=", false, false, new MMCrashReportContents$$m(), null);
        e4Var4.f(new MMCrashReportContents$$n());
        C = e4Var4;
        D = new c4(null);
        E = new c4(null);
        F = new c4(null);
        G = new c4(null);
        H = new c4(null);
        I = new e4("#isFinderLiving=", false, false, new MMCrashReportContents$$o(), null);
        f50585J = new e4("#accinfo.data=", false, false, new MMCrashReportContents$$b(), null);
        K = new e4("#xwalk.coreVersion=", false, false, null, null);
        L = new e4("#xwalk.sysWebCore=", false, false, null, null);
        M = new e4("#xwalk.multiProcessType=", false, false, null, null);
        N = new e4("#xwalk.enableSandbox=", false, false, null, null);
        O = new e4("#xwalk.pluginInit=", false, false, null, null);
        P = new e4(null, false, true, new MMCrashReportContents$$c(), null);
        Q = new e4("#qbrowser.url=", false, true, null, null);
        e4 e4Var5 = new e4(null, true, false, new MMCrashReportContents$$d(), null);
        e4Var5.e(new ArrayList(8));
        R = e4Var5;
        S = new e4("#qbrowser.crashmsg=", true, false, new MMCrashReportContents$$e(), null);
        T = new e4(null, true, false, new MMCrashReportContents$$f(), null);
        U = new e4(null, true, false, new MMCrashReportContents$$g(), null);
        V = new e4(null, true, false, new MMCrashReportContents$$h(), null);
        W = new e4("#mb.mbpkg=", false, true, null, null);
        X = new e4("#mb.rt=", false, true, null, null);
        Y = new e4("#finder=", false, false, null, null);
        Z = new e4("#appUserId=", false, false, null, null);
        f50587a0 = new e4("#appUserInfo=", false, false, null, null);
        f50589b0 = new e4("#appUserProfile=", false, false, null, null);
        f50591c0 = new e4("#appSourceInfo=", false, false, null, null);
        f50593d0 = new e4("#runtime.highVmSize=", false, false, null, null);
        f50595e0 = new e4("#runtime.memory=", false, true, null, null);
        f50597f0 = new e4("#expansions=", false, true, null, null);
        f50599g0 = new e4("#junwind=", false, true, null, null);
        f50601h0 = new e4("#classloader=", false, true, null, null);
        f50603i0 = new e4("#runtime.Activity dump ", false, true, new MMCrashReportContents$$i(), null);
        f50605j0 = new e4(null, false, true, new MMCrashReportContents$$j(), null);
        f50607k0 = new d4(null, false, true, new MMCrashReportContents$$k(), null);
    }

    private static native void A_PSEUDO_NATIVE_METHOD_THAT_MAKES_JAVAC_KEEP_ALL_UNUSED_PRIVATE_FIELDS();

    public static String b(String str, String str2, boolean z16, boolean z17) {
        String string;
        StringBuilder sb6 = f50590c;
        synchronized (sb6) {
            sb6.setLength(0);
            sb6.append(" \n");
            d(e4.class, z16, z17);
            if (!x8.K0(str)) {
                sb6.append("#subHeader=");
                sb6.append(str);
                sb6.append('\n');
            }
            sb6.append("#crashContent=");
            sb6.append('\n');
            sb6.append(str2);
            sb6.append('\n');
            d(d4.class, z16, z17);
            string = sb6.toString();
        }
        return string;
    }

    public static void c(StringBuilder sb6) {
        for (d dVar : f50592d) {
            if ((dVar instanceof e4) && dVar.f50682b) {
                int length = sb6.length();
                dVar.a(sb6);
                if (sb6.length() - length > 0) {
                    sb6.append('\n');
                }
            }
        }
    }

    public static void d(Class cls, boolean z16, boolean z17) {
        boolean z18;
        boolean z19 = true;
        for (d dVar : f50592d) {
            if (cls.isAssignableFrom(dVar.getClass())) {
                boolean z26 = dVar.f50682b;
                if (z16 || !z26) {
                    if (z17) {
                        synchronized (dVar) {
                            z18 = dVar.f50683c;
                        }
                        if (z18) {
                        }
                    }
                    if (z26 && z19) {
                        f50590c.append("#extraCrashMsg=\n");
                        z19 = false;
                    }
                    StringBuilder sb6 = f50590c;
                    int length = sb6.length();
                    dVar.a(sb6);
                    if (sb6.length() - length > 0) {
                        sb6.append('\n');
                    }
                }
            }
        }
    }
}
