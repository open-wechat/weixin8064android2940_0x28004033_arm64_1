package com.tencent.mm.plugin.finder.profile.uic;

import wq4.ln0;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(lb lbVar) {
        super(1);
        this.f116811d = lbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ln0 resp = (ln0) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        rj.l lVar = n2.f117144s;
        lb lbVar = this.f116811d;
        j2 j2Var = (j2) lVar.get(lbVar.getUsername());
        if (j2Var == null) {
            String username = lbVar.getUsername();
            j2 j2Var2 = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
            j2Var2.f116978u = resp;
            lVar.put(username, j2Var2);
        } else {
            j2Var.f116978u = resp;
        }
        com.tencent.mm.plugin.finder.profile.widget.d2 d2Var = lbVar.f117087z1;
        if (d2Var == null) {
            kotlin.jvm.internal.o.o("memberWidget");
            throw null;
        }
        d2Var.b(lbVar.getUsername());
        lbVar.c4();
        d05.u uVar = d05.u.f207372a;
        ((bf) uVar.c(lbVar.getActivity()).a(bf.class)).B3(lbVar.getProfileContact());
        lbVar.s4();
        boolean zIsSelfFlag = ((n2) uVar.b(lbVar.getContext()).a(n2.class)).isSelfFlag();
        lbVar.X3().post(new e8(((n2) uVar.b(lbVar.getContext()).a(n2.class)).isSelf(), zIsSelfFlag, lbVar));
        return oh5.f0.f319900a;
    }
}
