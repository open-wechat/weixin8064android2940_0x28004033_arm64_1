package com.tencent.mm.plugin.vlog.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: d, reason: collision with root package name */
    public static final e1 f165516d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e1[] f165517e;

    static {
        e1 e1Var = new e1("NONE", 0);
        f165516d = e1Var;
        e1[] e1VarArr = {e1Var, new e1("FADE", 1)};
        f165517e = e1VarArr;
        wh5.b.a(e1VarArr);
    }

    public e1(String str, int i16) {
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) f165517e.clone();
    }
}
