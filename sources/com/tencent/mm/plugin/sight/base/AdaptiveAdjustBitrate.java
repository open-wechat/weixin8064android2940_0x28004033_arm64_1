package com.tencent.mm.plugin.sight.base;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.d0;
import rj.w;

/* loaded from: classes13.dex */
public class AdaptiveAdjustBitrate {

    /* renamed from: t */
    public static volatile boolean f152609t;

    /* renamed from: a */
    public int f152610a;

    /* renamed from: b */
    public int f152611b;

    /* renamed from: c */
    public int f152612c;

    /* renamed from: d */
    public int f152613d;

    /* renamed from: e */
    public int f152614e;

    /* renamed from: f */
    public int f152615f;

    /* renamed from: g */
    public int f152616g;

    /* renamed from: h */
    public int f152617h;

    /* renamed from: i */
    public float f152618i;

    /* renamed from: j */
    public float f152619j;

    /* renamed from: k */
    public int f152620k;

    /* renamed from: l */
    public int f152621l;

    /* renamed from: m */
    public int f152622m;

    /* renamed from: n */
    public int f152623n;

    /* renamed from: o */
    public int f152624o;

    /* renamed from: p */
    public int f152625p;

    /* renamed from: q */
    public int f152626q;

    /* renamed from: r */
    public int f152627r;

    /* renamed from: s */
    public int f152628s;

    private static native float GetAuQaLevel(String str, float f16, float f17, int i16, boolean z16, boolean z17);

    private static native ABAPrams GetBitrate(String str, int i16, int i17, int i18, int i19, float f16, float f17, int i26, float f18, float f19, int i27, int i28, int i29, int i36, int i37, boolean z16);

    public static float a(String str, float f16, float f17, int i16, boolean z16, boolean z17) {
        g();
        return GetAuQaLevel(w.a(str, false), f16, f17, i16, z16, z17);
    }

    public static ABAPrams b(String str, int i16, int i17, int i18, int i19, float f16, float f17, int i26, float f18, float f19, int i27, int i28, int i29, int i36, int i37, boolean z16, a aVar) {
        g();
        ABAPrams aBAPramsGetBitrate = GetBitrate(w.a(str, false), i16, i17, i18, i19, f16, f17, i26, f18, f19, i27, i28, i29, i36, i37, z16);
        if (aBAPramsGetBitrate == null) {
            StringBuilder sb6 = new StringBuilder("get null result from GetBitrateVFS: ");
            boolean z17 = x8.f182599a;
            sb6.append(new c4());
            m2.e("AdaptiveAdjustBitrate", sb6.toString(), null);
            return null;
        }
        if (aVar.f152629a) {
            aBAPramsGetBitrate.outputHeight = ((aBAPramsGetBitrate.outputHeight + 8) >> 4) << 4;
            aBAPramsGetBitrate.outputWidth = ((aBAPramsGetBitrate.outputWidth + 8) >> 4) << 4;
            String str2 = "size[" + aBAPramsGetBitrate.outputWidth + "x" + aBAPramsGetBitrate.outputHeight + "]";
            StringBuilder sb7 = new StringBuilder("modified GetBitrateVFS align 16, size:");
            sb7.append(str2);
            sb7.append(" Scene:");
            sb7.append(i26);
            sb7.append(" stack: ");
            boolean z18 = x8.f182599a;
            sb7.append(new c4());
            m2.j("AdaptiveAdjustBitrate", sb7.toString(), null);
        } else {
            String str3 = "size[" + aBAPramsGetBitrate.outputWidth + "x" + aBAPramsGetBitrate.outputHeight + "]";
            StringBuilder sb8 = new StringBuilder("modified GetBitrateVFS abort, size:");
            sb8.append(str3);
            sb8.append(" Scene:");
            sb8.append(i26);
            sb8.append(" stack: ");
            boolean z19 = x8.f182599a;
            sb8.append(new c4());
            m2.j("AdaptiveAdjustBitrate", sb8.toString(), null);
        }
        return aBAPramsGetBitrate;
    }

    public static int d(int i16, int i17, int i18, int i19, float f16) {
        g();
        return getOrignalImageQuality(i16, i17, i18, i19, f16);
    }

    public static int e(int i16, int i17, int i18, int i19, float f16) {
        g();
        return getVideoImageQuality(i16, i17, i18, i19, f16);
    }

    public static ABAPrams f(String str, int i16, int i17, int i18, int i19, float f16, float f17, int i26, float f18, float f19, int i27, int i28) {
        g();
        return getVideoQuality(w.a(str, false), i16, i17, i18, i19, f16, f17, i26, f18, f19, i27, i28);
    }

    public static void g() {
        if (f152609t) {
            return;
        }
        if (!i.f152664a) {
            d0.o("xffmpeg");
            i.f152664a = true;
        }
        AdaptiveAdjustBitrate.class.getClassLoader();
        d0.n("adaptivebrres");
        f152609t = true;
    }

    private static native int getOrignalImageQuality(int i16, int i17, int i18, int i19, float f16);

    private static native int getVideoImageQuality(int i16, int i17, int i18, int i19, float f16);

    private static native ABAPrams getVideoQuality(String str, int i16, int i17, int i18, int i19, float f16, float f17, int i26, float f18, float f19, int i27, int i28);

    public static int h(String str, float f16, float f17, float f18, float f19, float f26) {
        g();
        return useAlgorithmCheckNonBlackFrameTimeStamp(w.a(str, false), f16, f17, f18, f19, f26);
    }

    private static native int useAlgorithmCheckNonBlackFrameTimeStamp(String str, float f16, float f17, float f18, float f19, float f26);

    public void c() {
        this.f152616g = 0;
        this.f152617h = 0;
        this.f152618i = 0.0f;
        this.f152619j = 0.0f;
        this.f152620k = 0;
        this.f152621l = 0;
        this.f152622m = 0;
        this.f152623n = 0;
        this.f152624o = 0;
        this.f152625p = 0;
        this.f152626q = 0;
        this.f152627r = 0;
        this.f152615f = 0;
    }

    public String toString() {
        return "[ sourceVideoPath null targetHeight " + this.f152610a + " targetWidth " + this.f152611b + " targetvideoBitrate " + this.f152612c + " reMuxStartTimeMs " + this.f152613d + " reMuxEndTimeMs " + this.f152614e + " remuxScene " + this.f152615f + " abaSwitch " + this.f152616g + " qpSwitch " + this.f152617h + " swHEVCRatio " + this.f152618i + " hwHEVCRatio " + this.f152619j + " ceilingVideoBR " + this.f152620k + " flooringVideoBR " + this.f152621l + " isEnableHEVC " + this.f152622m + " abaPreset " + this.f152623n + " minQP " + this.f152625p + " maxQP " + this.f152626q + " takePhotosVideoBR " + this.f152627r + " remuxScene " + this.f152615f + "]";
    }
}
