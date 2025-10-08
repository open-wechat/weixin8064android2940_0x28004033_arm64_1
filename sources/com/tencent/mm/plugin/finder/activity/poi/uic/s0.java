package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;
import wq4.zg2;

/* loaded from: classes2.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96277d;

    public s0(u0 u0Var) {
        this.f96277d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updateTransmitBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f96277d;
        if (u0Var.f96292t == null) {
            u7.makeText(u0Var.getActivity(), R.string.f3u, 0).show();
        } else {
            if (u0Var.U == null) {
                zg2 zg2Var = (zg2) u0Var.f11289d;
                u0Var.U = new p22.m(zg2Var != null ? zg2Var.getInteger(8) : 0, u0Var.getActivity(), r0.f96276d);
            }
            p22.m mVar = u0Var.U;
            if (mVar != null) {
                mVar.s();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updateTransmitBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
