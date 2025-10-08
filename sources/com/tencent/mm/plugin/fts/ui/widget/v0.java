package com.tencent.mm.plugin.fts.ui.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class v0 {

    /* renamed from: e, reason: collision with root package name */
    public static final v0 f129985e;

    /* renamed from: f, reason: collision with root package name */
    public static final v0 f129986f;

    /* renamed from: g, reason: collision with root package name */
    public static final v0 f129987g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ v0[] f129988h;

    /* renamed from: d, reason: collision with root package name */
    public final int f129989d;

    static {
        v0 v0Var = new v0("default", 0, 0);
        f129985e = v0Var;
        v0 v0Var2 = new v0("switchByCheckBox", 1, 1);
        f129986f = v0Var2;
        v0 v0Var3 = new v0("switchByInput", 2, 2);
        f129987g = v0Var3;
        v0[] v0VarArr = {v0Var, v0Var2, v0Var3};
        f129988h = v0VarArr;
        wh5.b.a(v0VarArr);
    }

    public v0(String str, int i16, int i17) {
        this.f129989d = i17;
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) f129988h.clone();
    }
}
