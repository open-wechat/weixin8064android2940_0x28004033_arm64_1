package com.tencent.mm.plugin.fts.ui.widget;

import android.view.Menu;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.fts.ui.FTSBaseMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.tools.v2;

/* loaded from: classes9.dex */
public final class u0 extends k7 {

    /* renamed from: r */
    public final AppCompatActivity f129981r;

    /* renamed from: s */
    public boolean f129982s;

    /* renamed from: t */
    public boolean f129983t;

    /* renamed from: u */
    public t0 f129984u;

    public u0(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f129981r = activity;
    }

    @Override // com.tencent.mm.ui.tools.k7
    public boolean h() {
        return this.f129982s;
    }

    @Override // com.tencent.mm.ui.tools.k7
    public void j(FragmentActivity fragmentActivity, Menu menu) {
        if (fragmentActivity == null) {
            m2.s("MicroMsg.FTS.FTSVoiceSearchViewHelper", "on add search menu, activity is null", null);
            return;
        }
        if (this.f197215h == null) {
            if (this.f129983t) {
                this.f197215h = new n(fragmentActivity);
                d05.z zVar = d05.z.f207384a;
                if (!(fragmentActivity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) fragmentActivity).a(ns2.g.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                v2 v2Var = this.f197215h;
                kotlin.jvm.internal.o.e(v2Var, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.widget.FTSActionBarAISearchView");
                n nVar = (n) v2Var;
                m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[ftsaisearch] setSearchView " + nVar, null);
                ((ns2.g) c1VarA).f314031e = nVar;
            } else {
                this.f197215h = new FTSActionBarSearchView(fragmentActivity);
            }
        }
        super.j(fragmentActivity, menu);
    }

    @Override // com.tencent.mm.ui.tools.k7
    public void p() {
        t0 t0Var = this.f129984u;
        if (t0Var != null) {
            FTSBaseMainUI fTSBaseMainUI = ((com.tencent.mm.plugin.fts.ui.h0) t0Var).f129760a;
            fTSBaseMainUI.getStateCenter().v(new os2.f(fTSBaseMainUI.f129586w1));
        }
    }

    @Override // com.tencent.mm.ui.tools.k7
    public void r(String str) {
        s(str, false);
    }

    public final void s(String str, boolean z16) {
        try {
            super.r(str);
            v2 v2Var = this.f197215h;
            if (v2Var == null || !(v2Var instanceof n)) {
                return;
            }
            ((n) v2Var).getViewMode().f129978b.f314034h = z16;
        } catch (Exception e16) {
            m2.e("MicroMsg.FTS.FTSVoiceSearchViewHelper", "setSearchContent exception: " + e16.getMessage(), null);
        }
    }
}
