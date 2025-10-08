package xm2;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class e2 implements PAGView.PAGViewListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424875a;

    public e2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f424875a = finderFullSeekBarLayout;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationCancel(PAGView pAGView) {
        int i16 = FinderFullSeekBarLayout.E1;
        this.f424875a.z();
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationEnd(PAGView pAGView) {
        FinderFullSeekBarLayout.a(this.f424875a);
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationRepeat(PAGView pAGView) {
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationStart(PAGView pAGView) {
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationUpdate(PAGView pAGView) {
    }
}
