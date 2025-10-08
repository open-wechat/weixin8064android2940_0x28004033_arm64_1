package com.tencent.mm.plugin.vlog.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f165471d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a0[] f165472e;

    static {
        a0 a0Var = new a0("NO_FILTER", 0);
        f165471d = a0Var;
        a0[] a0VarArr = {a0Var};
        f165472e = a0VarArr;
        wh5.b.a(a0VarArr);
    }

    public a0(String str, int i16) {
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f165472e.clone();
    }
}
