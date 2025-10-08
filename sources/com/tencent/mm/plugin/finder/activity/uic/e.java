package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96376d;

    public e(o oVar) {
        this.f96376d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$initHeaderView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f96376d;
        Activity context = oVar.getContext();
        long j16 = oVar.T;
        vr2 vr2Var = (vr2) oVar.f11289d;
        oh5.f0 f0Var = null;
        sw0 sw0Var = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        oVar.getClass();
        if (sw0Var != null) {
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(15);
            if (finderJumpInfo != null) {
                oVar.K3(context, j16, sw0Var, finderJumpInfo, "feed_jumpicon");
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                oVar.L3(context, j16, sw0Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$initHeaderView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
