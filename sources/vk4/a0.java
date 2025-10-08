package vk4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a0 f383970e;

    /* renamed from: f, reason: collision with root package name */
    public static final a0 f383971f;

    /* renamed from: g, reason: collision with root package name */
    public static final a0 f383972g;

    /* renamed from: h, reason: collision with root package name */
    public static final a0 f383973h;

    /* renamed from: i, reason: collision with root package name */
    public static final a0 f383974i;

    /* renamed from: m, reason: collision with root package name */
    public static final a0 f383975m;

    /* renamed from: n, reason: collision with root package name */
    public static final a0 f383976n;

    /* renamed from: o, reason: collision with root package name */
    public static final a0 f383977o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ a0[] f383978p;

    /* renamed from: d, reason: collision with root package name */
    public final int f383979d;

    static {
        a0 a0Var = new a0("WEBVIEW_CLOSE", 0, 1);
        f383970e = a0Var;
        a0 a0Var2 = new a0("SWITCH_TO_BACKGROUND", 1, 2);
        f383971f = a0Var2;
        a0 a0Var3 = new a0("SWITCH_TO_FOREGROUND", 2, 3);
        f383972g = a0Var3;
        a0 a0Var4 = new a0("LAUNCH_3RD_APP", 3, 4);
        f383973h = a0Var4;
        a0 a0Var5 = new a0("CALL_FOR_PAY", 4, 6);
        f383974i = a0Var5;
        a0 a0Var6 = new a0("FINISH_PAY", 5, 7);
        f383975m = a0Var6;
        a0 a0Var7 = new a0("WEBVIEW_CLIP", 6, 8);
        f383976n = a0Var7;
        a0 a0Var8 = new a0("CALL_FOR_KEYBOARD", 7, 9);
        f383977o = a0Var8;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3, a0Var4, a0Var5, a0Var6, a0Var7, a0Var8};
        f383978p = a0VarArr;
        wh5.b.a(a0VarArr);
    }

    public a0(String str, int i16, int i17) {
        this.f383979d = i17;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f383978p.clone();
    }
}
