package pv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdDragViewContainer f331145e;

    public h(AdDragViewContainer adDragViewContainer) {
        this.f331145e = adDragViewContainer;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$6");
        AdDragViewContainer.a(this.f331145e).setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$6");
    }
}
