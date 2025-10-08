package com.tencent.mm.plugin.finder.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class lc0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ lc0[] f119977d;

    static {
        lc0[] lc0VarArr = {new lc0("Default", 0, 0), new lc0("Small", 1, 1), new lc0("Large", 2, 2)};
        f119977d = lc0VarArr;
        wh5.b.a(lc0VarArr);
    }

    public lc0(String str, int i16, int i17) {
    }

    public static lc0 valueOf(String str) {
        return (lc0) Enum.valueOf(lc0.class, str);
    }

    public static lc0[] values() {
        return (lc0[]) f119977d.clone();
    }
}
