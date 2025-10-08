package tw4;

import com.tencent.mm.ui.base.MMSlideDelView;

/* loaded from: classes7.dex */
public class y5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSlideDelView f367879d;

    public y5(MMSlideDelView mMSlideDelView) {
        this.f367879d = mMSlideDelView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSlideDelView mMSlideDelView = this.f367879d;
        mMSlideDelView.setPressed(false);
        mMSlideDelView.f185963m.a(mMSlideDelView, mMSlideDelView.f185962i, 0);
        mMSlideDelView.c();
    }
}
