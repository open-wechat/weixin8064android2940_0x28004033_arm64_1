package fv3;

import android.view.View;
import au3.n;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.adconsultbar.ConsultAlphaContainer;
import com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import uq3.g;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdConsultBarView f233844d;

    public f(SnsAdConsultBarView snsAdConsultBarView) {
        this.f233844d = snsAdConsultBarView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$resetUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adconsultbar/SnsAdConsultBarView$resetUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("mConsultContainer click, current index is ");
        SnsAdConsultBarView snsAdConsultBarView = this.f233844d;
        sb6.append(SnsAdConsultBarView.c(snsAdConsultBarView));
        m2.j("AdConsultBarView", sb6.toString(), null);
        g gVar = (g) ((ArrayList) SnsAdConsultBarView.b(snsAdConsultBarView)).get(SnsAdConsultBarView.c(snsAdConsultBarView));
        AdClickActionInfo adClickActionInfoA = gVar.a();
        if (adClickActionInfoA != null) {
            adClickActionInfoA.f152819a = 26;
        }
        n nVarA = SnsAdConsultBarView.a(snsAdConsultBarView);
        if (nVarA != null) {
            AdClickActionInfo adClickActionInfoA2 = gVar.a();
            SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            SnsInfo snsInfo = snsAdConsultBarView.f153521r;
            SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            nVarA.n(new au3.c(adClickActionInfoA2, snsInfo, SnsAdConsultBarView.c(snsAdConsultBarView), null, false, 0, false, null, 248, null));
        }
        n nVarA2 = SnsAdConsultBarView.a(snsAdConsultBarView);
        if (nVarA2 != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMConsultContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            ConsultAlphaContainer consultAlphaContainer = snsAdConsultBarView.f153517n;
            SnsMethodCalculate.markEndTimeMs("access$getMConsultContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            nVarA2.k(consultAlphaContainer);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adconsultbar/SnsAdConsultBarView$resetUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$resetUI$3");
    }
}
