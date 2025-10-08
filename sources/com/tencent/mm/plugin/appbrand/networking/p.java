package com.tencent.mm.plugin.appbrand.networking;

import java.io.IOException;
import java.util.Locale;

/* loaded from: classes8.dex */
public class p extends IOException {

    /* renamed from: d, reason: collision with root package name */
    public final o f81142d;

    /* renamed from: e, reason: collision with root package name */
    public final int f81143e;

    /* renamed from: f, reason: collision with root package name */
    public final String f81144f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.protobuf.f f81145g;

    public p(o oVar, int i16, String str, com.tencent.mm.protobuf.f fVar) {
        super(String.format(Locale.US, "[%s %d %s]", oVar.toString(), Integer.valueOf(i16), str));
        this.f81142d = oVar;
        this.f81143e = i16;
        this.f81144f = str;
        this.f81145g = fVar;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CgiError{err=" + this.f81142d + ", errCode=" + this.f81143e + ", message='" + this.f81144f + "'}";
    }
}
