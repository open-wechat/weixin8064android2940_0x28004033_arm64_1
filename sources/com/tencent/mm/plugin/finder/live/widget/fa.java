package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupSubDetailsView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGoToSkinSettingView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class fa {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f111785a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.k0 f111786b;

    /* renamed from: c, reason: collision with root package name */
    public final List f111787c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderLiveCameraOptMakeupView f111788d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f111789e;

    /* renamed from: f, reason: collision with root package name */
    public final g4.u f111790f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderLiveCameraOptMakeupSubDetailsView f111791g;

    public fa(RelativeLayout panelRoot, com.tencent.mm.plugin.finder.live.plugin.i plugin) {
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        androidx.lifecycle.j0 j0VarL4;
        kotlin.jvm.internal.o.g(panelRoot, "panelRoot");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f111785a = panelRoot;
        this.f111787c = new ArrayList();
        boolean zB = false;
        c(false);
        panelRoot.setOnClickListener(t9.f113199d);
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = (FinderLiveCameraOptMakeupView) panelRoot.findViewById(R.id.f41250f90);
        finderLiveCameraOptMakeupView.setFinderPlugin(plugin);
        View viewFindViewById = finderLiveCameraOptMakeupView.findViewById(R.id.p1i);
        com.tencent.mm.plugin.finder.live.plugin.i iVar2 = finderLiveCameraOptMakeupView.finderPlugin;
        if (iVar2 != null && (j0VarL4 = ((zd2.v0) iVar2.P0(zd2.v0.class)).L4()) != null) {
            zB = kotlin.jvm.internal.o.b(j0VarL4.getValue(), Boolean.TRUE);
        }
        FinderLiveGoToSkinSettingView finderLiveGoToSkinSettingView = (FinderLiveGoToSkinSettingView) (zB ? viewFindViewById : null);
        if (finderLiveGoToSkinSettingView != null && (iVar = finderLiveCameraOptMakeupView.finderPlugin) != null) {
            finderLiveGoToSkinSettingView.a(iVar, new com.tencent.mm.plugin.finder.live.view.o5(iVar));
            s65.a1.h(finderLiveGoToSkinSettingView, new com.tencent.mm.plugin.finder.live.view.p5(iVar));
        }
        finderLiveCameraOptMakeupView.setCloseCallback(new u9(this));
        finderLiveCameraOptMakeupView.setGoToSubListener(new v9(this));
        this.f111788d = finderLiveCameraOptMakeupView;
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = (FinderLiveCameraOptMakeupSubDetailsView) panelRoot.findViewById(R.id.r_0);
        this.f111791g = finderLiveCameraOptMakeupSubDetailsView;
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnRequestCheckIsDefault(w9.f113512d);
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnRequestSeekByKey(x9.f113625d);
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnRequestDefaultSeekByKey(y9.f113684d);
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnSeekChanging(new z9(this));
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnSeekDone(new aa(this));
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnRequestReset(new ba(this));
        }
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setOnBackClick(new ca(this));
        }
        finderLiveCameraOptMakeupView.setOnMakeupSuitChanged(new q9(this));
        this.f111790f = new g4.u(panelRoot.getContext(), new r9(this));
        panelRoot.setLongClickable(true);
        panelRoot.setOnTouchListener(new s9(this));
    }

    public static final void a(fa faVar) {
        faVar.getClass();
        ri0.b bVar = qb2.nc.f334711w;
        if (bVar != null) {
            bVar.f346116a = oa.b.ORIGIN;
        }
        if (bVar != null) {
            bVar.f346117b = null;
        }
        if (bVar != null) {
            bVar.f346118c = 0;
        }
        sh0.t tVarB = faVar.b();
        tVarB.f356117b.m(qb2.nc.f334711w);
    }

    public final sh0.t b() {
        qb2.nc ncVar = qb2.nc.f334681a;
        ei0.v0 v0Var = qb2.nc.f334685c;
        sh0.f fVar = v0Var != null ? v0Var.f221503t : null;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.live.core.core.LiveCameraOptManager");
        return (sh0.t) fVar;
    }

    public final void c(boolean z16) {
        zd2.v0 v0Var;
        androidx.lifecycle.j0 j0VarK4;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupWidget", "#hidePanel isAnimation=" + z16, null);
        RelativeLayout relativeLayout = this.f111785a;
        if (!z16) {
            relativeLayout.setTranslationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y);
            relativeLayout.setVisibility(8);
            return;
        }
        relativeLayout.animate().translationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y).setDuration(200L).start();
        relativeLayout.postDelayed(new da(this), 200L);
        androidx.lifecycle.k0 k0Var = this.f111786b;
        if (k0Var != null && (v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class)) != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.removeObserver(k0Var);
        }
        this.f111786b = null;
    }

    public final void d() {
        androidx.lifecycle.j0 j0VarK4;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupWidget", "#showBeautyPanel", null);
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = this.f111788d;
        if (finderLiveCameraOptMakeupView != null) {
            finderLiveCameraOptMakeupView.setVisibility(0);
        }
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f111791g;
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.f111785a;
        relativeLayout.setVisibility(0);
        relativeLayout.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        if (finderLiveCameraOptMakeupView != null) {
            finderLiveCameraOptMakeupView.b();
        }
        ea eaVar = new ea(this);
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.observeForever(eaVar);
        }
        this.f111786b = eaVar;
        ArrayList arrayList = (ArrayList) this.f111787c;
        if (arrayList.isEmpty()) {
            arrayList.addAll(vi0.i1.f382034f);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                vi0.w0 w0Var = (vi0.w0) it.next();
                if (kotlin.jvm.internal.o.b(w0Var.f382101a, qb2.ae.f334170a.d()) && finderLiveCameraOptMakeupView != null) {
                    finderLiveCameraOptMakeupView.e(w0Var);
                }
            }
            if (finderLiveCameraOptMakeupView != null) {
                finderLiveCameraOptMakeupView.setEffectItems(arrayList);
            }
        }
        if (finderLiveCameraOptMakeupView != null) {
            finderLiveCameraOptMakeupView.rv.postDelayed(new com.tencent.mm.plugin.finder.live.view.n5(finderLiveCameraOptMakeupView), 100L);
        }
    }

    public final void e() {
        zd2.v0 v0Var;
        androidx.lifecycle.j0 j0VarK4;
        androidx.lifecycle.k0 k0Var = this.f111786b;
        if (k0Var != null && (v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class)) != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.removeObserver(k0Var);
        }
        this.f111786b = null;
    }
}
