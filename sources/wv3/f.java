package wv3;

import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e0;
import com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nr3.t5;

/* loaded from: classes4.dex */
public class f implements t5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardAnimView f417616a;

    public f(CardAnimView cardAnimView) {
        this.f417616a = cardAnimView;
    }

    @Override // nr3.t5
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onFlipEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$4");
        int i16 = CardAnimView.f154014p;
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        CardAnimView cardAnimView = this.f417616a;
        cardAnimView.f154022n = false;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        if (CardAnimView.a(cardAnimView) != null) {
            ((e0) CardAnimView.a(cardAnimView)).a();
        }
        CardAnimView.b(cardAnimView, 4);
        SnsMethodCalculate.markEndTimeMs("onFlipEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$4");
    }

    @Override // nr3.t5
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onFlipStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$4");
        SnsMethodCalculate.markEndTimeMs("onFlipStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$4");
    }
}
