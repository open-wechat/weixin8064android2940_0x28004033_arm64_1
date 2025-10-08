package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class f0 {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f313615d;

    /* renamed from: e, reason: collision with root package name */
    public static final f0 f313616e;

    /* renamed from: f, reason: collision with root package name */
    public static final f0 f313617f;

    /* renamed from: g, reason: collision with root package name */
    public static final f0 f313618g;

    /* renamed from: h, reason: collision with root package name */
    public static final f0 f313619h;

    /* renamed from: i, reason: collision with root package name */
    public static final f0 f313620i;

    /* renamed from: m, reason: collision with root package name */
    public static final f0 f313621m;

    /* renamed from: n, reason: collision with root package name */
    public static final f0 f313622n;

    /* renamed from: o, reason: collision with root package name */
    public static final f0 f313623o;

    /* renamed from: p, reason: collision with root package name */
    public static final f0 f313624p;

    /* renamed from: q, reason: collision with root package name */
    public static final f0 f313625q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ f0[] f313626r;

    static {
        f0 f0Var = new f0("LIKE", 0);
        f313615d = f0Var;
        f0 f0Var2 = new f0("UNLIKE", 1);
        f313616e = f0Var2;
        f0 f0Var3 = new f0("COMMENT", 2);
        f313617f = f0Var3;
        f0 f0Var4 = new f0("LIKE_ANIM_END", 3);
        f313618g = f0Var4;
        f0 f0Var5 = new f0("LIKE_RESPONSE", 4);
        f313619h = f0Var5;
        f0 f0Var6 = new f0("UNLIKE_STATE_SINGLE_TAP", 5);
        f313620i = f0Var6;
        f0 f0Var7 = new f0("LIKED_STATE_SINGLE_TAP", 6);
        f313621m = f0Var7;
        f0 f0Var8 = new f0("UNLIKE_STATE_DOUBLE_TAP", 7);
        f313622n = f0Var8;
        f0 f0Var9 = new f0("LIKED_STATE_DOUBLE_TAP", 8);
        f313623o = f0Var9;
        f0 f0Var10 = new f0("PLAY", 9);
        f313624p = f0Var10;
        f0 f0Var11 = new f0("BREAK_FRAME_PAG_END", 10);
        f313625q = f0Var11;
        f0 f0Var12 = new f0("UNLIKE_RESPONSE", 11);
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$InteractType");
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3, f0Var4, f0Var5, f0Var6, f0Var7, f0Var8, f0Var9, f0Var10, f0Var11, f0Var12};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$InteractType");
        f313626r = f0VarArr;
        wh5.b.a(f0VarArr);
    }

    public f0(String str, int i16) {
    }

    public static f0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$InteractType");
        f0 f0Var = (f0) Enum.valueOf(f0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$InteractType");
        return f0Var;
    }

    public static f0[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$InteractType");
        f0[] f0VarArr = (f0[]) f313626r.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$InteractType");
        return f0VarArr;
    }
}
