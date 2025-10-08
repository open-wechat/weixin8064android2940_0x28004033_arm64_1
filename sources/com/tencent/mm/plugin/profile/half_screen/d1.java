package com.tencent.mm.plugin.profile.half_screen;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f144667d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f144668e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f144669f;

    /* renamed from: g, reason: collision with root package name */
    public static final d1 f144670g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d1[] f144671h;

    static {
        d1 d1Var = new d1("NotContains", 0);
        f144667d = d1Var;
        d1 d1Var2 = new d1("Saved", 1);
        f144668e = d1Var2;
        d1 d1Var3 = new d1("NotChanged", 2);
        f144669f = d1Var3;
        d1 d1Var4 = new d1("Failed", 3);
        f144670g = d1Var4;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3, d1Var4};
        f144671h = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f144671h.clone();
    }
}
