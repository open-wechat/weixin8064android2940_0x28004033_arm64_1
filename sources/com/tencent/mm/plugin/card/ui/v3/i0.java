package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.qr;
import wq4.t43;
import wq4.yr;
import wq4.zr;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ CouponCardListUI f89951d;

    /* renamed from: e */
    public final /* synthetic */ boolean f89952e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(CouponCardListUI couponCardListUI, boolean z16) {
        super(1);
        this.f89951d = couponCardListUI;
        this.f89952e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        CouponCardListUI couponCardListUI = this.f89951d;
        if (fVar != null) {
            m2.j(couponCardListUI.f89874m, "errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                t43 t43Var = (t43) fVar.f66523d;
                if (t43Var != null) {
                    m2.j(couponCardListUI.f89874m, "retcode: " + t43Var.f410456d + ", retmsg: " + t43Var.f410457e, null);
                    if (t43Var.f410456d == 0) {
                        couponCardListUI.f89882u = t43Var.f410458f;
                        couponCardListUI.f89883v = t43Var.f410459g >= 1;
                        couponCardListUI.f89885x = true;
                        zr zrVar = t43Var.f410465p;
                        couponCardListUI.D = zrVar;
                        if (zrVar != null) {
                            int i16 = t43Var.f410463n;
                            LinkedList card_sort_info = zrVar.f416345d;
                            if (i16 == 1) {
                                kotlin.jvm.internal.o.f(card_sort_info, "card_sort_info");
                                Iterator it = card_sort_info.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    if (((yr) next).f415437d == t43Var.f410464o) {
                                        break;
                                    }
                                }
                                yr yrVar = (yr) next;
                                if (yrVar != null) {
                                    couponCardListUI.F = yrVar.f415437d;
                                    String sort_wording = yrVar.f415439f;
                                    kotlin.jvm.internal.o.f(sort_wording, "sort_wording");
                                    couponCardListUI.E = sort_wording;
                                    couponCardListUI.f89884w = yrVar.f415438e;
                                }
                            } else if (couponCardListUI.F == 0) {
                                yr yrVar2 = (yr) card_sort_info.getFirst();
                                couponCardListUI.F = yrVar2.f415437d;
                                String sort_wording2 = yrVar2.f415439f;
                                kotlin.jvm.internal.o.f(sort_wording2, "sort_wording");
                                couponCardListUI.E = sort_wording2;
                                couponCardListUI.f89884w = yrVar2.f415438e;
                            }
                        }
                        couponCardListUI.Q6();
                        qr qrVar = t43Var.f410461i;
                        couponCardListUI.B = qrVar;
                        couponCardListUI.C = t43Var.f410462m;
                        if (qrVar != null) {
                            couponCardListUI.removeAllOptionMenu();
                            couponCardListUI.addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new s0(couponCardListUI, qrVar));
                        }
                        if (this.f89952e) {
                            couponCardListUI.f89881t.clear();
                        }
                        couponCardListUI.R6(t43Var);
                    } else {
                        um1.a0.r(couponCardListUI.getContext(), t43Var.f410457e);
                        couponCardListUI.F = couponCardListUI.G;
                    }
                }
                if (couponCardListUI.K) {
                    couponCardListUI.K = false;
                }
            } else {
                um1.a0.q(couponCardListUI.getContext(), "");
                couponCardListUI.F = couponCardListUI.G;
            }
            couponCardListUI.Q6();
        }
        couponCardListUI.H = false;
        RefreshLoadMoreLayout refreshLoadMoreLayout = couponCardListUI.f89876o;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.N(0);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mRefreshLayout");
        throw null;
    }
}
