package lw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class k0 {

    /* renamed from: e, reason: collision with root package name */
    public static final k0 f301129e;

    /* renamed from: f, reason: collision with root package name */
    public static final k0 f301130f;

    /* renamed from: g, reason: collision with root package name */
    public static final k0 f301131g;

    /* renamed from: h, reason: collision with root package name */
    public static final k0 f301132h;

    /* renamed from: i, reason: collision with root package name */
    public static final k0 f301133i;

    /* renamed from: m, reason: collision with root package name */
    public static final k0 f301134m;

    /* renamed from: n, reason: collision with root package name */
    public static final k0 f301135n;

    /* renamed from: o, reason: collision with root package name */
    public static final k0 f301136o;

    /* renamed from: p, reason: collision with root package name */
    public static final k0 f301137p;

    /* renamed from: q, reason: collision with root package name */
    public static final k0 f301138q;

    /* renamed from: r, reason: collision with root package name */
    public static final k0 f301139r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ k0[] f301140s;

    /* renamed from: d, reason: collision with root package name */
    public final long f301141d;

    static {
        k0 k0Var = new k0("CLICK_QUOTE_ON_MESSAGE", 0, 1L);
        f301129e = k0Var;
        k0 k0Var2 = new k0("SEND_QUOTE", 1, 2L);
        f301130f = k0Var2;
        k0 k0Var3 = new k0("JUMP_TO_ORIGINAL", 2, 3L);
        f301131g = k0Var3;
        k0 k0Var4 = new k0("BACK_TO_QUOTE_POSITION", 3, 4L);
        f301132h = k0Var4;
        k0 k0Var5 = new k0("CLICK_QUOTE_CONTENT_NOT_EXIST", 4, 5L);
        f301133i = k0Var5;
        k0 k0Var6 = new k0("LONG_PRESS_QUOTE_CONTENT_NOT_EXIST", 5, 6L);
        f301134m = k0Var6;
        k0 k0Var7 = new k0("CLICK_QUOTE_IN_INPUT_BOX", 6, 7L);
        f301135n = k0Var7;
        k0 k0Var8 = new k0("CLICK_QUOTE_MENU_ENTRY", 7, 8L);
        f301136o = k0Var8;
        k0 k0Var9 = new k0("LOCATE_IMAGE_QUOTE_IN_CHAT", 8, 9L);
        f301137p = k0Var9;
        k0 k0Var10 = new k0("LOCATE_TEXT_QUOTE_IN_CHAT", 9, 10L);
        f301138q = k0Var10;
        k0 k0Var11 = new k0("LOCATE_FILE_QUOTE_IN_CHAT", 10, 11L);
        f301139r = k0Var11;
        k0[] k0VarArr = {k0Var, k0Var2, k0Var3, k0Var4, k0Var5, k0Var6, k0Var7, k0Var8, k0Var9, k0Var10, k0Var11};
        f301140s = k0VarArr;
        wh5.b.a(k0VarArr);
    }

    public k0(String str, int i16, long j16) {
        this.f301141d = j16;
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f301140s.clone();
    }
}
