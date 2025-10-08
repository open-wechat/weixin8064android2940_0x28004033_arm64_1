package n04;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r f308012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar) {
        super(1);
        this.f308012d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Resources resources;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$1");
        SnsMethodCalculate.markStartTimeMs("access$getInsectValue$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        r rVar = this.f308012d;
        int i16 = rVar.f308040h;
        SnsMethodCalculate.markEndTimeMs("access$getInsectValue$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        if (iIntValue != i16) {
            SnsMethodCalculate.markStartTimeMs("access$setInsectValue$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            rVar.f308040h = iIntValue;
            SnsMethodCalculate.markEndTimeMs("access$setInsectValue$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            SnsMethodCalculate.markStartTimeMs("access$getActivityContext$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            Activity activity = rVar.f308036d;
            SnsMethodCalculate.markEndTimeMs("access$getActivityContext$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            rVar.onConfigurationChanged((activity == null || (resources = activity.getResources()) == null) ? null : resources.getConfiguration());
        }
        Boolean bool = Boolean.FALSE;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$1");
        return bool;
    }
}
