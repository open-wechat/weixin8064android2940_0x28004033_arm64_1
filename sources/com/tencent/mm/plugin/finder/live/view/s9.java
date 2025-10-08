package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class s9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f110277d;

    public s9(FinderLiveProductRecordView finderLiveProductRecordView) {
        this.f110277d = finderLiveProductRecordView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        zk2 zk2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordView$recordFinishView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h0 h0Var = (yc2.h0) mVarC;
        zd2.c6 c6Var = (zd2.c6) qb2.nc.f334681a.i(zd2.c6.class);
        yc2.h0.dd(h0Var, 6, (c6Var == null || (zk2Var = c6Var.D) == null) ? 0 : zk2Var.getInteger(1), 0L, 0, 12, null);
        FinderLiveProductRecordView finderLiveProductRecordView = this.f110277d;
        Context context = finderLiveProductRecordView.f109703f;
        if (context == null) {
            kotlin.jvm.internal.o.o("mContext");
            throw null;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(finderLiveProductRecordView.getContext().getString(R.string.e6q));
        r1Var.a(true);
        r1Var.m(R.string.e6p);
        r1Var.k(finderLiveProductRecordView.getContext().getResources().getColor(R.color.f36137vo));
        r1Var.j(finderLiveProductRecordView.getContext().getString(R.string.e6o));
        r1Var.b(new r9(finderLiveProductRecordView));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordView$recordFinishView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
