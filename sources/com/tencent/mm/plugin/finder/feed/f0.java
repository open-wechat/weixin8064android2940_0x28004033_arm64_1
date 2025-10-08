package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class f0 implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f100829a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100830b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f100831c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100832d;

    public f0(l0 l0Var, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f100829a = l0Var;
        this.f100830b = baseFinderFeed;
        this.f100831c = i1Var;
        this.f100832d = s0Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        Object obj;
        tw4.h4 h4Var = menuItem instanceof tw4.h4 ? (tw4.h4) menuItem : null;
        l0 l0Var = this.f100829a;
        if (h4Var != null) {
            qo4.w1 quickMenuHelper = l0Var.f101377n;
            kotlin.jvm.internal.o.f(this.f100832d.f20431e, "getContext(...)");
            kotlin.jvm.internal.o.g(quickMenuHelper, "quickMenuHelper");
            BaseFinderFeed feed = this.f100830b;
            kotlin.jvm.internal.o.g(feed, "feed");
            com.tencent.mm.ui.widget.dialog.i1 sheet = this.f100831c;
            kotlin.jvm.internal.o.g(sheet, "sheet");
            ((com.tencent.mm.pluginsdk.forward.m) quickMenuHelper).Ia(sheet, h4Var);
            obj = h4Var;
        } else {
            obj = Boolean.FALSE;
        }
        com.tencent.mm.sdk.platformtools.m2.j(l0Var.s(), "getMoreMenuItemLongSelectedListener :" + obj, null);
    }
}
