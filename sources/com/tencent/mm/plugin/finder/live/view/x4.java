package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f110375d;

    /* renamed from: e */
    public final /* synthetic */ Context f110376e;

    public x4(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView, Context context) {
        this.f110375d = finderLiveCameraOptMakeupSubDetailsView;
        this.f110376e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f110375d;
        di5.a onRequestCheckIsDefault = finderLiveCameraOptMakeupSubDetailsView.getOnRequestCheckIsDefault();
        boolean z16 = false;
        if (onRequestCheckIsDefault != null && ((Boolean) onRequestCheckIsDefault.invoke()).booleanValue()) {
            z16 = true;
        }
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Context context = this.f110376e;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.j(context.getString(R.string.dty));
        r1Var.n(context.getString(R.string.du2));
        r1Var.g(context.getString(R.string.fkk));
        r1Var.c(v4.f110326a, new w4(finderLiveCameraOptMakeupSubDetailsView, context));
        r1Var.p(true);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
