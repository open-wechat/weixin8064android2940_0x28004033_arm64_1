package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.nv1;
import wq4.rk4;

/* loaded from: classes3.dex */
public final class y2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f117947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f117948e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f117949f;

    public y2(n3 n3Var, w2 w2Var, int i16) {
        this.f117947d = n3Var;
        this.f117948e = w2Var;
        this.f117949f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rk4 rk4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w2 w2Var = this.f117948e;
        int i16 = this.f117949f;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        n3 n3Var = this.f117947d;
        b4 b4Var = n3Var.f117778h;
        nv1 nv1Var = b4Var.f117646s;
        boolean z16 = (nv1Var == null || (rk4Var = (rk4) nv1Var.getCustom(1)) == null) ? false : rk4Var.getBoolean(2);
        c0Var.f292771d = z16;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(n3Var.f117776f, 1, true);
            i1Var.O1 = true;
            i1Var.f198461i = new i3(n3Var);
            i1Var.f198469q = new j3(c0Var, n3Var, n3Var.f117778h, w2Var, i16);
            i1Var.u();
        } else {
            n3.v(c0Var, n3Var, b4Var, w2Var, i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
