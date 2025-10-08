package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class mp extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f102650a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tp f102651b;

    public mp(tp tpVar) {
        this.f102651b = tpVar;
    }

    @Override // s65.o3
    public void a(int i16) {
        if (!this.f102650a || i16 <= 0) {
            return;
        }
        tp tpVar = this.f102651b;
        MMActivity activity = tpVar.f103242d;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            h42.h hVar = new h42.h(nVarM3);
            RecyclerView recyclerView = tpVar.f103246h;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            hVar.onScrollStateChanged(recyclerView, 5);
        }
        this.f102650a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f102651b.f103243e, "onRequestLoadMore", null);
        ((rd5.t0) rd5.t0.f344539d).g(new kp(this.f102651b));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        tp tpVar = this.f102651b;
        com.tencent.mm.sdk.platformtools.m2.j(tpVar.f103243e, "[onLoadMoreEnd] reason=" + reason, null);
        if (!reason.f352593f) {
            RecyclerView recyclerView = tpVar.f103246h;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            if (recyclerView.getChildCount() > 0) {
                RecyclerView recyclerView2 = tpVar.f103246h;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                View childAt = recyclerView2.getChildAt(recyclerView2.getChildCount() - 1);
                RecyclerView recyclerView3 = tpVar.f103246h;
                if (recyclerView3 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.h3 h3VarL0 = recyclerView3.l0(childAt);
                Integer numValueOf = h3VarL0 != null ? Integer.valueOf(h3VarL0.getItemViewType()) : null;
                if (childAt.getHeight() > 0 && ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 8))) {
                    int height = tpVar.getResources().getDisplayMetrics().heightPixels - childAt.getHeight();
                    RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
                    if (refreshLoadMoreLayout == null) {
                        kotlin.jvm.internal.o.o("rlLayout");
                        throw null;
                    }
                    refreshLoadMoreLayout.setExtraOverScrollFooterDx(height / 3);
                    com.tencent.mm.sdk.platformtools.m2.j(tpVar.f103243e, "extraOverScrollFooterDx=" + height, null);
                }
            }
        }
        if (reason.f352596i && reason.f352593f) {
            RecyclerView recyclerView4 = tpVar.f103246h;
            if (recyclerView4 != null) {
                tpVar.e(recyclerView4);
            } else {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
        }
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        if (this.f102651b.f103244f.f100967h) {
            ((rd5.t0) rd5.t0.f344539d).g(new lp(this.f102651b));
        }
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        tp tpVar = this.f102651b;
        if (tpVar.f103244f.f100967h) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        RecyclerView recyclerView = tpVar.f103246h;
        if (recyclerView != null) {
            pp2.qa.K3(qaVar, recyclerView, yc2.u1.f434586f, "1", yc2.w.f434645g, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }
}
