package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a8;
import pp2.i9;
import tw4.g4;
import tw4.o4;
import wq4.sw0;
import wq4.wx3;

/* loaded from: classes.dex */
public final class b0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sw0 f96345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96346e;

    public b0(sw0 sw0Var, FinderActivityParticipateUIC finderActivityParticipateUIC) {
        this.f96345d = sw0Var;
        this.f96346e = finderActivityParticipateUIC;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        wx3 wx3Var;
        if (g4Var.z()) {
            m2.j("FinderActivityParticipateUIC", "showParticipatePrepareBottomSheet", null);
            g4Var.a(10012, R.string.f47869ew0);
            boolean z16 = false;
            sw0 sw0Var = this.f96345d;
            if (sw0Var != null && (wx3Var = (wx3) sw0Var.getCustom(30)) != null && wx3Var.getBoolean(0)) {
                z16 = true;
            }
            if (z16) {
                i9 i9Var = (i9) bv4.n0.c(i9.class);
                FinderActivityParticipateUIC finderActivityParticipateUIC = this.f96346e;
                ((a8) i9Var).ya(3, finderActivityParticipateUIC.f96336v, finderActivityParticipateUIC.f96337w, null);
                g4Var.a(10013, R.string.e5h);
            }
        }
    }
}
