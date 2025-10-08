package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import gl.dd;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f110504d;

    /* renamed from: e */
    public final /* synthetic */ s3 f110505e;

    public b4(d4 d4Var, s3 s3Var) {
        this.f110504d = d4Var;
        this.f110505e = s3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$setExpand$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d4 d4Var = this.f110504d;
        WxRecyclerView wxRecyclerView = d4Var.f110577g;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("mentionRv");
            throw null;
        }
        wxRecyclerView.setHasFixedSize(false);
        WxRecyclerView wxRecyclerView2 = d4Var.f110577g;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("mentionRv");
            throw null;
        }
        int iT0 = wxRecyclerView2.t0(this.f110505e.itemView);
        Integer numValueOf = Integer.valueOf(iT0);
        int iIntValue = numValueOf.intValue();
        if (!(iIntValue >= 0 && iIntValue < d4Var.f110582o.size())) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue2 = numValueOf.intValue();
            d4Var.G3("3", (dd) d4Var.f110582o.get(iIntValue2));
            d4.C3(d4Var, iIntValue2);
            d4Var.f110582o.remove(iIntValue2);
            d4Var.f110583p.remove(iIntValue2);
            d4Var.E3().notifyItemRemoved(iIntValue2);
            d4Var.D3();
            d4Var.F3();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String str = "get pos = " + iT0 + ", is not in 0 until " + d4Var.f110582o.size() + ", return";
            com.tencent.mm.sdk.platformtools.m2.j(d4Var.f110574d, str, null);
            if (md2.j4.f304079a.E()) {
                tw4.u7.makeText(d4Var.getActivity(), str, 0).show();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$setExpand$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
