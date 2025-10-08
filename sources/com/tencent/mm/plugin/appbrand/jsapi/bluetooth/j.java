package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

/* loaded from: classes8.dex */
public final class j extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final f51.d f75573d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75574e;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(f51.d errorInfo, String str, int i16, kotlin.jvm.internal.i iVar) {
        str = (i16 & 2) != 0 ? null : str;
        kotlin.jvm.internal.o.g(errorInfo, "errorInfo");
        super(str);
        this.f75573d = errorInfo;
        this.f75574e = str;
    }
}
