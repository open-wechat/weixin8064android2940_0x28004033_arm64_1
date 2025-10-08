package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j1[] f183518d;

    static {
        j1[] j1VarArr = {new j1("CARD_MODE", 0, 0), new j1("ARTICLE_MODE", 1, 1)};
        f183518d = j1VarArr;
        wh5.b.a(j1VarArr);
    }

    public j1(String str, int i16, int i17) {
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) f183518d.clone();
    }
}
