package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class z9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110450d;

    public z9(FinderLiveProductRecordView finderLiveProductRecordView) {
        this.f110450d = finderLiveProductRecordView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        zd2.y6 y6Var;
        zk2 zk2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordView$recordLaunchView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h0 h0Var = (yc2.h0) mVarC;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.c6 c6Var = (zd2.c6) ncVar.i(zd2.c6.class);
        yc2.h0.dd(h0Var, 4, (c6Var == null || (zk2Var = c6Var.D) == null) ? 0 : zk2Var.getInteger(1), 0L, 0, 12, null);
        zd2.d5 d5Var = (zd2.d5) ncVar.i(zd2.d5.class);
        FinderLiveProductRecordView finderLiveProductRecordView = this.f110450d;
        if (d5Var == null || (y6Var = d5Var.f443725g) == null) {
            zd2.y6 y6Var2 = finderLiveProductRecordView.f109705h;
            if (y6Var2 != null) {
                FinderLiveProductRecordView.c(finderLiveProductRecordView, 105, y6Var2, new y9(y6Var2, finderLiveProductRecordView));
            }
        } else {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(finderLiveProductRecordView.getContext());
            r1Var.g(finderLiveProductRecordView.getContext().getString(R.string.e6y));
            r1Var.a(true);
            r1Var.b(new x9(y6Var, finderLiveProductRecordView));
            r1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordView$recordLaunchView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
