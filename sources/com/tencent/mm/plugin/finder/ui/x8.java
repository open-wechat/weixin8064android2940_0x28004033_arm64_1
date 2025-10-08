package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderManagementUI f122239d;

    public x8(FinderManagementUI finderManagementUI) {
        this.f122239d = finderManagementUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderManagementUI finderManagementUI = this.f122239d;
        if (finderManagementUI.f120952w) {
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            AppCompatActivity context = finderManagementUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.assist.j0.ge((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, null, 1, 2, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            AppCompatActivity context2 = finderManagementUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            com.tencent.mm.plugin.finder.assist.j0.Ta((com.tencent.mm.plugin.finder.assist.j0) mVarC2, context2, null, 1, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
