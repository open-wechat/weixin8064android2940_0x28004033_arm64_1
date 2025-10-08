package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class h1 {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f330266d;

    /* renamed from: e, reason: collision with root package name */
    public static final h1 f330267e;

    /* renamed from: f, reason: collision with root package name */
    public static final h1 f330268f;

    /* renamed from: g, reason: collision with root package name */
    public static final h1 f330269g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ h1[] f330270h;

    static {
        h1 h1Var = new h1("SINGLE_PHOTO", 0);
        f330266d = h1Var;
        h1 h1Var2 = new h1("MULTIPLE_PHOTO", 1);
        f330267e = h1Var2;
        h1 h1Var3 = new h1("SINGLE_VIDEO", 2);
        f330268f = h1Var3;
        h1 h1Var4 = new h1("NONE", 3);
        f330269g = h1Var4;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaType");
        h1[] h1VarArr = {h1Var, h1Var2, h1Var3, h1Var4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaType");
        f330270h = h1VarArr;
        wh5.b.a(h1VarArr);
    }

    public h1(String str, int i16) {
    }

    public static h1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaType");
        h1 h1Var = (h1) Enum.valueOf(h1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaType");
        return h1Var;
    }

    public static h1[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaType");
        h1[] h1VarArr = (h1[]) f330270h.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaType");
        return h1VarArr;
    }
}
