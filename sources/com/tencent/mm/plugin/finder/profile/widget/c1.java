package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.nv1;
import wq4.rk4;

/* loaded from: classes2.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f117657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f117658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f117659g;

    public c1(s1 s1Var, String str, boolean z16, boolean z17) {
        this.f117656d = s1Var;
        this.f117657e = str;
        this.f117658f = z16;
        this.f117659g = z17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rk4 rk4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleNextLiveNoticeInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f117657e;
        boolean z16 = this.f117658f;
        boolean z17 = this.f117659g;
        s1 s1Var = this.f117656d;
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) s1Var.f117852e.get(str);
        nv1 nv1Var = j2Var != null ? j2Var.C : null;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        boolean z18 = (nv1Var == null || (rk4Var = (rk4) nv1Var.getCustom(1)) == null) ? false : rk4Var.getBoolean(2);
        c0Var.f292771d = z18;
        if (z18) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) s1Var.f117849b, 1, true);
            i1Var.O1 = true;
            i1Var.f198461i = new n1(s1Var);
            i1Var.f198469q = new o1(c0Var, str, s1Var, z16, z17);
            i1Var.u();
        } else {
            s1.m(c0Var, str, s1Var, z16, z17);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleNextLiveNoticeInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
