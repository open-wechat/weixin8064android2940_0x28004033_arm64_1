package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425249d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425249d;
        Object parent = finderFullSeekBarLayout.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = (FinderFeedNewSeekBarLayout) ((View) parent).findViewById(R.id.f41407qk3);
        if (finderFeedNewSeekBarLayout == null) {
            return null;
        }
        finderFeedNewSeekBarLayout.setFullSeekBarLayout(finderFullSeekBarLayout);
        return finderFeedNewSeekBarLayout;
    }
}
