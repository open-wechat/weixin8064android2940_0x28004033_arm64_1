package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class lt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f107368d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt(bu buVar) {
        super(0);
        this.f107368d = buVar;
    }

    @Override // di5.a
    public Object invoke() {
        String username;
        FinderContact finderContact;
        FinderContact finderContact2;
        StringBuilder sb6 = new StringBuilder("kickMember:");
        bu buVar = this.f107368d;
        th1 th1Var = buVar.f106167y0;
        sb6.append((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername());
        com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, sb6.toString(), null);
        qb2.dd ddVarV0 = buVar.V0();
        if (ddVarV0 != null) {
            th1 th1Var2 = buVar.f106167y0;
            if (th1Var2 == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            ((qb2.e4) ddVarV0).e0(username, true, new jt(buVar));
        }
        return oh5.f0.f319900a;
    }
}
