package com.tencent.mm.plugin.finder.convert;

import wq4.ns0;
import wq4.ta2;

/* loaded from: classes.dex */
public final class a6 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f97348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97349e;

    public a6(String str, c75.s0 s0Var) {
        this.f97348d = str;
        this.f97349e = s0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCommentHintConvert", "modInteractCallback, ret " + ret.getInteger(1), null);
        if (ret.getInteger(1) != 0) {
            ah0.v.V(new z5(this.f97349e));
            return;
        }
        k12.b bVar = k12.b.f285577e;
        q12.c cVar = new q12.c(this.f97348d);
        if (req.getInteger(27) != 0) {
            cVar.D0().set(48, Integer.valueOf(req.getInteger(27)));
        } else if (req.getInteger(28) != 0) {
            cVar.D0().set(49, Integer.valueOf(req.getInteger(28)));
        } else {
            cVar.D0().set(40, Integer.valueOf(req.getInteger(23)));
        }
        bVar.P2(cVar, q12.j.f332234p);
    }
}
