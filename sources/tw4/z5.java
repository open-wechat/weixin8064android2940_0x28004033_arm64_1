package tw4;

import com.tencent.mm.ui.base.MMSlideDelView;

/* loaded from: classes7.dex */
public class z5 extends g6 implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMSlideDelView f367886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(MMSlideDelView mMSlideDelView, x5 x5Var) {
        super(mMSlideDelView, null);
        this.f367886f = mMSlideDelView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSlideDelView mMSlideDelView = this.f367637e;
        if (mMSlideDelView.hasWindowFocus() && mMSlideDelView.getWindowAttachCount() == this.f367636d) {
            MMSlideDelView mMSlideDelView2 = this.f367886f;
            if (mMSlideDelView2.f185961h) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSlideDelView", "is long press", null);
            if (mMSlideDelView2.getParent() != null) {
                mMSlideDelView2.f185972v = true;
                mMSlideDelView2.performLongClick();
            }
        }
    }
}
