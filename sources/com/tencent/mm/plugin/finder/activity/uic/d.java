package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96373d;

    public d(o oVar) {
        this.f96373d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        sw0 sw0Var;
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$initHeaderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f96373d;
        vr2 vr2Var = (vr2) oVar.f11289d;
        if (vr2Var != null && (sw0Var = (sw0) vr2Var.getCustom(16)) != null) {
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(19);
            if (finderJumpInfo != null) {
                oVar.K3(oVar.getContext(), oVar.T, sw0Var, finderJumpInfo, "feed_jumpicon");
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                oVar.L3(oVar.getContext(), oVar.T, sw0Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$initHeaderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
