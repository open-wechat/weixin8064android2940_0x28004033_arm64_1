package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class wn implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f105152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105153f;

    public wn(BaseFinderFeed baseFinderFeed, gp gpVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f105151d = baseFinderFeed;
        this.f105152e = gpVar;
        this.f105153f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        BaseFinderFeed baseFinderFeed = this.f105151d;
        if (!baseFinderFeed.getFeedObject().checkIsEnableShare(102) || j42.i0.v(baseFinderFeed.getFeedObject().getFeedObject())) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        gp gpVar = this.f105152e;
        MMActivity mMActivity = gpVar.f100963d;
        qo4.w1 w1Var = gpVar.A;
        BaseFinderFeed baseFinderFeed2 = this.f105151d;
        kotlin.jvm.internal.o.d(g4Var);
        r7Var.d(mMActivity, w1Var, baseFinderFeed2, g4Var, this.f105153f);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        yc2.r1 r1Var = yc2.r1.f434449q;
        MMActivity activity = gpVar.f100963d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((f12.a1) qaVar).lb(r1Var, baseFinderFeed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
    }
}
