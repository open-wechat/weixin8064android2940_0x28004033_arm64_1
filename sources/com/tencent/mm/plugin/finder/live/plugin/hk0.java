package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class hk0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ mk0 f106894d;

    public hk0(mk0 mk0Var) {
        this.f106894d = mk0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        gl.i4 i4Var = (gl.i4) obj;
        if (i4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "panelGiftSelect: " + i4Var, null);
            mk0 mk0Var = this.f106894d;
            ne2.p pVarU1 = mk0Var.u1();
            String field_rewardProductId = i4Var.field_rewardProductId;
            kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
            pVarU1.getClass();
            if (!pVarU1.f310778r.containsKey(field_rewardProductId)) {
                mk0Var.u1().w().postValue(new me2.a(((z52.h) i4Var).e1(), 10L, 0L));
            } else {
                ViewGroup viewGroup = mk0Var.f3734d;
                tw4.u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.eks));
            }
        }
    }
}
