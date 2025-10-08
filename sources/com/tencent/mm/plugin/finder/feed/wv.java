package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class wv implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yx f105163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f105164b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105165c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105167e;

    public wv(yx yxVar, int i16, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f105163a = yxVar;
        this.f105164b = i16;
        this.f105165c = baseFinderFeed;
        this.f105166d = i1Var;
        this.f105167e = s0Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        Object obj;
        tw4.h4 h4Var = menuItem instanceof tw4.h4 ? (tw4.h4) menuItem : null;
        yx yxVar = this.f105163a;
        if (h4Var != null) {
            qo4.w1 quickMenuHelper = yxVar.f105326r;
            kotlin.jvm.internal.o.f(this.f105167e.f20431e, "getContext(...)");
            kotlin.jvm.internal.o.g(quickMenuHelper, "quickMenuHelper");
            BaseFinderFeed feed = this.f105165c;
            kotlin.jvm.internal.o.g(feed, "feed");
            com.tencent.mm.ui.widget.dialog.i1 sheet = this.f105166d;
            kotlin.jvm.internal.o.g(sheet, "sheet");
            ((com.tencent.mm.pluginsdk.forward.m) quickMenuHelper).Ia(sheet, h4Var);
            obj = h4Var;
        } else {
            obj = Boolean.FALSE;
        }
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "getMoreMenuItemLongSelectedListener :" + obj + ' ' + this.f105164b, null);
    }
}
