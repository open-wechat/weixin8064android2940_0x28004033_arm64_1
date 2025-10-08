package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110438d;

    /* renamed from: e */
    public final /* synthetic */ Context f110439e;

    public z2(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, Context context) {
        this.f110438d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        this.f110439e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110438d;
        di5.a onRequestCheckIsDefault = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getOnRequestCheckIsDefault();
        boolean z16 = false;
        if (onRequestCheckIsDefault != null && ((Boolean) onRequestCheckIsDefault.invoke()).booleanValue()) {
            z16 = true;
        }
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Context context = this.f110439e;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.j(context.getString(R.string.dty));
        r1Var.n(context.getString(R.string.du2));
        r1Var.g(context.getString(R.string.fkj));
        r1Var.c(x2.f110373a, new y2(finderLiveCameraOptBeautyPowerfulDetailsViewV2, context));
        r1Var.p(true);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
