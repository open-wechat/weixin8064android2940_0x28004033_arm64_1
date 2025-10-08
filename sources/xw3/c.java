package xw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f427980e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f427981f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f427982g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f427983h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f427984i;

    /* renamed from: d, reason: collision with root package name */
    public final int f427985d;

    static {
        c cVar = new c("FIRST", 0, 1);
        f427980e = cVar;
        c cVar2 = new c("AFTER_MAX", 1, 2);
        f427981f = cVar2;
        c cVar3 = new c("BEFORE_MIN", 2, 3);
        f427982g = cVar3;
        c cVar4 = new c("EMPTY", 3, 4);
        f427983h = cVar4;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        f427984i = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
        this.f427985d = i17;
    }

    public static c valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        c cVar = (c) Enum.valueOf(c.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        return cVar;
    }

    public static c[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        c[] cVarArr = (c[]) f427984i.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        return cVarArr;
    }

    public final int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.config.SetSnsInfoType");
        return this.f427985d;
    }
}
