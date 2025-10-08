package com.tencent.mm.feature.avatar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f62053d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f62054e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f62055f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f62056g;

    static {
        g gVar = new g("DISPATCH_HD_AVATAR", 0);
        f62053d = gVar;
        g gVar2 = new g("DISPATCH_NOT_HD_AVATAR", 1);
        f62054e = gVar2;
        g gVar3 = new g("DISPATCH_NOTHING", 2);
        f62055f = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f62056g = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f62056g.clone();
    }
}
