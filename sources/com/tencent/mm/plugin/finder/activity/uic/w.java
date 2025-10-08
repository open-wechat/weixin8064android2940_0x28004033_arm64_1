package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import tw4.o4;
import wq4.hm6;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class w implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sw0 f96473e;

    public w(FinderActivityParticipateUIC finderActivityParticipateUIC, sw0 sw0Var) {
        this.f96472d = finderActivityParticipateUIC;
        this.f96473e = sw0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            if (!this.f96472d.L3()) {
                m2.j("FinderActivityParticipateUIC", "showParticipateBottomSheet: no maas", null);
                g4Var.a(1001, R.string.f46378u4);
                g4Var.a(1002, R.string.f46386uc);
                return;
            }
            sw0 sw0Var = this.f96473e;
            hm6 hm6Var = sw0Var != null ? (hm6) sw0Var.getCustom(26) : null;
            int integer = hm6Var != null ? hm6Var.getInteger(3) : 0;
            m2.j("FinderActivityParticipateUIC", "showParticipateBottomSheet: maas entryBit: " + integer, null);
            if ((integer & 1) > 0) {
                m2.j("FinderActivityParticipateUIC", "showParticipateBottomSheet: maas camera enable", null);
                g4Var.a(1001, R.string.f46378u4);
            }
            if ((integer & 2) > 0) {
                m2.j("FinderActivityParticipateUIC", "showParticipateBottomSheet: maas album enable", null);
                g4Var.a(1002, R.string.f46386uc);
            }
            g4Var.a(1031, R.string.f9t);
        }
    }
}
