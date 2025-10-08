package com.tencent.mm.plugin.appbrand.jsapi.media;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class i7 implements h7 {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ i7[] f77030e;

    /* renamed from: d, reason: collision with root package name */
    public final int f77031d;

    static {
        i7[] i7VarArr = {new i7("IMAGE", 0, 1), new i7("VIDEO", 1, 2)};
        f77030e = i7VarArr;
        wh5.b.a(i7VarArr);
    }

    public i7(String str, int i16, int i17) {
        this.f77031d = i17;
    }

    public static i7 valueOf(String str) {
        return (i7) Enum.valueOf(i7.class, str);
    }

    public static i7[] values() {
        return (i7[]) f77030e.clone();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.h7
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.h7
    public int h() {
        return this.f77031d;
    }
}
