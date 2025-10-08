package tw4;

import com.tencent.mm.ui.base.MMOverScrollView;
import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes4.dex */
public final class b5 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMOverScrollView f367582a;

    public b5(MMOverScrollView mMOverScrollView) {
        this.f367582a = mMOverScrollView;
    }

    public int c() {
        return this.f367582a.getScrollY();
    }

    public void d(int i16) {
        this.f367582a.scrollBy(0, i16);
    }

    public void e(int i16, int i17) {
        MMOverScrollView mMOverScrollView = this.f367582a;
        mMOverScrollView.f185908p = false;
        if (i17 < 0) {
            mMOverScrollView.f185902g.startScroll(0, c(), 0, i16, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE);
        } else {
            mMOverScrollView.f185902g.startScroll(0, c(), 0, i16, i17);
        }
        mMOverScrollView.f185909q = true;
        mMOverScrollView.postInvalidate();
    }
}
