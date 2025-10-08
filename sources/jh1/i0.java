package jh1;

import com.tencent.live.TXLivePluginDef;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class i0 {

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f279968e;

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f279969f;

    /* renamed from: g, reason: collision with root package name */
    public static final i0 f279970g;

    /* renamed from: h, reason: collision with root package name */
    public static final i0 f279971h;

    /* renamed from: i, reason: collision with root package name */
    public static final i0 f279972i;

    /* renamed from: m, reason: collision with root package name */
    public static final i0 f279973m;

    /* renamed from: n, reason: collision with root package name */
    public static final i0 f279974n;

    /* renamed from: o, reason: collision with root package name */
    public static final i0 f279975o;

    /* renamed from: p, reason: collision with root package name */
    public static final i0 f279976p;

    /* renamed from: q, reason: collision with root package name */
    public static final i0 f279977q;

    /* renamed from: r, reason: collision with root package name */
    public static final i0 f279978r;

    /* renamed from: s, reason: collision with root package name */
    public static final i0 f279979s;

    /* renamed from: t, reason: collision with root package name */
    public static final i0 f279980t;

    /* renamed from: u, reason: collision with root package name */
    public static final i0 f279981u;

    /* renamed from: v, reason: collision with root package name */
    public static final i0 f279982v;

    /* renamed from: w, reason: collision with root package name */
    public static final i0 f279983w;

    /* renamed from: x, reason: collision with root package name */
    public static final i0 f279984x;

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ i0[] f279985y;

    /* renamed from: d, reason: collision with root package name */
    public final int f279986d;

    static {
        i0 i0Var = new i0("ERROR_OK", 0, 0);
        f279969f = i0Var;
        i0 i0Var2 = new i0("ERROR_GENERAL", 1, -1);
        f279970g = i0Var2;
        i0 i0Var3 = new i0("ERROR_ALREADY_RUNNING", 2, -2);
        f279971h = i0Var3;
        i0 i0Var4 = new i0("ERROR_FILE_ERROR", 3, -3);
        f279972i = i0Var4;
        i0 i0Var5 = new i0("ERROR_DISK_FULL", 4, -4);
        f279973m = i0Var5;
        i0 i0Var6 = new i0("ERROR_DISK_NOT_FOUND", 5, -5);
        f279974n = i0Var6;
        i0 i0Var7 = new i0("ERROR_WRONG_STATE", 6, -6);
        f279975o = i0Var7;
        i0 i0Var8 = new i0("ERROR_CANNOT_CONNECT", 7, -7);
        f279976p = i0Var8;
        i0 i0Var9 = new i0("ERROR_ACQUIRE_LOCK_FAILED", 8, -8);
        f279977q = i0Var9;
        i0 i0Var10 = new i0("ERROR_ALREADY_DELETED", 9, -9);
        f279978r = i0Var10;
        i0 i0Var11 = new i0("ERROR_UNDEFINED", 10, -1000);
        f279979s = i0Var11;
        i0 i0Var12 = new i0("ERROR_NONE_PARAM", 11, TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND);
        f279980t = i0Var12;
        i0 i0Var13 = new i0("ERROR_BACKUPPER_CREATE_ERROR", 12, TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR);
        f279981u = i0Var13;
        i0 i0Var14 = new i0("ERROR_TASK_INIT_FAIL", 13, TXLivePluginDef.ErrorCode.CODE_PLATFORMVIEWNOTFOUND);
        f279982v = i0Var14;
        i0 i0Var15 = new i0("ERROR_TASK_GET_CONVERSATION_FAILED", 14, TXLivePluginDef.ErrorCode.CODE_VALUEISNULL);
        f279983w = i0Var15;
        i0 i0Var16 = new i0("ERROR_ESTIMATE_FAILED", 15, -1009);
        f279984x = i0Var16;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3, i0Var4, i0Var5, i0Var6, i0Var7, i0Var8, i0Var9, i0Var10, i0Var11, i0Var12, i0Var13, i0Var14, i0Var15, i0Var16};
        f279985y = i0VarArr;
        wh5.b.a(i0VarArr);
        f279968e = new h0(null);
    }

    public i0(String str, int i16, int i17) {
        this.f279986d = i17;
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f279985y.clone();
    }
}
