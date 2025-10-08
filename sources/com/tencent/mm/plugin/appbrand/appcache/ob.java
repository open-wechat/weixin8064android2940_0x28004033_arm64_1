package com.tencent.mm.plugin.appbrand.appcache;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public class ob extends k11.b {

    /* renamed from: q, reason: collision with root package name */
    public final int f71313q;

    /* renamed from: r, reason: collision with root package name */
    public String f71314r;

    public ob(String str, String str2, int i16, int i17, ea eaVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        super(String.format(Locale.ENGLISH, "WxaPkgZstd_%s_%d", str2, Integer.valueOf(i16)), m8.e(str2) + String.format("_%d_%d.wxapkg.zstd", Integer.valueOf(str2.hashCode()), Integer.valueOf(i16)), str, str2, i16, i17);
        this.f71313q = i16;
    }

    @Override // k11.b
    public List d() {
        return Arrays.asList(this.f179415c, f());
    }

    public String f() {
        return n8.f(this.f285563l, this.f71313q);
    }
}
