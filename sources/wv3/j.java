package wv3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.e0;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class j extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GLCardAnimView f417620e;

    public j(GLCardAnimView gLCardAnimView) {
        this.f417620e = gLCardAnimView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$3");
        GLCardAnimView gLCardAnimView = this.f417620e;
        if (GLCardAnimView.h(gLCardAnimView) != null) {
            m2.j("GLCardAnimView", "onPrepareCard", null);
            ((e0) GLCardAnimView.h(gLCardAnimView)).b();
        }
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        View view = gLCardAnimView.f154028v;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        if (view == null) {
            m2.e("GLCardAnimView", "playMainCardAnim, targetView==null", null);
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$3");
        } else {
            x3.i(new i(this), 100L);
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$3");
        }
    }
}
