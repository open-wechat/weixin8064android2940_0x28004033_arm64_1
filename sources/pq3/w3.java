package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class w3 {

    /* renamed from: d, reason: collision with root package name */
    public static final w3 f330104d;

    /* renamed from: e, reason: collision with root package name */
    public static final w3 f330105e;

    /* renamed from: f, reason: collision with root package name */
    public static final w3 f330106f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ w3[] f330107g;

    static {
        w3 w3Var = new w3("VideoPath", 0);
        f330104d = w3Var;
        w3 w3Var2 = new w3("VideoComposition", 1);
        f330105e = w3Var2;
        w3 w3Var3 = new w3("Photo", 2);
        f330106f = w3Var3;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.SnsPostFinderType");
        w3[] w3VarArr = {w3Var, w3Var2, w3Var3};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.SnsPostFinderType");
        f330107g = w3VarArr;
        wh5.b.a(w3VarArr);
    }

    public w3(String str, int i16) {
    }

    public static w3 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.SnsPostFinderType");
        w3 w3Var = (w3) Enum.valueOf(w3.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.SnsPostFinderType");
        return w3Var;
    }

    public static w3[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.SnsPostFinderType");
        w3[] w3VarArr = (w3[]) f330107g.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.SnsPostFinderType");
        return w3VarArr;
    }
}
