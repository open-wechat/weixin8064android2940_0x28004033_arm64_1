package com.tencent.wechat.aff.emoticon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f202706d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f202707e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f202708f;

    static {
        g gVar = new g("SUCCESS", 0);
        f202706d = gVar;
        g gVar2 = new g("FAILURE", 1);
        f202707e = gVar2;
        g[] gVarArr = {gVar, gVar2};
        f202708f = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f202708f.clone();
    }
}
