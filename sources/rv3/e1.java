package rv3;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f350063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f350064e;

    public e1(k1 k1Var, Context context) {
        this.f350063d = k1Var;
        this.f350064e = context;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1$1");
        mt3.p pVar = (mt3.p) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1$1");
        k1 k1Var = this.f350063d;
        String strJ = k1Var.j();
        StringBuilder sb6 = new StringBuilder("observe numberTitle = ");
        sb6.append(pVar != null ? pVar.a() : null);
        m2.j(strJ, sb6.toString(), null);
        if (pVar == null || (strA = pVar.a()) == null) {
            m1 m1VarX = k1.x(k1Var);
            strA = m1VarX != null ? m1VarX.a() : null;
        }
        if (!(strA == null || strA.length() == 0)) {
            SnsMethodCalculate.markStartTimeMs("access$getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
            TextView textViewG = k1Var.G();
            SnsMethodCalculate.markEndTimeMs("access$getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
            CharSequence text = textViewG != null ? textViewG.getText() : null;
            if (text == null) {
                text = "";
            }
            if (!strA.equals(text)) {
                SnsMethodCalculate.markStartTimeMs("access$getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                TextView textViewG2 = k1Var.G();
                SnsMethodCalculate.markEndTimeMs("access$getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                if (textViewG2 != null) {
                    textViewG2.setText(strA);
                }
                SnsMethodCalculate.markStartTimeMs("access$getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                TextView textViewG3 = k1Var.G();
                SnsMethodCalculate.markEndTimeMs("access$getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                Context context = this.f350064e;
                float fB = is4.a.b(context, 14) * is4.a.q(context);
                SnsMethodCalculate.markStartTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                float f16 = k1Var.I;
                SnsMethodCalculate.markEndTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
                pw3.l0.b(context, textViewG3, fB, f16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1$1");
        return f0Var;
    }
}
