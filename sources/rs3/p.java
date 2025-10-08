package rs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f349230d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f349231e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f349232f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p[] f349233g;

    static {
        p pVar = new p("DOWN", 0);
        f349230d = pVar;
        p pVar2 = new p("MOVE", 1);
        f349231e = pVar2;
        p pVar3 = new p("UP_OR_CANCEL", 2);
        f349232f = pVar3;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.GestureEvent");
        p[] pVarArr = {pVar, pVar2, pVar3};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.GestureEvent");
        f349233g = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.GestureEvent");
        p pVar = (p) Enum.valueOf(p.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.GestureEvent");
        return pVar;
    }

    public static p[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.GestureEvent");
        p[] pVarArr = (p[]) f349233g.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.GestureEvent");
        return pVarArr;
    }
}
