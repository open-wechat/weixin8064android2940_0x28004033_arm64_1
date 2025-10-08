package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q10 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v10 f107914d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f107915e;

    public q10(v10 v10Var, ViewGroup viewGroup) {
        this.f107914d = v10Var;
        this.f107915e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        q10 q10Var;
        String str;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xc2.e.b(xc2.e.f422337a, "startlive.bottom.lottery", false, false, 6, null);
        v10 v10Var = this.f107914d;
        boolean zW4 = ((zd2.v0) v10Var.P0(zd2.v0.class)).W4();
        ViewGroup viewGroup = this.f107915e;
        if (!zW4) {
            q10Var = this;
            str = "(Landroid/view/View;)V";
            str2 = "onClick";
            str3 = "android/view/View$OnClickListener";
            Context context = viewGroup.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
                Intent intent = new Intent();
                intent.putExtra("KEY_PARAMS_LOTTERY_SOURCE", 1);
                intent.putExtra("KEY_PARAMS_ANCHOR_USERNAME", ((zd2.v0) v10Var.P0(zd2.v0.class)).f444185n);
                ((com.tencent.mm.plugin.finder.assist.j0) naVar).vb(mMActivity, intent, 1002);
            }
        } else {
            if (((qe2.z2) v10Var.P0(qe2.z2.class)).J3() || ((qe2.z2) v10Var.P0(qe2.z2.class)).G3()) {
                tw4.u7.m(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dpv));
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.T, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            String str4 = ((zd2.x0) v10Var.P0(zd2.x0.class)).f444321u;
            long j16 = ((zd2.x0) v10Var.P0(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) v10Var.P0(zd2.x0.class)).f444313m;
            String str5 = ((zd2.v0) v10Var.P0(zd2.v0.class)).f444185n;
            com.tencent.mm.sdk.platformtools.m2.j(v10Var.f108608p, "jumpToCreateLotteryImpl root.context is activity:" + (viewGroup.getContext() instanceof Activity) + ",liveId:" + j16 + ",objectId:" + j17 + ",nonceId:" + str4, null);
            if ((viewGroup.getContext() instanceof Activity) && j16 != 0 && j17 != 0) {
                if (str4.length() > 0) {
                    if (((zd2.v0) v10Var.P0(zd2.v0.class)).Q) {
                        ((yc2.p0) bv4.n0.c(yc2.p0.class)).cb(1);
                    }
                    Context context2 = viewGroup.getContext();
                    kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                    dz0.na naVar2 = (dz0.na) bv4.n0.c(dz0.na.class);
                    Intent intent2 = new Intent();
                    intent2.putExtra("KEY_PARAMS_LOTTERY_SOURCE", 0);
                    intent2.putExtra("KEY_PARAMS_LIVE_ID", j16);
                    intent2.putExtra("KEY_PARAMS_OBJECT_ID", j17);
                    intent2.putExtra("KEY_PARAMS_NONCE_ID", str4);
                    intent2.putExtra("KEY_PARAMS_ANCHOR_USERNAME", str5);
                    ((com.tencent.mm.plugin.finder.assist.j0) naVar2).vb((Activity) context2, intent2, 1002);
                }
            }
            q10Var = this;
            str = "(Landroid/view/View;)V";
            str2 = "onClick";
            str3 = "android/view/View$OnClickListener";
        }
        v10Var.s1();
        ie0.a.h(q10Var, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$4", str3, str2, str);
    }
}
