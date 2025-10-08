package vq3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdAnimProxyUI f385505e;

    public c(SnsAdAnimProxyUI snsAdAnimProxyUI) {
        this.f385505e = snsAdAnimProxyUI;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$2");
        m2.j("SnsAdAnimProxyUI", "onAnimationEnd", null);
        SnsAdAnimProxyUI.K6(9);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        this.f385505e.L6();
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$2");
    }
}
