package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFinderMsgUI f122267d;

    public y5(FinderFinderMsgUI finderFinderMsgUI) {
        this.f122267d = finderFinderMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderFinderMsgUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        AppCompatActivity context = this.f122267d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Cd(context, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderFinderMsgUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
