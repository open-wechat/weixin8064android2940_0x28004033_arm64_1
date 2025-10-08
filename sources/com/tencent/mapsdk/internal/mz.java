package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.File;

/* loaded from: classes11.dex */
public final class mz {

    /* renamed from: a, reason: collision with root package name */
    public static final String f31906a = "data/";

    /* renamed from: f, reason: collision with root package name */
    private static final String f31907f = "/tencentmapsdk/";

    /* renamed from: g, reason: collision with root package name */
    private static mz f31908g;

    /* renamed from: b, reason: collision with root package name */
    public String f31909b;

    /* renamed from: c, reason: collision with root package name */
    public String f31910c;

    /* renamed from: d, reason: collision with root package name */
    public String f31911d;

    /* renamed from: e, reason: collision with root package name */
    public String f31912e;

    /* renamed from: h, reason: collision with root package name */
    private Context f31913h;

    /* renamed from: i, reason: collision with root package name */
    private String f31914i;

    /* renamed from: j, reason: collision with root package name */
    private String f31915j;

    /* renamed from: k, reason: collision with root package name */
    private String f31916k;

    /* renamed from: l, reason: collision with root package name */
    private String f31917l;

    /* renamed from: m, reason: collision with root package name */
    private String f31918m;

    /* renamed from: n, reason: collision with root package name */
    private String f31919n;

    /* renamed from: o, reason: collision with root package name */
    private String f31920o;

    /* renamed from: p, reason: collision with root package name */
    private String f31921p;

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private mz(android.content.Context r5, com.tencent.tencentmap.mapsdk.maps.TencentMapOptions r6) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.mz.<init>(android.content.Context, com.tencent.tencentmap.mapsdk.maps.TencentMapOptions):void");
    }

    private static mz a(Context context) {
        return a(context, (TencentMapOptions) null);
    }

    private static String b(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        return externalFilesDir != null ? externalFilesDir.getAbsolutePath() : context.getFilesDir().getPath();
    }

    private static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.isDirectory() && file.canRead() && file.canWrite() && e(str) > 5;
    }

    private static long e(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return ((statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong()) / 1024) / 1024;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private void f() {
        this.f31919n = this.f31913h.getFilesDir().getAbsolutePath();
        this.f31916k = this.f31919n + "/tencentMapSdk/config/";
        this.f31920o = this.f31916k + "temp/";
        this.f31917l = this.f31919n + "/tencentMapSdk/assets/";
        this.f31918m = this.f31919n + "/tencentMapSdk/dynamicAssets/";
        Context context = this.f31913h;
        String strA = my.a(context).a(er.f30824e);
        if (hr.a(my.a(context).a(er.f30824e)) || hn.b("4.1.0", strA) <= 0) {
            return;
        }
        mx.a(context);
        ks.f(new File(this.f31916k));
        ks.f(new File(this.f31917l));
        ks.f(new File(this.f31919n + "/tencentMapSdk/subKey/"));
    }

    private void g() {
        String strA = a();
        String strA2 = ks.a(this.f31913h);
        if (hr.a(strA2)) {
            this.f31914i = strA + f31907f;
        } else {
            this.f31914i = strA + f31907f + strA2;
        }
        this.f31915j = this.f31914i + "/data/v4/render/";
        this.f31909b = this.f31914i + "/sat/";
        this.f31910c = this.f31915j + "closeRoadDatas/";
        this.f31911d = this.f31915j + "events/icons";
        this.f31912e = this.f31915j + "offlineMaps/";
    }

    private String h() {
        kt.a(this.f31909b);
        return this.f31909b;
    }

    private String i() {
        kt.a(this.f31910c);
        return this.f31910c;
    }

    private String j() {
        kt.a(this.f31911d);
        return this.f31911d;
    }

    private String k() {
        kt.a(this.f31912e);
        return this.f31912e;
    }

    public final File c() {
        return new File(this.f31914i);
    }

    public static mz a(Context context, TencentMapOptions tencentMapOptions) {
        if (f31908g == null) {
            f31908g = new mz(context, tencentMapOptions);
        }
        return f31908g;
    }

    public final String c(String str) {
        String str2;
        if (hr.a(str)) {
            str2 = this.f31920o;
        } else {
            str2 = a(str) + "temp/";
        }
        kt.a(str2);
        return str2;
    }

    public final File b() {
        return new File(this.f31914i + "/data/");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.tencent.tencentmap.mapsdk.maps.TencentMapOptions r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L34
            java.lang.String r5 = r5.getCustomCacheRootPath()
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L2f
            java.io.File r0 = new java.io.File
            r0.<init>(r5)
            boolean r1 = r0.isDirectory()
            if (r1 == 0) goto L2f
            boolean r1 = r0.canRead()
            if (r1 == 0) goto L2f
            boolean r0 = r0.canWrite()
            if (r0 == 0) goto L2f
            long r0 = e(r5)
            r2 = 5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2f
            r0 = 1
            goto L30
        L2f:
            r0 = 0
        L30:
            if (r0 == 0) goto L34
            r4.f31921p = r5
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.mz.a(com.tencent.tencentmap.mapsdk.maps.TencentMapOptions):void");
    }

    public final String b(String str) {
        String str2;
        if (hr.a(str)) {
            str2 = this.f31917l;
        } else {
            str2 = this.f31919n + "/tencentMapSdk/subKey/" + str + "/assets/";
        }
        kt.a(str2);
        return str2;
    }

    public final String e() {
        kt.a(this.f31918m);
        return this.f31918m;
    }

    public final String d() {
        kt.a(this.f31915j);
        return this.f31915j;
    }

    private void a(Context context, String str) {
        if (!hr.a(my.a(context).a(er.f30824e)) && hn.b("4.1.0", str) > 0) {
            mx.a(context);
            ks.f(new File(this.f31916k));
            ks.f(new File(this.f31917l));
            ks.f(new File(this.f31919n + "/tencentMapSdk/subKey/"));
        }
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.f31921p)) {
            return this.f31921p;
        }
        Context context = this.f31913h;
        String strB = b(context);
        if (e(strB) >= 5) {
            return strB;
        }
        String path = context.getFilesDir().getPath();
        return e(path) < 5 ? b(context) : path;
    }

    public final String a(String str) {
        String str2;
        if (hr.a(str)) {
            str2 = this.f31916k;
        } else {
            str2 = this.f31919n + "/tencentMapSdk/subKey/" + str + "/config/";
        }
        kt.a(str2);
        return str2;
    }
}
