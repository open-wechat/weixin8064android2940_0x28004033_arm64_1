package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f75559d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f75560e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f75561f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f75562g;

    static {
        f fVar = new f("REJECTED", 0);
        f75559d = fVar;
        f fVar2 = new f("ACCEPTED_IN_FOREGROUND", 1);
        f75560e = fVar2;
        f fVar3 = new f("ALWAYS_ACCEPTED", 2);
        f75561f = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f75562g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f75562g.clone();
    }
}
