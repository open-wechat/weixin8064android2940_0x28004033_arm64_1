package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class mi extends FinderSelfHistoryContract.PlayHistoryViewCallback {
    public final /* synthetic */ View B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi(FinderSelfHistoryContentFragment finderSelfHistoryContentFragment, View view, int i16, MMActivity mMActivity, int i17) {
        super(i16, mMActivity, finderSelfHistoryContentFragment, 0, i17, false, 32, null);
        this.B = view;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract.PlayHistoryViewCallback, com.tencent.mm.plugin.finder.feed.j1
    public View v() {
        return this.B;
    }
}
