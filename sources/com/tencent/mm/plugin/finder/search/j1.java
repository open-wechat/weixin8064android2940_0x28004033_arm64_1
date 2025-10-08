package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.R;
import pp2.xa;
import tw4.u7;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes.dex */
public final class j1 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118290d;

    public j1(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118290d = finderFeedSearchUI;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        FinderFeedSearchUI finderFeedSearchUI = this.f118290d;
        if (integer == 0) {
            u7.makeText(finderFeedSearchUI.getContext(), R.string.cwh, 0).show();
            return;
        }
        u7.makeText(finderFeedSearchUI.getContext(), R.string.cwg, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "finder_feed_open_comment_no_ok " + ret.getInteger(1), null);
    }
}
