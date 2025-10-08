package com.tencent.mm.plugin.finder.feed.model.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f102203d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y0[] f102204e;

    static {
        y0 y0Var = new y0("GREEDY", 0);
        y0 y0Var2 = new y0("NORMAL", 1);
        f102203d = y0Var2;
        y0[] y0VarArr = {y0Var, y0Var2};
        f102204e = y0VarArr;
        wh5.b.a(y0VarArr);
    }

    public y0(String str, int i16) {
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) f102204e.clone();
    }
}
