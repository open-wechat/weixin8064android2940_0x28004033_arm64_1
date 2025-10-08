package rv3;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f350065d;

    public f(k kVar) {
        this.f350065d = kVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$1$1");
        mt3.p pVar = (mt3.p) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$1$1");
        k kVar = this.f350065d;
        String strJ = kVar.j();
        StringBuilder sb6 = new StringBuilder("observe numberTitle = ");
        sb6.append(pVar != null ? pVar.a() : null);
        m2.j(strJ, sb6.toString(), null);
        TextView textViewX = k.x(kVar);
        Context context = textViewX != null ? textViewX.getContext() : null;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$1$1");
        } else {
            if (pVar == null || (strA = pVar.a()) == null) {
                SnsMethodCalculate.markStartTimeMs("access$getMAdHighlightTagInfo$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
                l lVar = kVar.f350116v;
                SnsMethodCalculate.markEndTimeMs("access$getMAdHighlightTagInfo$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
                strA = lVar != null ? lVar.a() : null;
            }
            if (!(strA == null || strA.length() == 0)) {
                TextView textViewX2 = k.x(kVar);
                CharSequence text = textViewX2 != null ? textViewX2.getText() : null;
                if (text == null) {
                    text = "";
                }
                if (!strA.equals(text)) {
                    TextView textViewX3 = k.x(kVar);
                    if (textViewX3 != null) {
                        textViewX3.setText(strA);
                    }
                    TextView textViewX4 = k.x(kVar);
                    float fB = is4.a.b(context, 14) * is4.a.q(context);
                    SnsMethodCalculate.markStartTimeMs("access$getAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
                    float f16 = kVar.f350117w;
                    SnsMethodCalculate.markEndTimeMs("access$getAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
                    pw3.l0.b(context, textViewX4, fB, f16);
                }
            }
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$1$1");
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$1$1");
        return f0Var;
    }
}
