package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r9 {

    /* renamed from: d, reason: collision with root package name */
    public static final r9 f183764d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ r9[] f183765e;

    static {
        r9 r9Var = new r9("FIRST_SCREEN_OFF", 0);
        f183764d = r9Var;
        r9[] r9VarArr = {r9Var, new r9("ALARM", 1)};
        f183765e = r9VarArr;
        wh5.b.a(r9VarArr);
    }

    public r9(String str, int i16) {
    }

    public static r9 valueOf(String str) {
        return (r9) Enum.valueOf(r9.class, str);
    }

    public static r9[] values() {
        return (r9[]) f183765e.clone();
    }
}
