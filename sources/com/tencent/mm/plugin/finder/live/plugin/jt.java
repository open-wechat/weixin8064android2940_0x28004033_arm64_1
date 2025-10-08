package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.k92;
import wq4.ns0;
import wq4.th1;

/* loaded from: classes3.dex */
public final class jt implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f107107d;

    public jt(bu buVar) {
        this.f107107d = buVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        FinderContact finderContact;
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        bu buVar = this.f107107d;
        if (integer != 0) {
            tw4.u7.makeText(buVar.R0().getContext(), buVar.B.getString(R.string.e7h), 0).show();
            com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, "kicked member failed:" + ret.getInteger(1), null);
            return;
        }
        aj0.c.e(buVar.f106151q, aj0.b.X1, null, 2, null);
        tw4.u7.makeText(buVar.R0().getContext(), buVar.B.getString(R.string.e7g), 0).show();
        StringBuilder sb6 = new StringBuilder("kicked member succ");
        th1 th1Var = buVar.f106167y0;
        sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername());
        com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, sb6.toString(), null);
    }
}
