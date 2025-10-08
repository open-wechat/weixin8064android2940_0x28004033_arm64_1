package com.tencent.mm.plugin.finder.search;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import pp2.k9;

/* loaded from: classes2.dex */
public final class y0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118541d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f118542e;

    public y0(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed) {
        this.f118541d = finderFeedSearchUI;
        this.f118542e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        g42.d dVarR;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        FinderFeedSearchUI context = this.f118541d;
        AppCompatActivity context2 = context.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        com.tencent.mm.plugin.finder.assist.h4 h4VarM = com.tencent.mm.plugin.finder.assist.v4.M(v4Var, context2, this.f118542e, 0, null, null, 28, null);
        BaseFinderFeed baseFinderFeed = this.f118542e;
        if (baseFinderFeed.getFeedObject().isNativeDramaFeedNotFree()) {
            AppCompatActivity context3 = context.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            kotlin.jvm.internal.o.d(g4Var);
            v4Var.p(context3, h4VarM, g4Var, this.f118542e, 6);
            return;
        }
        AppCompatActivity context4 = context.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        kotlin.jvm.internal.o.d(g4Var);
        v4Var.B(context4, g4Var, baseFinderFeed, h4VarM);
        AppCompatActivity context5 = context.getContext();
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        v4Var.C(context5, g4Var, baseFinderFeed, h4VarM);
        AppCompatActivity context6 = context.getContext();
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        v4Var.k(context6, g4Var, baseFinderFeed);
        AppCompatActivity context7 = context.getContext();
        kotlin.jvm.internal.o.f(context7, "getContext(...)");
        v4Var.h(context7, g4Var, baseFinderFeed, h4VarM);
        AppCompatActivity context8 = context.getContext();
        kotlin.jvm.internal.o.f(context8, "getContext(...)");
        v4Var.m(context8, g4Var, baseFinderFeed);
        AppCompatActivity context9 = context.getContext();
        kotlin.jvm.internal.o.f(context9, "getContext(...)");
        v4Var.A(context9, g4Var, baseFinderFeed);
        AppCompatActivity context10 = context.getContext();
        kotlin.jvm.internal.o.f(context10, "getContext(...)");
        v4Var.D(context10, g4Var, baseFinderFeed);
        AppCompatActivity context11 = context.getContext();
        kotlin.jvm.internal.o.f(context11, "getContext(...)");
        v4Var.v(context11, g4Var, baseFinderFeed);
        AppCompatActivity context12 = context.getContext();
        kotlin.jvm.internal.o.f(context12, "getContext(...)");
        v4Var.u(context12, baseFinderFeed, g4Var);
        AppCompatActivity context13 = context.getContext();
        kotlin.jvm.internal.o.f(context13, "getContext(...)");
        v4Var.F(context13, baseFinderFeed, g4Var);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ca(baseFinderFeed.getItemId(), 6);
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        if (jzVar != null && (dVarR = k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, baseFinderFeed.getItemId()));
        }
        fk2.n3.f230498a.a(g4Var);
    }
}
