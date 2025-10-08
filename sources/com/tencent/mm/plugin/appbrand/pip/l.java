package com.tencent.mm.plugin.appbrand.pip;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f82407d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f82408e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f82409f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f82410g;

    static {
        l lVar = new l("SUCCESS", 0);
        f82407d = lVar;
        l lVar2 = new l("FAIL_SINCE_IS_EXITING", 1);
        f82408e = lVar2;
        l lVar3 = new l("FAIL_SINCE_NOT_IN_PIP", 2);
        f82409f = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f82410g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f82410g.clone();
    }
}
