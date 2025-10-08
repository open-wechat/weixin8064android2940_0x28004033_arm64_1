package c92;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.libpag.PAGFile;

/* loaded from: classes14.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KtvRenderLayoutView f21030d;

    /* renamed from: e */
    public final /* synthetic */ int f21031e;

    /* renamed from: f */
    public final /* synthetic */ int f21032f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(KtvRenderLayoutView ktvRenderLayoutView, int i16, int i17) {
        super(0);
        this.f21030d = ktvRenderLayoutView;
        this.f21031e = i16;
        this.f21032f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        int i16;
        KtvRenderLayoutView ktvRenderLayoutView = this.f21030d;
        float f16 = ktvRenderLayoutView.B;
        MMPAGView mMPAGView = ktvRenderLayoutView.f105801q;
        ImageView imageView = ktvRenderLayoutView.f105802r;
        int i17 = this.f21032f;
        float f17 = ktvRenderLayoutView.A;
        if (i17 == 0) {
            z16 = false;
            i16 = 2;
        } else {
            int i18 = ktvRenderLayoutView.f105799o;
            int i19 = i17 - i18;
            MMPAGView mMPAGView2 = ktvRenderLayoutView.f105803s;
            boolean z17 = ktvRenderLayoutView.f105800p;
            if (i19 > 4000) {
                if (ktvRenderLayoutView.f105805u != 0) {
                    if (z17) {
                        RfxPagFile rfxPagFileLoad = ktvRenderLayoutView.f105808x;
                        if (rfxPagFileLoad == null) {
                            rfxPagFileLoad = RfxPagFile.Load(ktvRenderLayoutView.getContext().getResources().getAssets(), "finder_live_ktv_before_count_down.pag");
                            ktvRenderLayoutView.f105808x = rfxPagFileLoad;
                        }
                        mMPAGView2.setComposition(rfxPagFileLoad);
                    } else {
                        PAGFile pAGFileLoad = ktvRenderLayoutView.f105806v;
                        if (pAGFileLoad == null) {
                            pAGFileLoad = PAGFile.Load(ktvRenderLayoutView.getContext().getResources().getAssets(), "finder_live_ktv_before_count_down.pag");
                            ktvRenderLayoutView.f105806v = pAGFileLoad;
                        }
                        mMPAGView2.setComposition(pAGFileLoad);
                    }
                    mMPAGView2.setProgress(0.0d);
                    mMPAGView2.setRepeatCount(-1);
                    mMPAGView2.g();
                    mMPAGView2.setVisibility(0);
                }
                ktvRenderLayoutView.f105805u = 0;
            } else if (i17 > i18) {
                if (ktvRenderLayoutView.f105805u != 1) {
                    if (z17) {
                        RfxPagFile rfxPagFileLoad2 = ktvRenderLayoutView.f105809y;
                        if (rfxPagFileLoad2 == null) {
                            rfxPagFileLoad2 = RfxPagFile.Load(ktvRenderLayoutView.getContext().getResources().getAssets(), "finder_live_ktv_counting_down.pag");
                            ktvRenderLayoutView.f105809y = rfxPagFileLoad2;
                        }
                        mMPAGView2.setComposition(rfxPagFileLoad2);
                    } else {
                        PAGFile pAGFileLoad2 = ktvRenderLayoutView.f105807w;
                        if (pAGFileLoad2 == null) {
                            pAGFileLoad2 = PAGFile.Load(ktvRenderLayoutView.getContext().getResources().getAssets(), "finder_live_ktv_counting_down.pag");
                            ktvRenderLayoutView.f105807w = pAGFileLoad2;
                        }
                        mMPAGView2.setComposition(pAGFileLoad2);
                    }
                    mMPAGView2.setProgress(0.0d);
                    mMPAGView2.setRepeatCount(1);
                    mMPAGView2.g();
                    mMPAGView2.setVisibility(0);
                }
                ktvRenderLayoutView.f105805u = 1;
            } else {
                if (ktvRenderLayoutView.f105805u != 2) {
                    float f18 = f16 - (f17 / 2);
                    imageView.setTranslationY(f18);
                    mMPAGView.setTranslationY(f18);
                }
                if (mMPAGView2.f()) {
                    mMPAGView2.n();
                }
                mMPAGView2.setVisibility(8);
                i16 = 2;
                ktvRenderLayoutView.f105805u = 2;
                z16 = true;
            }
            z16 = false;
            i16 = 2;
        }
        if (z16) {
            imageView.setVisibility(0);
            mMPAGView.setVisibility(0);
            float f19 = ((((f17 - (i16 * f16)) * (1 - (this.f21031e / 100.0f))) + f16) + f16) - f17;
            ValueAnimator valueAnimator = ktvRenderLayoutView.f105804t;
            if (!valueAnimator.isStarted()) {
                float translationY = mMPAGView.getTranslationY();
                if (!(translationY == f19)) {
                    long jAbs = (long) ((Math.abs(mMPAGView.getTranslationY() - f19) / f17) * 200);
                    if (jAbs < 16) {
                        imageView.setTranslationY(f19);
                        mMPAGView.setTranslationY(f19);
                    } else {
                        valueAnimator.setDuration(jAbs);
                        valueAnimator.removeAllUpdateListeners();
                        valueAnimator.addUpdateListener(new e(translationY, f19, ktvRenderLayoutView));
                        valueAnimator.start();
                    }
                }
            }
        } else {
            imageView.setVisibility(8);
            mMPAGView.setVisibility(8);
        }
        ktvRenderLayoutView.D = true;
        return f0.f319900a;
    }
}
