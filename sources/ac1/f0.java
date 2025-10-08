package ac1;

import com.tencent.live.TXLivePluginDef;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class f0 {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f2295d;

    /* renamed from: e, reason: collision with root package name */
    public static final f0 f2296e;

    /* renamed from: f, reason: collision with root package name */
    public static final f0 f2297f;

    /* renamed from: g, reason: collision with root package name */
    public static final f0 f2298g;

    /* renamed from: h, reason: collision with root package name */
    public static final f0 f2299h;

    /* renamed from: i, reason: collision with root package name */
    public static final f0 f2300i;

    /* renamed from: m, reason: collision with root package name */
    public static final f0 f2301m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ f0[] f2302n;

    static {
        f0 f0Var = new f0("SUCCESS", 0, 0, "OK");
        f2295d = f0Var;
        f0 f0Var2 = new f0("ILLEGAL_LINK", 1, TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "illegal link");
        f2296e = f0Var2;
        f0 f0Var3 = new f0("DECODE_LINK_FAIL", 2, TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR, "decode link fail");
        f2297f = f0Var3;
        f0 f0Var4 = new f0("USER_CANCEL", 3, TXLivePluginDef.ErrorCode.CODE_PLATFORMVIEWNOTFOUND, "user cancel");
        f2298g = f0Var4;
        f0 f0Var5 = new f0("CONTEXT_RELEASE", 4, TXLivePluginDef.ErrorCode.CODE_VALUEISNULL, "context release");
        f2299h = f0Var5;
        f0 f0Var6 = new f0("INTERRUPT", 5, -1005, "interrupt");
        f2300i = f0Var6;
        f0 f0Var7 = new f0("LAUNCH_PHASE_FAIL", 6, -1006, "launch phase fail");
        f2301m = f0Var7;
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3, f0Var4, f0Var5, f0Var6, f0Var7};
        f2302n = f0VarArr;
        wh5.b.a(f0VarArr);
    }

    public f0(String str, int i16, int i17, String str2) {
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f2302n.clone();
    }
}
