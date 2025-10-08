package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsViewV2;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulSuitViewV2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class r8 {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f113013a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113014b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderLiveCameraOptBeautyPowerfulSuitViewV2 f113015c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f113016d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f113017e;

    public r8(RelativeLayout panelRoot, boolean z16, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        kotlin.jvm.internal.o.g(panelRoot, "panelRoot");
        this.f113013a = panelRoot;
        this.f113014b = iVar;
        int i16 = 0;
        c(false);
        panelRoot.setOnClickListener(i8.f112064d);
        View viewFindViewById = panelRoot.findViewById(R.id.ept);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2 = (FinderLiveCameraOptBeautyPowerfulSuitViewV2) viewFindViewById;
        this.f113015c = finderLiveCameraOptBeautyPowerfulSuitViewV2;
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setOnCloseClick(new j8(this));
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setOnModeSwitch(new k8(this));
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setOnSuitSwitch(new l8(this));
        qb2.d dVar = qb2.d.f334249a;
        int iC = dVar.c();
        int i17 = xb5.a.f422265a;
        if (iC == -1000) {
            if (z16) {
                int i18 = xb5.f.f422275a;
            } else {
                int i19 = xb5.f.f422275a;
                i16 = 1;
            }
            dVar.g(i16);
            iC = i16;
        }
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setSuit(iC);
        View viewFindViewById2 = panelRoot.findViewById(R.id.epl);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = (FinderLiveCameraOptBeautyPowerfulDetailsViewV2) viewFindViewById2;
        this.f113016d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnRequestSeekByKey(new m8(this));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnRequestCheckIsDefault(new n8(this, z16));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnRequestDefaultSeekByKey(new o8(this));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnSeekChanging(new p8(this));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnSeekDone(new q8(this));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnRequestReset(new g8(this));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setOnBackClick(new h8(this));
    }

    public static final List a(r8 r8Var) {
        vi0.h hVarA;
        List list;
        r8Var.getClass();
        ArrayList arrayList = new ArrayList();
        vi0.k kVar = vi0.d0.f381967c;
        if (kVar != null && (hVarA = kVar.a(qb2.d.f334249a.c())) != null && (list = hVarA.f381996g) != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public static final void b(r8 r8Var, vi0.i iVar, int i16) {
        r8Var.getClass();
        ei0.v0 v0Var = qb2.nc.f334685c;
        sh0.f fVar = v0Var != null ? v0Var.f221503t : null;
        if (fVar != null) {
            ri0.j0 j0Var = ((sh0.t) fVar).f356117b;
            j0Var.getClass();
            j0Var.t(new ri0.c0(j0Var, iVar, i16));
        }
    }

    public final void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulWidget", "#hidePanel isAnimation=" + z16, null);
        RelativeLayout relativeLayout = this.f113013a;
        if (z16) {
            relativeLayout.animate().translationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y).setDuration(200L).start();
        } else {
            relativeLayout.setTranslationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r10) {
        /*
            r9 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "type"
            r0.put(r1, r10)
            ei0.v0 r10 = qb2.nc.f334685c
            if (r10 == 0) goto L12
            sh0.f r10 = r10.f221503t
            goto L13
        L12:
            r10 = 0
        L13:
            if (r10 == 0) goto L25
            sh0.t r10 = (sh0.t) r10
            vh0.p r10 = r10.c()
            if (r10 == 0) goto L25
            boolean r10 = r10.h()
            r1 = 1
            if (r10 != r1) goto L25
            goto L26
        L25:
            r1 = 0
        L26:
            java.lang.String r10 = "getService(...)"
            java.lang.Class<yc2.h0> r2 = yc2.h0.class
            if (r1 == 0) goto L43
            bv4.m r1 = bv4.n0.c(r2)
            kotlin.jvm.internal.o.f(r1, r10)
            r2 = r1
            pp2.qa r2 = (pp2.qa) r2
            yc2.i4 r3 = yc2.i4.f434020t
            java.lang.String r4 = r0.toString()
            r5 = 0
            r6 = 4
            r7 = 0
            pp2.qa.L6(r2, r3, r4, r5, r6, r7)
            goto L5b
        L43:
            bv4.m r1 = bv4.n0.c(r2)
            kotlin.jvm.internal.o.f(r1, r10)
            r2 = r1
            pp2.qa r2 = (pp2.qa) r2
            yc2.a1 r10 = yc2.a1.f433727e
            r3 = 23
            java.lang.String r5 = r0.toString()
            r6 = 0
            r7 = 4
            r8 = 0
            pp2.qa.wf(r2, r3, r5, r6, r7, r8)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.r8.d(int):void");
    }

    public final void e() {
        vh0.p pVarC;
        boolean z16 = false;
        c(false);
        FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2 = this.f113015c;
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setSuitMode(true);
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setVisibility(8);
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f113016d;
        if (finderLiveCameraOptBeautyPowerfulDetailsViewV2 == null) {
            kotlin.jvm.internal.o.o("detailsView");
            throw null;
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.d(false);
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setVisibility(8);
        ei0.v0 v0Var = qb2.nc.f334685c;
        sh0.f fVar = v0Var != null ? v0Var.f221503t : null;
        if (fVar != null && (pVarC = ((sh0.t) fVar).c()) != null && pVarC.h()) {
            z16 = true;
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.I, qb2.b.f334173a.a(), null, 4, null);
        }
    }

    public final void f() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulWidget", "#showBeautyPanel", null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f113014b;
        FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2 = this.f113015c;
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setOutSidePlugin(iVar);
        finderLiveCameraOptBeautyPowerfulSuitViewV2.setVisibility(0);
        this.f113013a.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        d(1);
    }
}
