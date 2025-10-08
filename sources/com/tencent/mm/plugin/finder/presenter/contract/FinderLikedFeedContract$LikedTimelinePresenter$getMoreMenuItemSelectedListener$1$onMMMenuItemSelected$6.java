package com.tencent.mm.plugin.finder.presenter.contract;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import dz0.d2;
import dz0.pa;
import fk2.n3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import tw4.h4;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "userName", "Loh5/f0;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1$onMMMenuItemSelected$6 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedContract.LikedTimelinePresenter f115772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MenuItem f115773e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f115774f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f115775g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedContract$LikedTimelinePresenter$getMoreMenuItemSelectedListener$1$onMMMenuItemSelected$6(FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter, MenuItem menuItem, BaseFinderFeed baseFinderFeed, int i16) {
        super(1);
        this.f115772d = likedTimelinePresenter;
        this.f115773e = menuItem;
        this.f115774f = baseFinderFeed;
        this.f115775g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String userName = (String) obj;
        o.g(userName, "userName");
        pa paVar = (pa) n0.c(pa.class);
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115772d;
        MMActivity mMActivity = likedTimelinePresenter.f115726d;
        h4 h4Var = (h4) this.f115773e;
        BaseFinderFeed baseFinderFeed = this.f115774f;
        ((d2) paVar).Jc(mMActivity, userName, h4Var, baseFinderFeed.getFeedObject(), null);
        n3.f230498a.e(likedTimelinePresenter.f115726d, userName, baseFinderFeed.getItemId(), this.f115775g);
        return f0.f319900a;
    }
}
