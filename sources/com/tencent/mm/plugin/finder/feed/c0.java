package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class c0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f100566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f100568f;

    public c0(l0 l0Var, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f100566d = l0Var;
        this.f100567e = baseFinderFeed;
        this.f100568f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        kotlin.jvm.internal.o.d(g4Var);
        l0 l0Var = this.f100566d;
        l0Var.getClass();
        BaseFinderFeed feed = this.f100567e;
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.ui.widget.dialog.i1 sheet = this.f100568f;
        kotlin.jvm.internal.o.g(sheet, "sheet");
        if (!feed.getFeedObject().checkIsEnableShare(102) || j42.i0.v(feed.getFeedObject().getFeedObject())) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.r7.f97042a.d(l0Var.f101370d, l0Var.f101377n, feed, g4Var, sheet);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        yc2.r1 r1Var = yc2.r1.f434449q;
        MMActivity activity = l0Var.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((f12.a1) qaVar).lb(r1Var, feed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
    }
}
