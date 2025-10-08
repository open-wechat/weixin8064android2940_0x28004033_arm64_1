package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.x8;
import fk2.k2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f114220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f114221e;

    public j(s0 s0Var, k kVar) {
        this.f114220d = s0Var;
        this.f114221e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/convert/MemberPostEntryConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.b().j());
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        k2 k2Var = k2.f230402a;
        k2Var.S(string, null);
        s0 s0Var = this.f114220d;
        k2Var.V(k2Var.i(s0Var.f20431e, 29, false));
        j0 j0Var = (j0) n0.c(j0.class);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Af(context, new Intent(), this.f114221e.f114222e, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/convert/MemberPostEntryConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
