package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class vj implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk f105044a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105045b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105046c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105047d;

    public vj(zk zkVar, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f105044a = zkVar;
        this.f105045b = baseFinderFeed;
        this.f105046c = i1Var;
        this.f105047d = s0Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        Object obj;
        tw4.h4 h4Var = menuItem instanceof tw4.h4 ? (tw4.h4) menuItem : null;
        if (h4Var != null) {
            qo4.w1 quickMenuHelper = this.f105044a.f105439h;
            kotlin.jvm.internal.o.f(this.f105047d.f20431e, "getContext(...)");
            kotlin.jvm.internal.o.g(quickMenuHelper, "quickMenuHelper");
            BaseFinderFeed feed = this.f105045b;
            kotlin.jvm.internal.o.g(feed, "feed");
            com.tencent.mm.ui.widget.dialog.i1 sheet = this.f105046c;
            kotlin.jvm.internal.o.g(sheet, "sheet");
            ((com.tencent.mm.pluginsdk.forward.m) quickMenuHelper).Ia(sheet, h4Var);
            obj = h4Var;
        } else {
            obj = Boolean.FALSE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "getMoreMenuItemLongSelectedListener :" + obj, null);
    }
}
