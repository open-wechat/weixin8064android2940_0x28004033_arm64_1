package tl2;

import android.view.View;
import com.tencent.mm.plugin.finder.ui.fragment.FinderAllFeedGridFragment;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class d extends com.tencent.mm.plugin.finder.feed.d {

    /* renamed from: x */
    public final /* synthetic */ View f365443x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderAllFeedGridFragment finderAllFeedGridFragment, View view, MMActivity mMActivity, int i16, int i17) {
        super(mMActivity, finderAllFeedGridFragment, i16, i17, false, 16, null);
        this.f365443x = view;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View v() {
        return this.f365443x;
    }
}
