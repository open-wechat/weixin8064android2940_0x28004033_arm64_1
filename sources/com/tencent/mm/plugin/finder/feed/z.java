package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class z implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f105349d;

    public z(l0 l0Var) {
        this.f105349d = l0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        l0 l0Var = this.f105349d;
        if (integer == 0) {
            tw4.u7.makeText(l0Var.f101370d, R.string.cwh, 0).show();
            return;
        }
        tw4.u7.makeText(l0Var.f101370d, R.string.cwg, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j(l0Var.s(), "finder_feed_open_comment_no_ok " + ret.getInteger(1), null);
    }
}
