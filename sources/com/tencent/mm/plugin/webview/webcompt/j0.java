package com.tencent.mm.plugin.webview.webcompt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class j0 {

    /* renamed from: e, reason: collision with root package name */
    public static final j0 f177638e;

    /* renamed from: f, reason: collision with root package name */
    public static final j0 f177639f;

    /* renamed from: g, reason: collision with root package name */
    public static final j0 f177640g;

    /* renamed from: h, reason: collision with root package name */
    public static final j0 f177641h;

    /* renamed from: i, reason: collision with root package name */
    public static final j0 f177642i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ j0[] f177643m;

    /* renamed from: d, reason: collision with root package name */
    public final String f177644d;

    static {
        j0 j0Var = new j0("STEP_CREATE_JS_CXT", 0, "createJsContext");
        f177638e = j0Var;
        j0 j0Var2 = new j0("STEP_EVAL_MAIN_FRAME", 1, "evalMainFrame");
        f177639f = j0Var2;
        j0 j0Var3 = new j0("STEP_GET_A8KEY", 2, "GetA8Key");
        f177640g = j0Var3;
        j0 j0Var4 = new j0("STEP_FETCH_WORKER", 3, "FetchWorker");
        f177641h = j0Var4;
        j0 j0Var5 = new j0("STEP_GET_APP_SCRIPT", 4, "GetAppScript");
        f177642i = j0Var5;
        j0[] j0VarArr = {j0Var, j0Var2, j0Var3, j0Var4, j0Var5};
        f177643m = j0VarArr;
        wh5.b.a(j0VarArr);
    }

    public j0(String str, int i16, String str2) {
        this.f177644d = str2;
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f177643m.clone();
    }
}
