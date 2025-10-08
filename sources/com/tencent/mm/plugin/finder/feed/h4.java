package com.tencent.mm.plugin.finder.feed;

import wq4.n92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class h4 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.xa f101019d;

    public h4(pp2.xa xaVar) {
        this.f101019d = xaVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        n92 req = (n92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        pp2.xa xaVar = this.f101019d;
        if (xaVar != null) {
            xaVar.i5(req, ret);
        }
    }
}
