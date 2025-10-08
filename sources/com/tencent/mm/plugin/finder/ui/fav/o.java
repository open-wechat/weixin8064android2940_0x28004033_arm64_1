package com.tencent.mm.plugin.finder.ui.fav;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.c2;
import c75.s0;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.z9;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.al2;

/* loaded from: classes2.dex */
public class o extends a {

    /* renamed from: g, reason: collision with root package name */
    public final z9 f121511g = new z9();

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f121512h = oh5.h.a(new h(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f121513i = oh5.h.a(new l(this));

    /* renamed from: m, reason: collision with root package name */
    public final int f121514m = 1;

    /* renamed from: n, reason: collision with root package name */
    public final int f121515n = 1;

    public BaseFinderFeedLoader J(al2 al2Var) {
        FinderGlobalFavLoader finderGlobalFavLoader = new FinderGlobalFavLoader(al2Var, false);
        finderGlobalFavLoader.f121457e = new i(this, finderGlobalFavLoader);
        return finderGlobalFavLoader;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public boolean f() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void k(c2 adapter, View view, int i16, s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("FinderGlobalFavPresenter", "[onItemLongClick] position = " + i16, null);
        o55.r rVar = new o55.r(view.getContext(), view);
        rVar.C = true;
        rVar.f316751y = new m(this, view);
        rVar.f316750x = new n(this, view, i16);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int iT = iArr[0];
        if ((i16 + 1) % 2 == 0) {
            iT += t(view);
        }
        rVar.n((iT + view.getWidth()) / 2, iArr[1]);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void n() {
        BaseFeedLoader.requestInit$default(x(), false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void o() {
        BaseFeedLoader.requestLoadMore$default(x(), false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void r() {
        x().requestRefresh();
    }

    public int t(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return view.getWidth();
    }

    public String v(int i16, long j16) {
        return "FavSourceId" + j16;
    }

    public final BaseFinderFeedLoader x() {
        return (BaseFinderFeedLoader) ((oh5.n) this.f121513i).getValue();
    }
}
