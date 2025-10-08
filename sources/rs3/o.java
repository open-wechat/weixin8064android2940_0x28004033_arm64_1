package rs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f349225d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f349226e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f349227f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f349228g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o[] f349229h;

    static {
        o oVar = new o("HIDE", 0);
        f349225d = oVar;
        o oVar2 = new o("TO_TOP", 1);
        f349226e = oVar2;
        o oVar3 = new o("SHOW", 2);
        f349227f = oVar3;
        o oVar4 = new o("SHOW_KEY_BOARD_TO_TOP", 3);
        f349228g = oVar4;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AnimationType");
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AnimationType");
        f349229h = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AnimationType");
        o oVar = (o) Enum.valueOf(o.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AnimationType");
        return oVar;
    }

    public static o[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AnimationType");
        o[] oVarArr = (o[]) f349229h.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AnimationType");
        return oVarArr;
    }
}
