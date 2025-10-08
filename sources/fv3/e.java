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
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdConsultBarView f233843d;

    public e(SnsAdConsultBarView snsAdConsultBarView) {
        this.f233843d = snsAdConsultBarView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$resetUI$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adconsultbar/SnsAdConsultBarView$resetUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("mTitle click, current index is ");
        SnsAdConsultBarView snsAdConsultBarView = this.f233843d;
        sb6.append(SnsAdConsultBarView.c(snsAdConsultBarView));
        m2.j("AdConsultBarView", sb6.toString(), null);
        g gVar = (g) ((ArrayList) SnsAdConsultBarView.b(snsAdConsultBarView)).get(SnsAdConsultBarView.c(snsAdConsultBarView));
        AdClickActionInfo adClickActionInfoB = gVar.b();
        if (adClickActionInfoB != null) {
            adClickActionInfoB.f152819a = 25;
        }
        n nVarA = SnsAdConsultBarView.a(snsAdConsultBarView);
        if (nVarA != null) {
            AdClickActionInfo adClickActionInfoB2 = gVar.b();
            SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            SnsInfo snsInfo = snsAdConsultBarView.f153521r;
            SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            nVarA.n(new au3.c(adClickActionInfoB2, snsInfo, SnsAdConsultBarView.c(snsAdConsultBarView), null, false, 0, false, null, 248, null));
        }
        n nVarA2 = SnsAdConsultBarView.a(snsAdConsultBarView);
        if (nVarA2 != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMTitleContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            ConsultAlphaContainer consultAlphaContainer = snsAdConsultBarView.f153514h;
            SnsMethodCalculate.markEndTimeMs("access$getMTitleContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView");
            nVarA2.k(consultAlphaContainer);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adconsultbar/SnsAdConsultBarView$resetUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$resetUI$2");
    }
}
