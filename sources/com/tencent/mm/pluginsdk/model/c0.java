package com.tencent.mm.pluginsdk.model;

import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f178959a;

    /* renamed from: b, reason: collision with root package name */
    public final String f178960b;

    /* renamed from: c, reason: collision with root package name */
    public final int f178961c;

    /* renamed from: d, reason: collision with root package name */
    public int f178962d;

    /* renamed from: e, reason: collision with root package name */
    public final String f178963e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f178964f;

    public c0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f178959a = "";
        this.f178960b = "";
        this.f178961c = -1;
        this.f178963e = "";
        this.f178964f = new HashMap();
        this.f178959a = url;
        this.f178963e = g0.f179011a.b(url);
    }

    public String toString() throws NoSuchAlgorithmException {
        Integer numValueOf = Integer.valueOf(hashCode());
        String strB = g0.f179011a.b(this.f178959a);
        String str = this.f178960b;
        Integer numValueOf2 = Integer.valueOf(this.f178961c);
        Integer numValueOf3 = Integer.valueOf(this.f178962d);
        Boolean bool = Boolean.FALSE;
        String str2 = String.format("BizImageBlankReportInfo %s {id: %s, timeTotal: %d, timeTaskRun: %d, timeFile: %d, timeNet: %d, timeScroll: %d, timeHevc: %d, timeThread: %d, \nnetType: %s, position: %d, imageSize: %d, retryCount: %d, downloadSuccess: %b, local: %b, \nurl: %s}", Arrays.copyOf(new Object[]{numValueOf, strB, 0L, 0L, 0L, 0L, 0L, 0L, 0L, str, numValueOf2, 0L, numValueOf3, bool, bool, this.f178959a}, 16));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }
}
