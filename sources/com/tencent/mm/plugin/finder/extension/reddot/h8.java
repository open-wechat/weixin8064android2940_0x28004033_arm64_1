package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class h8 {

    /* renamed from: d, reason: collision with root package name */
    public static final h8 f99758d;

    /* renamed from: e, reason: collision with root package name */
    public static final h8 f99759e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h8[] f99760f;

    static {
        h8 h8Var = new h8("Prepare", 0);
        f99758d = h8Var;
        h8 h8Var2 = new h8("Add", 1);
        f99759e = h8Var2;
        h8[] h8VarArr = {h8Var, h8Var2};
        f99760f = h8VarArr;
        wh5.b.a(h8VarArr);
    }

    public h8(String str, int i16) {
    }

    public static h8 valueOf(String str) {
        return (h8) Enum.valueOf(h8.class, str);
    }

    public static h8[] values() {
        return (h8[]) f99760f.clone();
    }
}
