package wq3;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import pw3.d0;
import pw3.p;
import rq3.o;
import s65.v1;

/* loaded from: classes4.dex */
public final class a implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f394301d;

    public a(d dVar) {
        this.f394301d = dVar;
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$mPAGViewUpdateListener$1");
        StringBuilder sb6 = new StringBuilder("PagView onAnimationStart, pagType=");
        SnsMethodCalculate.markStartTimeMs("access$getMPlayingPagFileType$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        d dVar = this.f394301d;
        int i16 = dVar.f394308e;
        SnsMethodCalculate.markEndTimeMs("access$getMPlayingPagFileType$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        sb6.append(i16);
        m2.j("PagAnimScene", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$getMAnimListener$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        Animator.AnimatorListener animatorListener = dVar.f394307d;
        SnsMethodCalculate.markEndTimeMs("access$getMAnimListener$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        if (animatorListener != null) {
            animatorListener.onAnimationStart(ValueAnimator.ofInt(0, 0));
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$mPAGViewUpdateListener$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$mPAGViewUpdateListener$1");
        StringBuilder sb6 = new StringBuilder("PagView onAnimationEnd, pagType=");
        SnsMethodCalculate.markStartTimeMs("access$getMPlayingPagFileType$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        d dVar = this.f394301d;
        int i16 = dVar.f394308e;
        SnsMethodCalculate.markEndTimeMs("access$getMPlayingPagFileType$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        sb6.append(i16);
        m2.j("PagAnimScene", sb6.toString(), null);
        try {
            MMPAGView mMPAGViewC = d.c(dVar);
            if (mMPAGViewC != null) {
                mMPAGViewC.i(this);
            }
            MMPAGView mMPAGViewC2 = d.c(dVar);
            if (mMPAGViewC2 != null) {
                SnsMethodCalculate.markStartTimeMs("access$getMPagUpdateListener$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                b bVar = dVar.f394314k;
                SnsMethodCalculate.markEndTimeMs("access$getMPagUpdateListener$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
                mMPAGViewC2.j(bVar);
            }
            MMPAGView mMPAGViewC3 = d.c(dVar);
            if (mMPAGViewC3 != null) {
                mMPAGViewC3.n();
            }
        } catch (Exception e16) {
            p.c("PagAnimScene pag stop", e16);
            m2.e("PagAnimScene", "PagView onAnimationEnd exp=" + e16, null);
        }
        SnsMethodCalculate.markStartTimeMs("access$idKeyReport", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        dVar.f(27);
        SnsMethodCalculate.markEndTimeMs("access$idKeyReport", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("getMFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        int i17 = dVar.f394313j;
        SnsMethodCalculate.markEndTimeMs("getMFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("access$getMPlayingPagFileType$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        int i18 = dVar.f394308e;
        SnsMethodCalculate.markEndTimeMs("access$getMPlayingPagFileType$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("access$savePagFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("savePagFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        String str = "ad_fullscreen_pag_frame_rate_" + i18;
        o.g(str, String.valueOf(i17));
        m2.j("PagAnimScene", "savePagFrameRate, frameRate=" + i17 + ", pagType=" + i18 + ", key=" + str + ", snsId=" + dVar.f394309f, null);
        d0.b("ad_pag_theme_anim_frame_rate", "", i18, i17, dVar.f394309f);
        if (i18 != 1) {
            if (i18 == 2) {
                if (i17 >= 30) {
                    dVar.f(30);
                } else {
                    dVar.f(31);
                }
            }
        } else if (i17 >= 30) {
            dVar.f(28);
        } else {
            dVar.f(29);
        }
        SnsMethodCalculate.markEndTimeMs("savePagFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markEndTimeMs("access$savePagFrameRate", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markStartTimeMs("access$getMAnimListener$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        Animator.AnimatorListener animatorListener = dVar.f394307d;
        SnsMethodCalculate.markEndTimeMs("access$getMAnimListener$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(ValueAnimator.ofInt(0, 0));
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene$mPAGViewUpdateListener$1");
    }
}
