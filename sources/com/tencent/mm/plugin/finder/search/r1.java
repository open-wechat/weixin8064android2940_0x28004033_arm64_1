package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class r1 extends s65.o3 {

    /* renamed from: a */
    public boolean f118394a = true;

    /* renamed from: b */
    public final /* synthetic */ FinderFeedSearchUI f118395b;

    public r1(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118395b = finderFeedSearchUI;
    }

    @Override // s65.o3
    public void a(int i16) {
        if (!this.f118394a || i16 <= 0) {
            return;
        }
        FinderFeedSearchUI activity = this.f118395b;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            h42.h hVar = new h42.h(nVarM3);
            RecyclerView recyclerView = activity.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            hVar.onScrollStateChanged(recyclerView, 5);
        }
        this.f118394a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "onLoadMoreBegin", null);
        int i17 = FinderFeedSearchUI.J1;
        FinderFeedSearchUI finderFeedSearchUI = this.f118395b;
        if (finderFeedSearchUI.Y6()) {
            if (finderFeedSearchUI.f118103s != null) {
                zo.p0 p0Var = finderFeedSearchUI.f118108u1;
                if (p0Var != null) {
                    p0Var.e();
                }
                zo.p0 p0Var2 = new zo.p0(finderFeedSearchUI.f118103s, finderFeedSearchUI.f118105t, finderFeedSearchUI.B, finderFeedSearchUI.f118111w, finderFeedSearchUI.a7(), ((jz) d05.z.f207384a.a(finderFeedSearchUI).a(jz.class)).J3(), null, null, null, null, false, 0, 3456, null);
                finderFeedSearchUI.f118108u1 = p0Var2;
                p0Var2.f446440v = finderFeedSearchUI.E;
                ah0.v.S(p0Var2.j(), new i2(finderFeedSearchUI, p0Var2)).m(finderFeedSearchUI);
                finderFeedSearchUI.g7();
                return;
            }
            return;
        }
        String str = finderFeedSearchUI.f118103s;
        if (str != null) {
            if (finderFeedSearchUI.f118107u == 1) {
                finderFeedSearchUI.n7(str, false);
                return;
            }
            if (finderFeedSearchUI.m7(false)) {
                finderFeedSearchUI.g7();
                return;
            }
            int i18 = finderFeedSearchUI.f118109v;
            if (i18 == 1) {
                finderFeedSearchUI.X6(null, false);
                return;
            }
            if (i18 != 0 || finderFeedSearchUI.U != null || !finderFeedSearchUI.I) {
                finderFeedSearchUI.h7();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "onLoadMoreBegin wait for onGetList", null);
                finderFeedSearchUI.f118095J = true;
            }
        }
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "onLoadMoreEnd", null);
    }
}
