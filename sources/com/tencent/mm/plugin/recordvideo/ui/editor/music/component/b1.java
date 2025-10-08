package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b1 {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f146918d;

    /* renamed from: e, reason: collision with root package name */
    public static final b1 f146919e;

    /* renamed from: f, reason: collision with root package name */
    public static final b1 f146920f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b1[] f146921g;

    static {
        b1 b1Var = new b1("NORMAL", 0);
        f146918d = b1Var;
        b1 b1Var2 = new b1("CATEGORY", 1);
        f146919e = b1Var2;
        b1 b1Var3 = new b1("ORIGINAL", 2);
        f146920f = b1Var3;
        b1[] b1VarArr = {b1Var, b1Var2, b1Var3};
        f146921g = b1VarArr;
        wh5.b.a(b1VarArr);
    }

    public b1(String str, int i16) {
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) f146921g.clone();
    }
}
