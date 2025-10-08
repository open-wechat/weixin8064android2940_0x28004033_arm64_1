package dr3;

import android.graphics.Rect;
import android.text.TextPaint;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b f215671d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f215671d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable$textBound$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable$textBound$2");
        Rect rect = new Rect();
        SnsMethodCalculate.markStartTimeMs("access$getTextPaint$p", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        b bVar = this.f215671d;
        TextPaint textPaint = bVar.f215676e;
        SnsMethodCalculate.markEndTimeMs("access$getTextPaint$p", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markStartTimeMs("access$getText$p", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markEndTimeMs("access$getText$p", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markStartTimeMs("access$getText$p", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        SnsMethodCalculate.markEndTimeMs("access$getText$p", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable");
        String str = bVar.f215672a;
        textPaint.getTextBounds(str, 0, str.length(), rect);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable$textBound$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.drawable.WaterMarkDrawable$textBound$2");
        return rect;
    }
}
