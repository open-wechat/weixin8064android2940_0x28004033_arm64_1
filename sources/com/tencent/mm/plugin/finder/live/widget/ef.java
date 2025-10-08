package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ef implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f111681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f111682e;

    public ef(jf jfVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f111681d = jfVar;
        this.f111682e = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansJoinWidget$showWecoinNotEnoughDialog$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = jf.f112184z;
        this.f111681d.c(2);
        this.f111682e.t();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansJoinWidget$showWecoinNotEnoughDialog$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
