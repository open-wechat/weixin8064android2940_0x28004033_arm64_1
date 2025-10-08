package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f65170d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f65171e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f65172f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ s[] f65173g;

    static {
        s sVar = new s("INITIALIZING", 0);
        f65170d = sVar;
        s sVar2 = new s("SHOW", 1);
        f65171e = sVar2;
        s sVar3 = new s("HIDE", 2);
        f65172f = sVar3;
        s[] sVarArr = {sVar, sVar2, sVar3};
        f65173g = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f65173g.clone();
    }
}
