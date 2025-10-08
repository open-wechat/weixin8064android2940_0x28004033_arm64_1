package rv3;

import android.os.Handler;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ k1 f350193d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f350194e;

    public q0(k1 k1Var, SnsInfo snsInfo) {
        this.f350193d = k1Var;
        this.f350194e = snsInfo;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1$1");
        nr3.f0 f0Var = (nr3.f0) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1$1");
        k1 k1Var = this.f350193d;
        String strJ = k1Var.j();
        StringBuilder sb6 = new StringBuilder("interactType is ");
        sb6.append(f0Var);
        sb6.append(", stateTriggerType is ");
        m1 m1VarX = k1.x(k1Var);
        sb6.append(m1VarX != null ? new Integer(m1VarX.b()) : null);
        sb6.append(", model snsId is ");
        SnsInfo snsInfo = this.f350194e;
        sb6.append(snsInfo.getSnsId());
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo.field_snsId));
        m2.j(strJ, sb6.toString(), null);
        m1 m1VarX2 = k1.x(k1Var);
        boolean z16 = false;
        if (!(m1VarX2 != null && m1VarX2.b() == 0)) {
            m1 m1VarX3 = k1.x(k1Var);
            if (m1VarX3 != null && m1VarX3.b() == 1) {
                z16 = true;
            }
            if (z16 && f0Var == nr3.f0.f313624p && pw3.l0.R(snsInfo)) {
                SnsMethodCalculate.markStartTimeMs("access$getMIsDoAlphaAnimation$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                boolean z17 = k1Var.f350121J;
                SnsMethodCalculate.markEndTimeMs("access$getMIsDoAlphaAnimation$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                if (!z17) {
                    SnsMethodCalculate.markStartTimeMs("access$setMIsDoAlphaAnimation$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                    k1Var.f350121J = true;
                    SnsMethodCalculate.markEndTimeMs("access$setMIsDoAlphaAnimation$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                    SnsMethodCalculate.markStartTimeMs("access$getMUIHandler$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                    Handler handler = k1Var.K;
                    SnsMethodCalculate.markEndTimeMs("access$getMUIHandler$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                    p0 p0Var = new p0(k1Var);
                    m1 m1VarX4 = k1.x(k1Var);
                    if (m1VarX4 != null) {
                        SnsMethodCalculate.markStartTimeMs("getStateTriggerTime", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
                        j16 = m1VarX4.f350163k;
                        SnsMethodCalculate.markEndTimeMs("getStateTriggerTime", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
                    } else {
                        j16 = 3000;
                    }
                    handler.postDelayed(p0Var, j16);
                }
            }
        } else if (f0Var == nr3.f0.f313615d) {
            ViewGroup viewGroupA = k1.A(k1Var);
            if (viewGroupA != null) {
                viewGroupA.setVisibility(4);
            }
            ViewGroup viewGroupZ = k1.z(k1Var);
            if (viewGroupZ != null) {
                viewGroupZ.setVisibility(0);
            }
        } else if (f0Var == nr3.f0.f313616e) {
            ViewGroup viewGroupA2 = k1.A(k1Var);
            if (viewGroupA2 != null) {
                viewGroupA2.setVisibility(0);
            }
            ViewGroup viewGroupZ2 = k1.z(k1Var);
            if (viewGroupZ2 != null) {
                viewGroupZ2.setVisibility(4);
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1$1");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1$1");
        return f0Var2;
    }
}
