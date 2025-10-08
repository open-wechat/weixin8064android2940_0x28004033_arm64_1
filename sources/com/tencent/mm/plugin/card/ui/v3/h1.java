package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.h93;
import wq4.yr;
import wq4.zr;

/* loaded from: classes4.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f89947e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(VipCardListUI vipCardListUI, boolean z16) {
        super(1);
        this.f89946d = vipCardListUI;
        this.f89947e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        VipCardListUI vipCardListUI = this.f89946d;
        if (fVar != null) {
            m2.j(vipCardListUI.f89889m, "errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                h93 h93Var = (h93) fVar.f66523d;
                if (h93Var != null) {
                    m2.j(vipCardListUI.f89889m, "retcode: " + h93Var.f400628d + ", retmsg: " + h93Var.f400629e, null);
                    if (h93Var.f400628d == 0) {
                        vipCardListUI.f89900x = h93Var.f400630f;
                        vipCardListUI.f89902z = h93Var.f400631g >= 1;
                        vipCardListUI.A = true;
                        zr zrVar = h93Var.f400633i;
                        vipCardListUI.F = zrVar;
                        if (zrVar != null) {
                            int i16 = h93Var.f400634m;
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
                                    if (((yr) next).f415437d == h93Var.f400635n) {
                                        break;
                                    }
                                }
                                yr yrVar = (yr) next;
                                if (yrVar != null) {
                                    vipCardListUI.L = yrVar.f415437d;
                                    String sort_wording = yrVar.f415439f;
                                    kotlin.jvm.internal.o.f(sort_wording, "sort_wording");
                                    vipCardListUI.K = sort_wording;
                                    vipCardListUI.f89901y = yrVar.f415438e;
                                }
                            } else if (vipCardListUI.L == 0) {
                                yr yrVar2 = (yr) card_sort_info.getFirst();
                                vipCardListUI.L = yrVar2.f415437d;
                                String sort_wording2 = yrVar2.f415439f;
                                kotlin.jvm.internal.o.f(sort_wording2, "sort_wording");
                                vipCardListUI.K = sort_wording2;
                                vipCardListUI.f89901y = yrVar2.f415438e;
                            }
                        }
                        vipCardListUI.D = h93Var.f400636o;
                        vipCardListUI.f89888J = h93Var.f400641t;
                        vipCardListUI.E = h93Var.f400637p;
                        vipCardListUI.G = h93Var.f400638q;
                        vipCardListUI.H = h93Var.f400640s;
                        vipCardListUI.I = h93Var.f400639r;
                        vipCardListUI.S6();
                        if (this.f89947e) {
                            vipCardListUI.f89899w.clear();
                        }
                        vipCardListUI.U6(h93Var);
                    } else {
                        um1.a0.r(vipCardListUI.getContext(), h93Var.f400629e);
                        vipCardListUI.L = vipCardListUI.M;
                    }
                }
                if (vipCardListUI.R) {
                    vipCardListUI.R = false;
                }
            } else {
                um1.a0.q(vipCardListUI.getContext(), "");
                vipCardListUI.L = vipCardListUI.M;
            }
            vipCardListUI.T6();
        }
        vipCardListUI.N = false;
        RefreshLoadMoreLayout refreshLoadMoreLayout = vipCardListUI.f89891o;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.N(0);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mRefreshLayout");
        throw null;
    }
}
