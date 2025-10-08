package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o0[] f183656d;

    static {
        o0[] o0VarArr = {new o0("RECYCLE_CARD_FLAG_NORMAL", 0, 1), new o0("RECYCLE_CARD_FLAG_DEL", 1, 2)};
        f183656d = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16, int i17) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f183656d.clone();
    }
}
