package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class a0 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f100364d;

    public a0(l0 l0Var) {
        this.f100364d = l0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        l0 l0Var = this.f100364d;
        if (integer == 0) {
            tw4.u7.makeText(l0Var.f101370d, R.string.cv6, 0).show();
            return;
        }
        tw4.u7.makeText(l0Var.f101370d, R.string.cv5, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j(l0Var.s(), "finder_feed_close_comment_ok " + ret.getInteger(1), null);
    }
}
