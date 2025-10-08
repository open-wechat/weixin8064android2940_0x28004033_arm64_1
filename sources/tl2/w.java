package tl2;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.jd;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class w extends jd {

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ View f365474x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderLikeFeedGridFragment finderLikeFeedGridFragment, View view, MMActivity mMActivity, int i16, int i17) {
        super(mMActivity, finderLikeFeedGridFragment, i16, i17, false, 16, null);
        this.f365474x = view;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View v() {
        return this.f365474x;
    }
}
