package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class sj implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f103159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103161f;

    public sj(zk zkVar, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f103159d = zkVar;
        this.f103160e = baseFinderFeed;
        this.f103161f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        kotlin.jvm.internal.o.d(g4Var);
        zk zkVar = this.f103159d;
        zkVar.getClass();
        BaseFinderFeed feed = this.f103160e;
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.ui.widget.dialog.i1 sheet = this.f103161f;
        kotlin.jvm.internal.o.g(sheet, "sheet");
        if (!feed.getFeedObject().checkIsEnableShare(102) || j42.i0.v(feed.getFeedObject().getFeedObject())) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.r7.f97042a.d(zkVar.f105435d, zkVar.f105439h, feed, g4Var, sheet);
    }
}
