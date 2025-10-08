package com.tencent.mm.plugin.finder.search;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class d1 implements tw4.s4 {

    /* renamed from: a */
    public final /* synthetic */ FinderFeedSearchUI f118212a;

    /* renamed from: b */
    public final /* synthetic */ BaseFinderFeed f118213b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f118214c;

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f118215d;

    public d1(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f118212a = finderFeedSearchUI;
        this.f118213b = baseFinderFeed;
        this.f118214c = i1Var;
        this.f118215d = s0Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        Object obj;
        tw4.h4 h4Var = menuItem instanceof tw4.h4 ? (tw4.h4) menuItem : null;
        if (h4Var != null) {
            qo4.w1 w1Var = this.f118212a.Y;
            if (w1Var == null) {
                kotlin.jvm.internal.o.o("quickMenuHelper");
                throw null;
            }
            kotlin.jvm.internal.o.f(this.f118215d.f20431e, "getContext(...)");
            BaseFinderFeed feed = this.f118213b;
            kotlin.jvm.internal.o.g(feed, "feed");
            com.tencent.mm.ui.widget.dialog.i1 sheet = this.f118214c;
            kotlin.jvm.internal.o.g(sheet, "sheet");
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).Ia(sheet, h4Var);
            obj = h4Var;
        } else {
            obj = Boolean.FALSE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "getMoreMenuItemLongSelectedListener :" + obj, null);
    }
}
