package com.tencent.mm.plugin.wallet_core.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b1[] f170820d;

    static {
        b1[] b1VarArr = {new b1("PLUGIN", 0, 1), new b1("HONGBAO", 1, 2), new b1("TRANSFER", 2, 3)};
        f170820d = b1VarArr;
        wh5.b.a(b1VarArr);
    }

    public b1(String str, int i16, int i17) {
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) f170820d.clone();
    }
}
