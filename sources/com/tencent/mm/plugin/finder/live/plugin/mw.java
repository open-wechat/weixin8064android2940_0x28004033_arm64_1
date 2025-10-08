package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.dz1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class mw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dz1 f107478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(dz1 dz1Var) {
        super(1);
        this.f107478d = dz1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        FinderContact finderContact2;
        dz1 local = (dz1) obj;
        kotlin.jvm.internal.o.g(local, "local");
        th1 th1Var = (th1) local.getCustom(0);
        String username = null;
        String username2 = (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername();
        th1 th1Var2 = (th1) this.f107478d.getCustom(0);
        if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null) {
            username = finderContact.getUsername();
        }
        return Boolean.valueOf(kotlin.jvm.internal.o.b(username2, username));
    }
}
