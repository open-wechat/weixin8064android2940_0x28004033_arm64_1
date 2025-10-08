package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import wq4.di1;

/* loaded from: classes.dex */
public final class y7 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveAnchorSettingUI f104926a;

    /* renamed from: b */
    public final /* synthetic */ di1 f104927b;

    public y7(FinderLiveAnchorSettingUI finderLiveAnchorSettingUI, di1 di1Var) {
        this.f104926a = finderLiveAnchorSettingUI;
        this.f104927b = di1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
            AppCompatActivity context = this.f104926a.getContext();
            MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
            if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
                string = "";
            }
            String str = string;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            yc2.r1 r1Var = yc2.r1.f434423e;
            z3Var.a(str, "", strC, "person_page_ext_entrance", "{\"entrance_id\":\"" + this.f104927b.getInteger(2) + "\"}");
        }
    }
}
