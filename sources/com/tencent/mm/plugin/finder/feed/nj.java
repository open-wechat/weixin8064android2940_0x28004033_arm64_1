package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes.dex */
public final class nj implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f102710d;

    public nj(zk zkVar) {
        this.f102710d = zkVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        zk zkVar = this.f102710d;
        if (integer == 0) {
            tw4.u7.makeText(zkVar.f105435d, R.string.cwh, 0).show();
            return;
        }
        tw4.u7.makeText(zkVar.f105435d, R.string.cwg, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "finder_feed_open_comment_no_ok " + ret.getInteger(1), null);
    }
}
