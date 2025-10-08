package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class xj implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk f105220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105221b;

    public xj(zk zkVar, BaseFinderFeed baseFinderFeed) {
        this.f105220a = zkVar;
        this.f105221b = baseFinderFeed;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity mMActivity = this.f105220a.f105435d;
        kotlin.jvm.internal.o.d(view);
        kotlin.jvm.internal.o.d(menuItem);
        v4Var.U(mMActivity, view, i16, menuItem, this.f105221b);
    }
}
