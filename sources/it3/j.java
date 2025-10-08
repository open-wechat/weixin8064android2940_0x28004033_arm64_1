package it3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

@cv4.b(dependencies = {j4.class})
/* loaded from: classes8.dex */
public final class j extends w {
    @Override // bv4.w
    public void onCreate(Context context) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        ((t6) ((j4) n0.c(j4.class))).Ia("MagicAdLandPage", i.f272398a);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureService");
    }
}
