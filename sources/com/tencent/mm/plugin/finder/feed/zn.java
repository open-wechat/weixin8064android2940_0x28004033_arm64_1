package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class zn implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp f105458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105459b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105460c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105461d;

    public zn(gp gpVar, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f105458a = gpVar;
        this.f105459b = baseFinderFeed;
        this.f105460c = i1Var;
        this.f105461d = s0Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        Object obj;
        tw4.h4 h4Var = menuItem instanceof tw4.h4 ? (tw4.h4) menuItem : null;
        gp gpVar = this.f105458a;
        if (h4Var != null) {
            qo4.w1 quickMenuHelper = gpVar.A;
            kotlin.jvm.internal.o.f(this.f105461d.f20431e, "getContext(...)");
            kotlin.jvm.internal.o.g(quickMenuHelper, "quickMenuHelper");
            BaseFinderFeed feed = this.f105459b;
            kotlin.jvm.internal.o.g(feed, "feed");
            com.tencent.mm.ui.widget.dialog.i1 sheet = this.f105460c;
            kotlin.jvm.internal.o.g(sheet, "sheet");
            ((com.tencent.mm.pluginsdk.forward.m) quickMenuHelper).Ia(sheet, h4Var);
            obj = h4Var;
        } else {
            obj = Boolean.FALSE;
        }
        com.tencent.mm.sdk.platformtools.m2.j(gpVar.f100974r, "getMoreMenuItemLongSelectedListener :" + obj, null);
    }
}
