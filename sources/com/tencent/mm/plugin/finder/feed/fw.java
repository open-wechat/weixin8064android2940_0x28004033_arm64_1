package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class fw implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yx f100906a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100907b;

    public fw(yx yxVar, BaseFinderFeed baseFinderFeed) {
        this.f100906a = yxVar;
        this.f100907b = baseFinderFeed;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity mMActivity = this.f100906a.f105314g;
        kotlin.jvm.internal.o.d(view);
        kotlin.jvm.internal.o.d(menuItem);
        v4Var.U(mMActivity, view, i16, menuItem, this.f100907b);
    }
}
