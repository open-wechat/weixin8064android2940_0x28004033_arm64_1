package wv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ qv3.c f417617e;

    public g(GLCardAnimView gLCardAnimView, qv3.c cVar) {
        this.f417617e = cVar;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$1");
        qv3.c cVar = this.f417617e;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        cVar.f340517u = 0;
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView$1");
    }
}
