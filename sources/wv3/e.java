package wv3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e0;
import com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class e extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardAnimView f417615e;

    public e(CardAnimView cardAnimView) {
        this.f417615e = cardAnimView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$3");
        CardAnimView cardAnimView = this.f417615e;
        if (CardAnimView.a(cardAnimView) != null) {
            m2.j("ShakeCardAnimView", "onPrepareCard", null);
            ((e0) CardAnimView.a(cardAnimView)).b();
        }
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        View view = cardAnimView.f154019h;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        if (view == null) {
            m2.e("ShakeCardAnimView", "playMainCardAnim, targetView==null", null);
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$3");
        } else {
            x3.i(new d(this), 100L);
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView$3");
        }
    }
}
