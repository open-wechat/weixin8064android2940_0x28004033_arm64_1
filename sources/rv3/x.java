package rv3;

import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f350220d;

    public x(f0 f0Var) {
        this.f350220d = f0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$1$1");
        mt3.p pVar = (mt3.p) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$1$1");
        f0 f0Var = this.f350220d;
        String strJ = f0Var.j();
        StringBuilder sb6 = new StringBuilder("observe numberTitle = ");
        sb6.append(pVar != null ? pVar.a() : null);
        m2.j(strJ, sb6.toString(), null);
        if (pVar == null || (strA = pVar.a()) == null) {
            SnsMethodCalculate.markStartTimeMs("access$getMAdHotDiscussedBarInfo$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
            h0 h0Var = f0Var.f350074w;
            SnsMethodCalculate.markEndTimeMs("access$getMAdHotDiscussedBarInfo$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
            strA = h0Var != null ? h0Var.a() : null;
        }
        if (!(strA == null || strA.length() == 0)) {
            SnsMethodCalculate.markStartTimeMs("access$getMDescTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
            TextView textViewY = f0Var.y();
            SnsMethodCalculate.markEndTimeMs("access$getMDescTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
            CharSequence text = textViewY != null ? textViewY.getText() : null;
            if (text == null) {
                text = "";
            }
            if (!strA.equals(text)) {
                SnsMethodCalculate.markStartTimeMs("access$getMDescTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
                TextView textViewY2 = f0Var.y();
                SnsMethodCalculate.markEndTimeMs("access$getMDescTextView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
                if (textViewY2 != null) {
                    textViewY2.setText(strA);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$1$1");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$1$1");
        return f0Var2;
    }
}
