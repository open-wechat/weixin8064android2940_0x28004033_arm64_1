package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveInfiniteLoopView;

/* loaded from: classes3.dex */
public final class g9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveInfiniteLoopView f430718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f430719e;

    public g9(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView, int i16) {
        this.f430718d = finderLiveInfiniteLoopView;
        this.f430719e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = this.f430718d;
        ViewGroup.LayoutParams layoutParams = finderLiveInfiniteLoopView.getLayoutParams();
        layoutParams.height = this.f430719e;
        finderLiveInfiniteLoopView.setLayoutParams(layoutParams);
        finderLiveInfiniteLoopView.g();
        finderLiveInfiniteLoopView.setCanScroll(true);
    }
}
