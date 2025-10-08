package sz0;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.friend.ui.RecommendFriendUI;

/* loaded from: classes8.dex */
public class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendFriendUI f359763d;

    public o0(RecommendFriendUI recommendFriendUI) {
        this.f359763d = recommendFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RecommendFriendUI recommendFriendUI = this.f359763d;
        int length = recommendFriendUI.f68931f.a().length;
        tw4.e1.t(recommendFriendUI.getContext(), recommendFriendUI.getContext().getResources().getQuantityString(R.plurals.f45655s, length, Integer.valueOf(length)), recommendFriendUI.getString(R.string.f46545yv), new m0(this), new n0(this));
        return true;
    }
}
