package pq3;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u3 f330031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(u3 u3Var) {
        super(1);
        this.f330031d = u3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Resources resources;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$1");
        SnsMethodCalculate.markStartTimeMs("access$getInsectValue$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        u3 u3Var = this.f330031d;
        int i16 = u3Var.f330087i;
        SnsMethodCalculate.markEndTimeMs("access$getInsectValue$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (iIntValue != i16) {
            SnsMethodCalculate.markStartTimeMs("access$setInsectValue$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            u3Var.f330087i = iIntValue;
            SnsMethodCalculate.markEndTimeMs("access$setInsectValue$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            SnsMethodCalculate.markStartTimeMs("access$getActivityContext$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            Activity activity = u3Var.f330083e;
            SnsMethodCalculate.markEndTimeMs("access$getActivityContext$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            u3Var.b((activity == null || (resources = activity.getResources()) == null) ? null : resources.getConfiguration());
        }
        Boolean bool = Boolean.FALSE;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$1");
        return bool;
    }
}
