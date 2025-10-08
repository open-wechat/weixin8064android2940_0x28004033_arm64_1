package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k2[] f99818d;

    static {
        k2[] k2VarArr = {new k2("NMFreqControl", 0, 1), new k2("OverXLimit", 1, 2)};
        f99818d = k2VarArr;
        wh5.b.a(k2VarArr);
    }

    public k2(String str, int i16, int i17) {
    }

    public static k2 valueOf(String str) {
        return (k2) Enum.valueOf(k2.class, str);
    }

    public static k2[] values() {
        return (k2[]) f99818d.clone();
    }
}
