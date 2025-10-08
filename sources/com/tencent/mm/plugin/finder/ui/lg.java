package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class lg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f121788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f121789e;

    public lg(di5.a aVar, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f121788d = aVar;
        this.f121789e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI$showConfirmDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f121788d.invoke();
        this.f121789e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI$showConfirmDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
