package i52;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderRecommendReasonFragment;
import com.tencent.mm.plugin.finder.feed.wp;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class q0 extends wp {

    /* renamed from: x */
    public final /* synthetic */ View f267107x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(FinderRecommendReasonFragment finderRecommendReasonFragment, View view, MMActivity mMActivity, int i16) {
        super(mMActivity, 2, i16, true, finderRecommendReasonFragment);
        this.f267107x = view;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View v() {
        return this.f267107x;
    }
}
