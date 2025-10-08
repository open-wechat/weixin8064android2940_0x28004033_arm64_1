package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class rj implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f103071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103073f;

    public rj(zk zkVar, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, int i16) {
        this.f103071d = zkVar;
        this.f103072e = baseFinderFeed;
        this.f103073f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        g42.d dVarR;
        kotlin.jvm.internal.o.d(g4Var);
        zk zkVar = this.f103071d;
        zkVar.getClass();
        BaseFinderFeed feed = this.f103072e;
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.ui.widget.dialog.i1 sheet = this.f103073f;
        kotlin.jvm.internal.o.g(sheet, "sheet");
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        com.tencent.mm.plugin.finder.assist.h4 h4VarM = com.tencent.mm.plugin.finder.assist.v4.M(v4Var, zkVar.f105435d, feed, 0, null, null, 28, null);
        if (feed.getFeedObject().isNativeDramaFeedNotFree()) {
            v4Var.p(zkVar.f105435d, h4VarM, g4Var, feed, zkVar.f105438g);
            return;
        }
        MMActivity mMActivity = zkVar.f105435d;
        v4Var.B(mMActivity, g4Var, feed, h4VarM);
        v4Var.C(mMActivity, g4Var, feed, h4VarM);
        v4Var.k(mMActivity, g4Var, feed);
        v4Var.h(mMActivity, g4Var, feed, h4VarM);
        v4Var.m(mMActivity, g4Var, feed);
        v4Var.A(mMActivity, g4Var, feed);
        v4Var.D(mMActivity, g4Var, feed);
        v4Var.v(mMActivity, g4Var, feed);
        v4Var.u(mMActivity, feed, g4Var);
        v4Var.F(mMActivity, feed, g4Var);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ca(feed.getItemId(), zkVar.f105438g);
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, feed.getItemId()));
        }
        fk2.n3.f230498a.a(g4Var);
    }
}
