package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class y2 implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ h3 f117500d;

    public y2(h3 h3Var) {
        this.f117500d = h3Var;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        if (!(j5Var instanceof sf2.k0)) {
            return true;
        }
        StringBuilder sb6 = new StringBuilder("onItemClick position:");
        sb6.append(i16);
        sb6.append("} ");
        sf2.k0 k0Var = (sf2.k0) j5Var;
        sb6.append(k0Var.f355439d.field_objectType);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileDraftUIC", sb6.toString(), null);
        h3 h3Var2 = this.f117500d;
        o55.r rVar = h3Var2.f116851p;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("popupMenu");
            throw null;
        }
        rVar.a();
        AppCompatActivity activity = h3Var2.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        g4.P3((g4) c1VarA, "draftdelete", 0, ah0.v.t(k0Var.f355439d.field_localId), 0, null, 24, null);
        o55.r rVar2 = h3Var2.f116851p;
        if (rVar2 != null) {
            rVar2.h(view, new e3(h3Var2), new f3(k0Var, h3Var2), HardTouchableLayout.f199991q, HardTouchableLayout.f199992r);
            return true;
        }
        kotlin.jvm.internal.o.o("popupMenu");
        throw null;
    }
}
