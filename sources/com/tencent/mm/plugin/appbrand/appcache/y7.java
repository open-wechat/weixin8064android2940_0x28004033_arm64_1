package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class y7 extends k11.b {

    /* renamed from: q, reason: collision with root package name */
    public final int f71675q;

    /* renamed from: r, reason: collision with root package name */
    public final int f71676r;

    public y7(String str, int i16, int i17, String str2, ea eaVar) {
        super(f(str, i16, i17), m8.e(str) + String.format(Locale.US, "_%s_%d_%d.wxapkg.diff", Integer.valueOf(str.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17)), str2, str, i17, 0);
        this.f71675q = i16;
        this.f71676r = i17;
        "@LibraryAppId".equals(str);
    }

    public static String f(String str, int i16, int i17) {
        return String.format(Locale.US, "WxaPkgDiff_%s_%d_%d", Integer.valueOf(str.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // k11.b
    public List d() {
        return Arrays.asList(this.f179415c, g());
    }

    public String g() {
        return n8.f(this.f285563l, this.f71676r);
    }
}
