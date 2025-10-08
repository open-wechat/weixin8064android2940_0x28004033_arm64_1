package com.tencent.mm.ui.contact;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class h5 {

    /* renamed from: a */
    public static final int f193825a;

    /* renamed from: b */
    public static final int f193826b;

    /* renamed from: c */
    public static int f193827c;

    /* renamed from: d */
    public static int f193828d;

    /* renamed from: e */
    public static final int f193829e;

    /* renamed from: f */
    public static final int f193830f;

    /* renamed from: g */
    public static final int f193831g;

    /* renamed from: h */
    public static final int f193832h;

    /* renamed from: i */
    public static final int f193833i;

    /* renamed from: j */
    public static final int f193834j;

    /* renamed from: k */
    public static final int f193835k;

    /* renamed from: l */
    public static final boolean[] f193836l;

    static {
        int iG = g(256, 16, 1, 2, 4);
        f193825a = iG;
        f193826b = g(16, 1, 2, 4, 64, 16384);
        f193827c = g(16, 1, 2, 4, 64, 16384, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        g(16, 1, 2, 4, 16384, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        f193828d = g(16, 1, 2, 4, 64, 4096, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        f193829e = g(1, 2, 4, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        f193830f = g(iG, 64, 16384, 4096, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        f193831g = g(16, 2, 16384, 4);
        f193832h = g(iG, 16384, 64, 4096, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        f193833i = g(iG, 16384, 64, 131072, 8192, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        f193834j = g(16, 32, 1, 4, 2, 64);
        g(1, 2, 4, 64, 256, 16384);
        f193835k = g(TPMediaCodecProfileLevel.HEVCHighTierLevel62, 67108864, 1, 2, 4, 64, 16384);
        g(f193827c, 131072);
        f193836l = new boolean[]{false};
    }

    public static int a() {
        e();
        return f193828d;
    }

    public static HashSet b() {
        HashSet hashSet = new HashSet();
        hashSet.add("weixin");
        return hashSet;
    }

    public static HashSet c() {
        HashSet hashSetG = nt0.b2.g();
        hashSetG.add(nt0.w1.s());
        hashSetG.add("weixin");
        hashSetG.addAll(((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).sa());
        return hashSetG;
    }

    public static boolean d(int i16, int i17) {
        return (i16 & i17) > 0;
    }

    public static void e() {
        boolean[] zArr = f193836l;
        if (zArr[0]) {
            return;
        }
        boolean zF = f();
        synchronized (zArr) {
            if (!zArr[0]) {
                if (zF) {
                    if (!d(f193827c, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                        f193827c = g(f193827c, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                    }
                    if (!d(f193828d, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                        f193828d = g(f193828d, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                    }
                } else {
                    if (d(f193827c, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                        f193827c &= -16777217;
                    }
                    if (d(f193828d, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                        f193828d &= -16777217;
                    }
                }
                zArr[0] = true;
            }
        }
    }

    public static boolean f() {
        int iB;
        try {
            iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ShowOpenImInGroup", 0);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MMSelectContactLogic", "get config val crashed. use 0 as default", null);
            iB = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMSelectContactLogic", "config_val %s ", Integer.valueOf(iB));
        return iB != 0;
    }

    public static int g(int... iArr) {
        if (iArr == null) {
            return 0;
        }
        int i16 = 0;
        for (int i17 : iArr) {
            i16 |= i17;
        }
        return i16;
    }
}
