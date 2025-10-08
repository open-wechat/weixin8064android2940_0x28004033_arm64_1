package com.tencent.mm.plugin.performance.watchdogs;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static final s f144315e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f144316f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f144317g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ s[] f144318h;

    /* renamed from: d, reason: collision with root package name */
    public final int f144319d;

    static {
        s sVar = new s("DUMP_SUCCESS", 0, 0);
        f144315e = sVar;
        s sVar2 = new s("DUMP_FAILED", 1, 2);
        f144316f = sVar2;
        s sVar3 = new s("EXCEPTION", 2, 3);
        f144317g = sVar3;
        s[] sVarArr = {sVar, sVar2, sVar3};
        f144318h = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16, int i17) {
        this.f144319d = i17;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f144318h.clone();
    }
}
