package s65;

import com.tencent.mm.view.MMPAGView;
import org.libpag.PAGView;

/* loaded from: classes14.dex */
public final class d2 implements PAGView.PAGViewListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f352385a;

    public d2(MMPAGView mMPAGView) {
        this.f352385a = mMPAGView;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationCancel(PAGView pAGView) {
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationEnd(PAGView pAGView) {
        int i16;
        MMPAGView mMPAGView = this.f352385a;
        if (mMPAGView.getUseRfx() || (i16 = mMPAGView.f200022r) == 0) {
            return;
        }
        k2.f352543a.a(pAGView, mMPAGView.f200023s, i16);
        mMPAGView.f200022r = 0;
        mMPAGView.f200023s = 0.0d;
        mMPAGView.f200025u = 0;
        mMPAGView.f200026v = 0.0d;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationRepeat(PAGView pAGView) {
        int i16;
        MMPAGView mMPAGView = this.f352385a;
        if (mMPAGView.getUseRfx() || (i16 = mMPAGView.f200022r) == 0) {
            return;
        }
        k2.f352543a.a(pAGView, mMPAGView.f200023s, i16);
        mMPAGView.f200022r = 0;
        mMPAGView.f200023s = 0.0d;
        mMPAGView.f200025u = 0;
        mMPAGView.f200026v = 0.0d;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationStart(PAGView pAGView) {
        MMPAGView mMPAGView = this.f352385a;
        if (mMPAGView.getUseRfx()) {
            return;
        }
        mMPAGView.f200021q = true;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationUpdate(PAGView pAGView) {
    }
}
