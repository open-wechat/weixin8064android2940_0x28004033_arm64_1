package tl2;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.m7;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class i extends m7 {

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ View f365450x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderFavFeedFragment finderFavFeedFragment, View view, MMActivity mMActivity, int i16, int i17) {
        super(mMActivity, finderFavFeedFragment, i16, i17, false, 16, null);
        this.f365450x = view;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View v() {
        return this.f365450x;
    }
}
