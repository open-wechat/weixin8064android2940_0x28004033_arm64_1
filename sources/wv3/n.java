package wv3;

import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0;
import com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes4.dex */
public class n implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeCardAnimView f417622d;

    public n(ShakeCardAnimView shakeCardAnimView) {
        this.f417622d = shakeCardAnimView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
        int i16 = ShakeCardAnimView.f154033o;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        this.f417622d.f154040m = true;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
        m2.j("ShakeCardAnimView", "PagView onAnimationEnd", null);
        int i16 = ShakeCardAnimView.f154033o;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        ShakeCardAnimView shakeCardAnimView = this.f417622d;
        shakeCardAnimView.f154040m = false;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        q qVar = shakeCardAnimView.f154041n;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        if (qVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            q qVar2 = shakeCardAnimView.f154041n;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            e0 e0Var = (e0) qVar2;
            e0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onPagAnimEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$7");
            i0 i0Var = e0Var.f153365b;
            ShakeCardAnimView shakeCardAnimViewS = i0.s(i0Var);
            shakeCardAnimViewS.getClass();
            SnsMethodCalculate.markStartTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            if (shakeCardAnimViewS.f154039i) {
                GLCardAnimView gLCardAnimView = shakeCardAnimViewS.f154038h;
                gLCardAnimView.getClass();
                SnsMethodCalculate.markStartTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                z16 = gLCardAnimView.f154031y;
                SnsMethodCalculate.markEndTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                SnsMethodCalculate.markEndTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            } else {
                CardAnimView cardAnimView = shakeCardAnimViewS.f154037g;
                cardAnimView.getClass();
                SnsMethodCalculate.markStartTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                z16 = cardAnimView.f154022n;
                SnsMethodCalculate.markEndTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                SnsMethodCalculate.markEndTimeMs("isCardAniming", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            }
            m2.j("AdLandingPageEggCardHelper", "onPagAnimEnd, isCardAniming=" + z16, null);
            if (!z16) {
                i0.s(i0Var).setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("onPagAnimEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$7");
        }
        ShakeCardAnimView.a(shakeCardAnimView).i(this);
        ShakeCardAnimView.a(shakeCardAnimView).n();
        shakeCardAnimView.removeView(ShakeCardAnimView.a(shakeCardAnimView));
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$1");
    }
}
