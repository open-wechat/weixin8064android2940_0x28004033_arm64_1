package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f202172a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f202173b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f202174c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f202175d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f202176e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f202177f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f202178g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f202179h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f202180i;

    /* renamed from: j, reason: collision with root package name */
    public static final d f202181j;

    /* renamed from: k, reason: collision with root package name */
    public static final d f202182k;

    /* renamed from: l, reason: collision with root package name */
    public static final d f202183l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f202184m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f202185n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f202186o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ d[] f202187p;

    static {
        b1 b1Var = new b1("UNSUPPORTED");
        f202172a = b1Var;
        final String str = "XM_TYPE";
        d dVar = new d(str) { // from class: com.tencent.tmsqmsp.oaid2.c1
            {
                int i16 = 0;
                b1 b1Var2 = null;
                int i17 = 1;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                String str2 = d.f202185n;
                return (str2.equalsIgnoreCase("XIAOMI") || d.f202184m.equalsIgnoreCase("XIAOMI")) || (str2.equalsIgnoreCase("REDMI") || d.f202184m.equalsIgnoreCase("REDMI")) || (str2.equalsIgnoreCase("BLACKSHARK") || d.f202184m.equalsIgnoreCase("BLACKSHARK")) || str2.equalsIgnoreCase("MEITU") || (TextUtils.isEmpty(e.a("ro.miui.ui.version.name")) ^ true);
            }
        };
        f202173b = dVar;
        final String str2 = "VV_TYPE";
        d dVar2 = new d(str2) { // from class: com.tencent.tmsqmsp.oaid2.d1
            {
                int i16 = 1;
                b1 b1Var2 = null;
                int i17 = 2;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                return d.f202185n.equalsIgnoreCase("VIVO") || d.f202184m.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(e.a("ro.vivo.os.version"));
            }
        };
        f202174c = dVar2;
        final String str3 = "HW_TYPE";
        d dVar3 = new d(str3) { // from class: com.tencent.tmsqmsp.oaid2.e1
            {
                int i16 = 2;
                b1 b1Var2 = null;
                int i17 = 3;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                String str4 = d.f202185n;
                boolean z16 = str4.equalsIgnoreCase("HUAWEI") || d.f202184m.equalsIgnoreCase("HUAWEI");
                boolean z17 = str4.equalsIgnoreCase("HONOR") || d.f202184m.equalsIgnoreCase("HONOR");
                boolean z18 = d.f202186o < 31;
                boolean z19 = !TextUtils.isEmpty(e.a("ro.build.version.emui"));
                if (z16 || (z17 && z18)) {
                    return true;
                }
                return z19 && !z17;
            }
        };
        f202175d = dVar3;
        final String str4 = "OP_TYPE";
        d dVar4 = new d(str4) { // from class: com.tencent.tmsqmsp.oaid2.f1
            {
                int i16 = 3;
                b1 b1Var2 = null;
                int i17 = 4;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                String str5 = d.f202185n;
                return (str5.equalsIgnoreCase("OPPO") || d.f202184m.equalsIgnoreCase("OPPO") || !TextUtils.isEmpty(e.a("ro.build.version.opporom"))) || (str5.equalsIgnoreCase("REALME") || d.f202184m.equalsIgnoreCase("REALME")) || (str5.equalsIgnoreCase("ONEPLUS") || d.f202184m.equalsIgnoreCase("ONEPLUS"));
            }
        };
        f202176e = dVar4;
        final String str5 = "LX_TYPE";
        d dVar5 = new d(str5) { // from class: com.tencent.tmsqmsp.oaid2.g1
            {
                int i16 = 4;
                b1 b1Var2 = null;
                int i17 = 5;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
            @Override // com.tencent.tmsqmsp.oaid2.d
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean a() {
                /*
                    r5 = this;
                    java.lang.String r0 = com.tencent.tmsqmsp.oaid2.d.f202185n
                    java.lang.String r1 = "LENOVO"
                    boolean r2 = r0.equalsIgnoreCase(r1)
                    r3 = 0
                    r4 = 1
                    if (r2 != 0) goto L1e
                    java.lang.String r2 = com.tencent.tmsqmsp.oaid2.d.f202184m
                    boolean r1 = r2.equalsIgnoreCase(r1)
                    if (r1 != 0) goto L1e
                    java.lang.String r1 = "ZUK"
                    boolean r1 = r2.equalsIgnoreCase(r1)
                    if (r1 != 0) goto L1e
                    r1 = r3
                    goto L1f
                L1e:
                    r1 = r4
                L1f:
                    java.lang.String r2 = "MOTOROLA"
                    boolean r0 = r0.equalsIgnoreCase(r2)
                    if (r0 != 0) goto L31
                    java.lang.String r0 = com.tencent.tmsqmsp.oaid2.d.f202184m
                    boolean r0 = r0.equalsIgnoreCase(r2)
                    if (r0 != 0) goto L31
                    r0 = r3
                    goto L32
                L31:
                    r0 = r4
                L32:
                    if (r1 != 0) goto L37
                    if (r0 != 0) goto L37
                    return r3
                L37:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmsqmsp.oaid2.g1.a():boolean");
            }
        };
        f202177f = dVar5;
        final String str6 = "HS_TYPE";
        d dVar6 = new d(str6) { // from class: com.tencent.tmsqmsp.oaid2.h1
            {
                int i16 = 5;
                b1 b1Var2 = null;
                int i17 = 6;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                return d.f202185n.equalsIgnoreCase("ASUS") || d.f202184m.equalsIgnoreCase("ASUS");
            }
        };
        f202178g = dVar6;
        final String str7 = "SX_TYPE";
        d dVar7 = new d(str7) { // from class: com.tencent.tmsqmsp.oaid2.i1
            {
                int i16 = 6;
                b1 b1Var2 = null;
                int i17 = 7;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                return d.f202185n.equalsIgnoreCase("SAMSUNG") || d.f202184m.equalsIgnoreCase("SAMSUNG");
            }
        };
        f202179h = dVar7;
        final String str8 = "MZ_TYPE";
        d dVar8 = new d(str8) { // from class: com.tencent.tmsqmsp.oaid2.j1
            {
                int i16 = 7;
                b1 b1Var2 = null;
                int i17 = 8;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                String str9 = d.f202185n;
                return (str9.equalsIgnoreCase("MEIZU") || d.f202184m.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME")) || (str9.equalsIgnoreCase("ALPS") || d.f202184m.equalsIgnoreCase("ALPS"));
            }
        };
        f202180i = dVar8;
        final String str9 = "NB_TYPE";
        d dVar9 = new d(str9) { // from class: com.tencent.tmsqmsp.oaid2.y0
            {
                int i16 = 8;
                b1 b1Var2 = null;
                int i17 = 9;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                return d.f202185n.equalsIgnoreCase("NUBIA") || d.f202184m.equalsIgnoreCase("NUBIA");
            }
        };
        f202181j = dVar9;
        final String str10 = "MSA_TYPE";
        d dVar10 = new d(str10) { // from class: com.tencent.tmsqmsp.oaid2.z0
            {
                int i16 = 9;
                b1 b1Var2 = null;
                int i17 = 10;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                String str11 = d.f202185n;
                return (str11.equalsIgnoreCase("ZTE") || d.f202184m.equalsIgnoreCase("ZTE")) || (!TextUtils.isEmpty(e.a("ro.build.freeme.label")) || str11.equalsIgnoreCase("freemeos")) || str11.equalsIgnoreCase("SSUI");
            }
        };
        f202182k = dVar10;
        final String str11 = "HONOR_TYPE";
        d dVar11 = new d(str11) { // from class: com.tencent.tmsqmsp.oaid2.a1
            {
                int i16 = 10;
                b1 b1Var2 = null;
                int i17 = 11;
            }

            @Override // com.tencent.tmsqmsp.oaid2.d
            public final boolean a() {
                if (d.f202186o >= 31) {
                    return d.f202185n.equalsIgnoreCase("HONOR") || d.f202184m.equalsIgnoreCase("HONOR");
                }
                return false;
            }
        };
        f202183l = dVar11;
        f202187p = new d[]{b1Var, dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11};
        f202184m = Build.BRAND;
        f202185n = Build.MANUFACTURER;
        f202186o = Build.VERSION.SDK_INT;
    }

    public /* synthetic */ d(String str, int i16, int i17, b1 b1Var) {
        this(str, i16, i17);
    }

    public static boolean a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static d b() {
        for (d dVar : c()) {
            if (dVar.a()) {
                return dVar;
            }
        }
        return f202172a;
    }

    public static d[] c() {
        return (d[]) f202187p.clone();
    }

    public abstract boolean a();

    private d(String str, int i16, int i17) {
    }
}
