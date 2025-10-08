package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderNewManagementUI f104893d;

    public xe(FinderNewManagementUI finderNewManagementUI) {
        this.f104893d = finderNewManagementUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderNewManagementUI finderNewManagementUI = this.f104893d;
        if (finderNewManagementUI.f103688y) {
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            AppCompatActivity context = finderNewManagementUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.assist.j0.ge((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, null, 1, 2, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            AppCompatActivity context2 = finderNewManagementUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            com.tencent.mm.plugin.finder.assist.j0.Ta((com.tencent.mm.plugin.finder.assist.j0) mVarC2, context2, null, 1, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
