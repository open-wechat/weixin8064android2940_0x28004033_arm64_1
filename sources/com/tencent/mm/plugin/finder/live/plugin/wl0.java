package com.tencent.mm.plugin.finder.live.plugin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class wl0 {

    /* renamed from: d, reason: collision with root package name */
    public static final wl0 f108900d;

    /* renamed from: e, reason: collision with root package name */
    public static final wl0 f108901e;

    /* renamed from: f, reason: collision with root package name */
    public static final wl0 f108902f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ wl0[] f108903g;

    static {
        wl0 wl0Var = new wl0("Hide", 0);
        f108900d = wl0Var;
        wl0 wl0Var2 = new wl0("Matching", 1);
        f108901e = wl0Var2;
        wl0 wl0Var3 = new wl0("Continue", 2);
        f108902f = wl0Var3;
        wl0[] wl0VarArr = {wl0Var, wl0Var2, wl0Var3};
        f108903g = wl0VarArr;
        wh5.b.a(wl0VarArr);
    }

    public wl0(String str, int i16) {
    }

    public static wl0 valueOf(String str) {
        return (wl0) Enum.valueOf(wl0.class, str);
    }

    public static wl0[] values() {
        return (wl0[]) f108903g.clone();
    }
}
