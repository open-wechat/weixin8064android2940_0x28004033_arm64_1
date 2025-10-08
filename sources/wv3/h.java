package wv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qv3.c f417618e;

    public h(GLCardAnimView gLCardAnimView, qv3.c cVar) {
        this.f417618e = cVar;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$2");
        qv3.c cVar = this.f417618e;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        cVar.f340517u = 0;
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$2");
    }
}
