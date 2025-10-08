package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;

/* loaded from: classes2.dex */
public final class fd implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ld f116769d;

    public fd(ld ldVar) {
        this.f116769d = ldVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        sf2.n1 n1Var = obj instanceof sf2.n1 ? (sf2.n1) obj : null;
        if (n1Var == null) {
            return;
        }
        ld ldVar = this.f116769d;
        ldVar.B3().getDataListJustForAdapter().indexOf(n1Var);
        bv4.m mVarC = bv4.n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        np.a aVar = new np.a(ldVar.getContext());
        byte[] byteArray = n1Var.f355481d.b().toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        np.m.n3((np.m) mVarC, aVar, byteArray, null, 4, null);
    }
}
