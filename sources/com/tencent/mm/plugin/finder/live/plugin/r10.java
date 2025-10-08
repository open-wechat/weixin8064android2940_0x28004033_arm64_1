package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r10 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v10 f108043d;

    public r10(v10 v10Var) {
        this.f108043d = v10Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qb2.dd ddVarV0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v10 v10Var = this.f108043d;
        if (((zd2.v0) v10Var.P0(zd2.v0.class)).W4()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.S, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            s3 s3Var = (s3) v10Var.W0(s3.class);
            if (s3Var != null) {
                Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0);
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) objM).intValue();
                ViewGroup viewGroup = s3Var.f3734d;
                if (iIntValue != 0 && iIntValue != 1) {
                    tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dsn), 0).show();
                } else if ((viewGroup.getContext() instanceof Activity) && (ddVarV0 = s3Var.V0()) != null) {
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    ((qb2.e4) ddVarV0).R((Activity) context);
                }
            }
        } else {
            com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) v10Var.T0(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
            if (w4Var != null) {
                w4Var.S3();
            }
        }
        v10Var.s1();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
