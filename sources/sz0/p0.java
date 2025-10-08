package sz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.RecommendFriendUI;

/* loaded from: classes8.dex */
public class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendFriendUI f359765d;

    public p0(RecommendFriendUI recommendFriendUI) {
        this.f359765d = recommendFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = RecommendFriendUI.f68929q;
        RecommendFriendUI recommendFriendUI = this.f359765d;
        if (recommendFriendUI.f68936n != 0) {
            recommendFriendUI.finish();
            return true;
        }
        if (recommendFriendUI.f68937o || recommendFriendUI.f68938p) {
            recommendFriendUI.finish();
            return true;
        }
        recommendFriendUI.K6();
        return true;
    }
}
