package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes2.dex */
public final class mg implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TabLayout f117134e;

    public mg(FinderProfileTabUIC finderProfileTabUIC, TabLayout tabLayout) {
        this.f117133d = finderProfileTabUIC;
        this.f117134e = tabLayout;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i iVar) throws Resources.NotFoundException {
        if (iVar != null) {
            FinderProfileTabUIC finderProfileTabUIC = this.f117133d;
            po2.z zVarS3 = finderProfileTabUIC.S3();
            Context context = this.f117134e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Object obj = iVar.f219935a;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
            zVarS3.b(context, (po2.i) obj);
            Object obj2 = iVar.f219935a;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
            View view = iVar.f219940f;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((po2.i) obj2).d(true, (ViewGroup) view);
            Object obj3 = iVar.f219935a;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
            int iIndexOf = finderProfileTabUIC.T3().indexOf((po2.i) obj3);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "setCurrentPage:" + iIndexOf, null);
            if (iIndexOf != -1) {
                finderProfileTabUIC.i4(iIndexOf);
            }
        }
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        if (iVar == null || !(iVar.f219935a instanceof po2.i)) {
            return;
        }
        po2.z zVarS3 = this.f117133d.S3();
        Context context = this.f117134e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object obj = iVar.f219935a;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
        zVarS3.a(context, (po2.i) obj);
        Object obj2 = iVar.f219935a;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
        View view = iVar.f219940f;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((po2.i) obj2).d(false, (ViewGroup) view);
    }
}
