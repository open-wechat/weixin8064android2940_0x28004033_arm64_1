package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.ui.anim.content.AnimSizeRelativeLayout;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f114825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimSizeRelativeLayout f114826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m5 f114827f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114828g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f114829h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ug2.j0 f114830i;

    public j5(RelativeLayout relativeLayout, AnimSizeRelativeLayout animSizeRelativeLayout, m5 m5Var, c75.s0 s0Var, TextView textView, ug2.j0 j0Var) {
        this.f114825d = relativeLayout;
        this.f114826e = animSizeRelativeLayout;
        this.f114827f = m5Var;
        this.f114828g = s0Var;
        this.f114829h = textView;
        this.f114830i = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        iw4.l sizeAnimController;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$expandClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RelativeLayout expandView = this.f114825d;
        if (expandView.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "The content has been expanded", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$expandClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_NEARBY_FOLLOW_TAB_EXPAND_BOOLEAN_SYNC, Boolean.TRUE);
        AnimSizeRelativeLayout animSizeRelativeLayout = this.f114826e;
        if (animSizeRelativeLayout != null && (sizeAnimController = animSizeRelativeLayout.getSizeAnimController()) != null) {
            sizeAnimController.f274850c = true;
        }
        c75.s0 s0Var = this.f114828g;
        m5 m5Var = this.f114827f;
        m5.n(m5Var, s0Var, 1);
        TextView titleContentView = this.f114829h;
        kotlin.jvm.internal.o.f(titleContentView, "$titleContentView");
        kotlin.jvm.internal.o.f(expandView, "$expandView");
        m5Var.r(titleContentView, expandView, this.f114830i, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$expandClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
