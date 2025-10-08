package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.er;
import wq4.j33;

/* loaded from: classes4.dex */
public final class h0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ CouponCardListUI f89945a;

    public h0(CouponCardListUI couponCardListUI) {
        this.f89945a = couponCardListUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        CouponCardListUI couponCardListUI = this.f89945a;
        m2.j(couponCardListUI.f89874m, "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            j33 j33Var = (j33) fVar.f66523d;
            m2.j(couponCardListUI.f89874m, "retCode: %s, refresh: %s", Integer.valueOf(j33Var.f402066d), Integer.valueOf(j33Var.f402069g));
            if (j33Var.f402066d != 0) {
                um1.a0.r(couponCardListUI.getContext(), j33Var.f402067e);
            } else if (j33Var.f402069g == 1) {
                couponCardListUI.P6(true);
            } else {
                int size = j33Var.f402068f.f398423p.size();
                ArrayList arrayList = couponCardListUI.f89881t;
                if (size == 0) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        int i16 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            int i17 = i16 + 1;
                            if (kotlin.jvm.internal.o.b(((w) it.next()).a().f398414d, j33Var.f402068f.f398414d)) {
                                arrayList.remove(i16);
                                WxRecyclerAdapter wxRecyclerAdapter = couponCardListUI.f89880s;
                                if (wxRecyclerAdapter == null) {
                                    kotlin.jvm.internal.o.o("mCouponCardListAdapter");
                                    throw null;
                                }
                                wxRecyclerAdapter.notifyDataSetChanged();
                            } else {
                                i16 = i17;
                            }
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    Iterator it5 = arrayList.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        int i19 = i18 + 1;
                        w wVar = (w) it5.next();
                        if (kotlin.jvm.internal.o.b(wVar.a().f398414d, j33Var.f402068f.f398414d)) {
                            er card_pkg_mch_info = j33Var.f402068f;
                            kotlin.jvm.internal.o.f(card_pkg_mch_info, "card_pkg_mch_info");
                            wVar.f90010d = card_pkg_mch_info;
                            if (couponCardListUI.F <= 0 || couponCardListUI.D == null) {
                                WxRecyclerAdapter wxRecyclerAdapter2 = couponCardListUI.f89880s;
                                if (wxRecyclerAdapter2 == null) {
                                    kotlin.jvm.internal.o.o("mCouponCardListAdapter");
                                    throw null;
                                }
                                wxRecyclerAdapter2.notifyItemChanged(i18);
                            } else {
                                WxRecyclerAdapter wxRecyclerAdapter3 = couponCardListUI.f89880s;
                                if (wxRecyclerAdapter3 == null) {
                                    kotlin.jvm.internal.o.o("mCouponCardListAdapter");
                                    throw null;
                                }
                                wxRecyclerAdapter3.notifyItemChanged(i19);
                            }
                        } else {
                            i18 = i19;
                        }
                    }
                }
            }
        } else {
            um1.a0.q(couponCardListUI.getContext(), "");
        }
        couponCardListUI.f89886y = false;
        return oh5.f0.f319900a;
    }
}
