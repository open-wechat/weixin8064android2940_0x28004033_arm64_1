package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAnchorDataPanelView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveInfiniteLoopView;

/* loaded from: classes3.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ l9 f430811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(l9 l9Var) {
        super(2);
        this.f430811d = l9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        l9 l9Var = this.f430811d;
        if (zBooleanValue) {
            FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = (FinderLiveInfiniteLoopView) l9Var.F3(R.id.teh);
            if (finderLiveInfiniteLoopView != null) {
                finderLiveInfiniteLoopView.h();
                finderLiveInfiniteLoopView.setCanScroll(false);
                ViewGroup.LayoutParams layoutParams = finderLiveInfiniteLoopView.getLayoutParams();
                layoutParams.height = iIntValue;
                finderLiveInfiniteLoopView.setLayoutParams(layoutParams);
            }
        } else {
            FinderLiveInfiniteLoopView finderLiveInfiniteLoopView2 = (FinderLiveInfiniteLoopView) l9Var.F3(R.id.teh);
            if (finderLiveInfiniteLoopView2 != null && (finderLiveAnchorDataPanelView = l9Var.f431174o) != null) {
                finderLiveAnchorDataPanelView.post(new g9(finderLiveInfiniteLoopView2, iIntValue));
            }
        }
        return oh5.f0.f319900a;
    }
}
