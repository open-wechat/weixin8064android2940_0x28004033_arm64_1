package pv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ AdDragViewContainer f331143e;

    public f(AdDragViewContainer adDragViewContainer) {
        this.f331143e = adDragViewContainer;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$4");
        int i16 = AdDragViewContainer.f153771w;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        AdDragViewContainer adDragViewContainer = this.f331143e;
        j jVar = adDragViewContainer.f153784s;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        if (jVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
            j jVar2 = adDragViewContainer.f153784s;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
            jVar2.c();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$4");
    }
}
