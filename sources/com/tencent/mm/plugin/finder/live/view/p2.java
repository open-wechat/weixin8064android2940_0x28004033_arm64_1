package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f110204d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsView f110205e;

    public p2(Context context, FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView) {
        this.f110204d = context;
        this.f110205e = finderLiveCameraOptBeautyPowerfulDetailsView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f110204d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.j(context.getString(R.string.dty));
        r1Var.n(context.getString(R.string.du2));
        r1Var.g(context.getString(R.string.dtz));
        r1Var.c(n2.f110143a, new o2(this.f110205e, context));
        r1Var.p(true);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
