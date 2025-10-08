package s65;

import com.tencent.mm.view.MMPAGView;
import org.libpag.PAGView;

/* loaded from: classes14.dex */
public final class y1 implements PAGView.PAGViewListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f352718a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f352719b;

    public y1(v1 v1Var, MMPAGView mMPAGView) {
        this.f352718a = v1Var;
        this.f352719b = mMPAGView;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationCancel(PAGView pAGView) {
        this.f352718a.a(this.f352719b);
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationEnd(PAGView pAGView) {
        this.f352718a.c(this.f352719b);
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationRepeat(PAGView pAGView) {
        this.f352718a.e(this.f352719b);
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationStart(PAGView pAGView) {
        this.f352718a.b(this.f352719b);
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationUpdate(PAGView pAGView) {
        this.f352718a.d(this.f352719b);
    }
}
