package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.ur1;

/* loaded from: classes.dex */
public final class ks implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ur1 f112352d;

    /* renamed from: e */
    public final /* synthetic */ zs f112353e;

    public ks(ur1 ur1Var, zs zsVar) {
        this.f112352d = ur1Var;
        this.f112353e = zsVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePrizePanel$refreshLotteryItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ur1 ur1Var = this.f112352d;
        int integer = ur1Var.getInteger(7);
        zs zsVar = this.f112353e;
        if (integer == 1) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = zsVar.I;
            aj0.b bVar = aj0.b.f3764h3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_LOTTERY_CARD_SHOW_STATUS", true);
            k0Var.statusChange(bVar, bundle);
            d0.h(zsVar, false, 1, null);
        } else if (zsVar.Y()) {
            Context context = zsVar.f111497e;
            tw4.u7.m(context, context.getResources().getString(R.string.dpv));
        } else {
            kotlinx.coroutines.x0 x0Var = zsVar.E;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new ss(ur1Var, zsVar, null), 3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrizePanel$refreshLotteryItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
