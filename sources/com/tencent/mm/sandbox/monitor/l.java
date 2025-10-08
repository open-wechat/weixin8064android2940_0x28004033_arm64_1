package com.tencent.mm.sandbox.monitor;

import java.io.File;

/* loaded from: classes11.dex */
public abstract class l implements ps4.c {

    /* renamed from: f, reason: collision with root package name */
    public static final String f181814f = vj0.b.D();

    /* renamed from: a, reason: collision with root package name */
    public final int f181815a;

    /* renamed from: b, reason: collision with root package name */
    public int f181816b;

    /* renamed from: c, reason: collision with root package name */
    public int f181817c = o.e(d());

    /* renamed from: d, reason: collision with root package name */
    public final String f181818d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f181819e;

    public l(int i16, String str, int i17, boolean z16) {
        this.f181819e = false;
        this.f181816b = i16;
        this.f181818d = str;
        this.f181815a = i17;
        this.f181819e = z16;
        File file = new File(f181814f);
        if (!file.exists()) {
            file.mkdirs();
        }
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sandbox.monitor.l.c(java.lang.String, boolean):java.lang.String");
    }

    public String b() {
        return f181814f + this.f181818d + ".apk";
    }

    public String d() {
        return f181814f + this.f181818d + ".temp";
    }
}
