package s65;

import com.tencent.mm.view.MMPAGView;
import org.libpag.PAGView;

/* loaded from: classes14.dex */
public final class c2 implements PAGView.PAGViewFrameUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f352371a;

    public c2(MMPAGView mMPAGView) {
        this.f352371a = mMPAGView;
    }

    @Override // org.libpag.PAGView.PAGViewFrameUpdateListener
    public final void onAnimationUpdateWithFrameInfo(boolean z16, double d16) {
        MMPAGView mMPAGView = this.f352371a;
        if (mMPAGView.getUseRfx() || !mMPAGView.f200021q) {
            return;
        }
        mMPAGView.f200022r++;
        mMPAGView.f200023s += (int) d16;
    }
}
