package com.tencent.mm.plugin.finder.live.widget;

import wq4.l92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class k0 implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ n0 f112248d;

    public k0(n0 n0Var) {
        this.f112248d = n0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        l92 req = (l92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j(this.f112248d.f112555h, "[doBlockOpLog] retcode = " + ret.getInteger(1), null);
    }
}
