package com.tencent.mm.plugin.wallet_core.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c1[] f170827d;

    static {
        c1[] c1VarArr = {new c1("TUISHUITONG", 0, "gh_f77aa7ace25f"), new c1("MAIDAN", 1, "gh_2ab5b6aa7926"), new c1("ZHUANZHANGZHUSHOU", 2, "gh_63cd0e2fbb0a"), new c1("JIZHANGBEN", 3, "gh_943c579390b7"), new c1("HKSHOUQIANMA", 4, "gh_6efce7e1896f")};
        f170827d = c1VarArr;
        wh5.b.a(c1VarArr);
    }

    public c1(String str, int i16, String str2) {
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f170827d.clone();
    }
}
