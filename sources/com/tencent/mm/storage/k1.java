package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k1[] f183536d;

    static {
        k1[] k1VarArr = {new k1("RECOMMEND_REASON_MODE_TIME", 0, 0), new k1("RECOMMEND_REASON_MODE_WORDING", 1, 1)};
        f183536d = k1VarArr;
        wh5.b.a(k1VarArr);
    }

    public k1(String str, int i16, int i17) {
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) f183536d.clone();
    }
}
