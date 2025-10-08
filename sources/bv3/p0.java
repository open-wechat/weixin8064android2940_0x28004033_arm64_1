package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Random;

/* loaded from: classes4.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Random f18329a = new Random();

    public static float a(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("getRandom", "com.tencent.mm.plugin.sns.ad.utils.RandomUtils");
        float fMin = Math.min(f16, f17);
        float fMax = Math.max(f16, f17) - fMin;
        SnsMethodCalculate.markStartTimeMs("getRandom", "com.tencent.mm.plugin.sns.ad.utils.RandomUtils");
        float fNextFloat = f18329a.nextFloat() * fMax;
        SnsMethodCalculate.markEndTimeMs("getRandom", "com.tencent.mm.plugin.sns.ad.utils.RandomUtils");
        float f18 = fNextFloat + fMin;
        SnsMethodCalculate.markEndTimeMs("getRandom", "com.tencent.mm.plugin.sns.ad.utils.RandomUtils");
        return f18;
    }
}
