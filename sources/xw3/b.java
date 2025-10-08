package xw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f427974e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f427975f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f427976g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f427977h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b[] f427978i;

    /* renamed from: d, reason: collision with root package name */
    public final int f427979d;

    static {
        b bVar = new b("SUBMIT", 0, 1);
        f427974e = bVar;
        b bVar2 = new b("START", 1, 2);
        f427975f = bVar2;
        b bVar3 = new b("FINISH_V2", 2, 3);
        f427976g = bVar3;
        b bVar4 = new b("FINISH_V4", 3, 4);
        f427977h = bVar4;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.model.config.PredictType");
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.model.config.PredictType");
        f427978i = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f427979d = i17;
    }

    public static b valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.config.PredictType");
        b bVar = (b) Enum.valueOf(b.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.config.PredictType");
        return bVar;
    }

    public static b[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.model.config.PredictType");
        b[] bVarArr = (b[]) f427978i.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.model.config.PredictType");
        return bVarArr;
    }

    public final int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.config.PredictType");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.config.PredictType");
        return this.f427979d;
    }
}
