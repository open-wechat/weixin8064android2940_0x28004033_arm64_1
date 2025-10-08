package ty3;

import android.content.res.Configuration;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f368098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var) {
        super(1);
        this.f368098d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$6");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$6");
        SnsMethodCalculate.markStartTimeMs("access$getInsectValue$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        f0 f0Var = this.f368098d;
        int i16 = f0Var.f368143i;
        SnsMethodCalculate.markEndTimeMs("access$getInsectValue$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        if (iIntValue != i16) {
            SnsMethodCalculate.markStartTimeMs("access$setInsectValue$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            f0Var.f368143i = iIntValue;
            SnsMethodCalculate.markEndTimeMs("access$setInsectValue$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            Configuration configuration = f0Var.getContext().getResources().getConfiguration();
            kotlin.jvm.internal.o.f(configuration, "getConfiguration(...)");
            f0Var.onConfigurationChanged(configuration);
        }
        Boolean bool = Boolean.FALSE;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$6");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$6");
        return bool;
    }
}
