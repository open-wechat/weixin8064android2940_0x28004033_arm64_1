package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.k92;
import wq4.ns0;
import wq4.th1;

/* loaded from: classes.dex */
public final class iw implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f107030d;

    public iw(yw ywVar) {
        this.f107030d = ywVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        FinderContact finderContact;
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        yw ywVar = this.f107030d;
        if (integer != 0) {
            tw4.u7.makeText(ywVar.R0().getContext(), ywVar.A.getString(R.string.e7h), 0).show();
            com.tencent.mm.sdk.platformtools.m2.j(ywVar.f109176q, "kicked member failed:" + ret.getInteger(1), null);
            return;
        }
        aj0.c.e(ywVar.f109174p, aj0.b.X1, null, 2, null);
        tw4.u7.makeText(ywVar.R0().getContext(), ywVar.A.getString(R.string.e7g), 0).show();
        StringBuilder sb6 = new StringBuilder("kicked member succ");
        th1 th1Var = ywVar.V;
        sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername());
        com.tencent.mm.sdk.platformtools.m2.j(ywVar.f109176q, sb6.toString(), null);
    }
}
