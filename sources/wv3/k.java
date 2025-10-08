package wv3;

import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e0;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nr3.t5;

/* loaded from: classes4.dex */
public class k implements t5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GLCardAnimView f417621a;

    public k(GLCardAnimView gLCardAnimView) {
        this.f417621a = gLCardAnimView;
    }

    @Override // nr3.t5
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onFlipEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$4");
        int i16 = GLCardAnimView.A;
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        GLCardAnimView gLCardAnimView = this.f417621a;
        gLCardAnimView.f154031y = false;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        if (GLCardAnimView.h(gLCardAnimView) != null) {
            ((e0) GLCardAnimView.h(gLCardAnimView)).a();
        }
        GLCardAnimView.i(gLCardAnimView, 4);
        SnsMethodCalculate.markEndTimeMs("onFlipEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$4");
    }

    @Override // nr3.t5
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onFlipStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$4");
        SnsMethodCalculate.markEndTimeMs("onFlipStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$4");
    }
}
