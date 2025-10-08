package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class i9 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i9[] f99801d;

    static {
        i9[] i9VarArr = {new i9("Show", 0, 1), new i9("Hide", 1, 2)};
        f99801d = i9VarArr;
        wh5.b.a(i9VarArr);
    }

    public i9(String str, int i16, int i17) {
    }

    public static i9 valueOf(String str) {
        return (i9) Enum.valueOf(i9.class, str);
    }

    public static i9[] values() {
        return (i9[]) f99801d.clone();
    }
}
