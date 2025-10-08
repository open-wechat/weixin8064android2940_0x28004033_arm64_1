package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class dw implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f106442d;

    public dw(yw ywVar) {
        this.f106442d = ywVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin$initListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yw ywVar = this.f106442d;
        LiveBottomSheetPanel.b(ywVar.H, null, 1, null);
        if (ywVar.f109174p.getLiveRole() == 1) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.A;
            yc2.i3 i3Var = yc2.i3.f433986e;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(3), null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin$initListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
