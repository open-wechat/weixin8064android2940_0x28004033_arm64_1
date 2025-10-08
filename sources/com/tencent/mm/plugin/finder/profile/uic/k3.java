package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import com.google.android.gms.common.Scopes;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(g4 g4Var) {
        super(1);
        this.f117016d = g4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", nt0.w1.s());
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 22);
        g4 g4Var = this.f117016d;
        oq4.l.j(g4Var.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.Mc((fk2.f3) mVarC, g4Var.getActivity(), 13L, 5L, false, 0, 0, null, 120, null);
        return oh5.f0.f319900a;
    }
}
