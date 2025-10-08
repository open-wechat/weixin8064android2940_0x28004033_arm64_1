package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class r1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f153201d;

    public r1(g2 g2Var) {
        this.f153201d = g2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        Object objM311constructorimpl;
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$adapterContentLayout$3");
        g2 g2Var = this.f153201d;
        try {
            Result.Companion companion = Result.INSTANCE;
            SnsMethodCalculate.markStartTimeMs("access$getMRoot$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            frameLayout = g2Var.f153095t;
            SnsMethodCalculate.markEndTimeMs("access$getMRoot$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("mRoot");
            throw null;
        }
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        TextView textViewL = g2.L(g2Var);
        if (textViewL == null) {
            kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
            throw null;
        }
        int width = textViewL.getWidth();
        TextView textViewN = g2.N(g2Var);
        if (textViewN == null) {
            kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
            throw null;
        }
        if (width == textViewN.getWidth()) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$adapterContentLayout$3");
            return true;
        }
        TextView textViewL2 = g2.L(g2Var);
        if (textViewL2 == null) {
            kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
            throw null;
        }
        int width2 = textViewL2.getWidth();
        TextView textViewN2 = g2.N(g2Var);
        if (textViewN2 == null) {
            kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
            throw null;
        }
        if (width2 > textViewN2.getWidth()) {
            TextView textViewN3 = g2.N(g2Var);
            if (textViewN3 == null) {
                kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
                throw null;
            }
            if (g2.L(g2Var) == null) {
                kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
                throw null;
            }
            pw3.l0.c0(textViewN3, r2.getWidth());
        } else {
            TextView textViewL3 = g2.L(g2Var);
            if (textViewL3 == null) {
                kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
                throw null;
            }
            if (g2.N(g2Var) == null) {
                kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
                throw null;
            }
            pw3.l0.c0(textViewL3, r2.getWidth());
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$adapterContentLayout$3");
        return true;
    }
}
