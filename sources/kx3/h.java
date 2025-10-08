package kx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f294509d;

    static {
        h hVar = new h("NONE", 0);
        h hVar2 = new h("FROM_SNS", 1);
        h hVar3 = new h("FROM_AD", 2);
        h hVar4 = new h("FROM_LIVE", 3);
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.spring.SnsSpringUploadFeedType");
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.spring.SnsSpringUploadFeedType");
        f294509d = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.spring.SnsSpringUploadFeedType");
        h hVar = (h) Enum.valueOf(h.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.spring.SnsSpringUploadFeedType");
        return hVar;
    }

    public static h[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.spring.SnsSpringUploadFeedType");
        h[] hVarArr = (h[]) f294509d.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.spring.SnsSpringUploadFeedType");
        return hVarArr;
    }
}
