package ev3;

import android.os.Handler;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import nr3.f0;
import pw3.x0;

/* loaded from: classes4.dex */
public final class g implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ u f224241d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f224242e;

    public g(u uVar, SnsInfo snsInfo) {
        this.f224241d = uVar;
        this.f224242e = snsInfo;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        long j16;
        y yVarA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$handleInteractType$1$1$1");
        f0 f0Var = (f0) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$handleInteractType$1$1$1");
        u uVar = this.f224241d;
        String strJ = uVar.j();
        StringBuilder sb6 = new StringBuilder("interactType is ");
        sb6.append(f0Var);
        sb6.append(", model snsId is ");
        SnsInfo snsInfo = this.f224242e;
        sb6.append(snsInfo.getSnsId());
        sb6.append(", snsIdStr is ");
        sb6.append(x0.t0(snsInfo.field_snsId));
        sb6.append(", mInAnimPlayingPeriod is ");
        SnsMethodCalculate.markStartTimeMs("access$getMInAnimPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        boolean z16 = uVar.G;
        SnsMethodCalculate.markEndTimeMs("access$getMInAnimPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        sb6.append(z16);
        m2.j(strJ, sb6.toString(), null);
        if (f0Var == f0.f313624p) {
            SnsMethodCalculate.markStartTimeMs("access$getMInAnimPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            boolean z17 = uVar.G;
            SnsMethodCalculate.markEndTimeMs("access$getMInAnimPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            if (!z17) {
                SnsMethodCalculate.markStartTimeMs("access$setMInAnimPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                uVar.G = true;
                SnsMethodCalculate.markEndTimeMs("access$setMInAnimPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                SnsMethodCalculate.markStartTimeMs("access$getMUIHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                Handler handler = uVar.f224260J;
                SnsMethodCalculate.markEndTimeMs("access$getMUIHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                f fVar = new f(uVar);
                SnsMethodCalculate.markStartTimeMs("access$getMAdBrandTopicInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                v vVar = uVar.A;
                SnsMethodCalculate.markEndTimeMs("access$getMAdBrandTopicInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                if (vVar == null || (yVarA = vVar.a()) == null) {
                    j16 = 0;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getBrandPreludeAnimDelayTime", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
                    j16 = yVarA.f224285g;
                    SnsMethodCalculate.markEndTimeMs("getBrandPreludeAnimDelayTime", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.BrandPreludeInfo");
                }
                handler.postDelayed(fVar, j16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$handleInteractType$1$1$1");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$handleInteractType$1$1$1");
        return f0Var2;
    }
}
