package s65;

import android.content.Context;
import com.tencent.mm.view.MediaBanner;
import com.tencent.mm.view.RecyclerHorizontalViewPager;

/* loaded from: classes9.dex */
public final class t2 extends RecyclerHorizontalViewPager {

    /* renamed from: b2 */
    public final /* synthetic */ MediaBanner f352636b2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(MediaBanner mediaBanner, Context context) {
        super(context);
        this.f352636b2 = mediaBanner;
        kotlin.jvm.internal.o.d(context);
    }

    @Override // com.tencent.mm.view.RecyclerHorizontalViewPager
    public void f1(int i16, boolean z16, boolean z17) {
        super.f1(i16, z16, z17);
        MediaBanner mediaBanner = this.f352636b2;
        mediaBanner.setFocusPosition(i16);
        mediaBanner.getIndicator().setCurrentIndex(i16);
        mediaBanner.getPageChangeCallback();
    }
}
