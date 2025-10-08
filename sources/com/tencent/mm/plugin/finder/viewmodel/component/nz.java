package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class nz extends UIComponent implements pp2.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f127232d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f127233e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f127234f;

    /* renamed from: g, reason: collision with root package name */
    public BaseFinderFeed f127235g;

    /* renamed from: h, reason: collision with root package name */
    public final lz f127236h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127232d = oh5.h.a(kz.f126951d);
        this.f127236h = new lz(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final un4.k B3(com.tencent.mm.plugin.finder.viewmodel.component.nz r9, int r10) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.nz.B3(com.tencent.mm.plugin.finder.viewmodel.component.nz, int):un4.k");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        if (getActivity() instanceof FinderProfileUI) {
            return;
        }
        boolean z16 = getActivity() instanceof FinderHomeUI;
        lz lzVar = this.f127236h;
        if (!z16) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = pp2.k9.O0((pp2.k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.a(lzVar);
                return;
            }
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        for (FinderHomeTabFragment finderHomeTabFragment : ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getFragments()) {
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            h42.c cVarL3 = ((jz) zVar2.a((AppCompatActivity) context2).a(jz.class)).L3(finderHomeTabFragment.f121580p);
            if (cVarL3 != null) {
                cVarL3.a(lzVar);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (((Boolean) ((oh5.n) this.f127232d).getValue()).booleanValue()) {
            bv4.m mVarC = bv4.n0.c(vr.c2.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.sdk.platformtools.m2.j(a15.a1.f577r, "setScreenShotShareContentProvider", null);
            ((a15.a1) ((vr.c2) mVarC)).f587o = null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (((Boolean) ((oh5.n) this.f127232d).getValue()).booleanValue()) {
            bv4.m mVarC = bv4.n0.c(vr.c2.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.sdk.platformtools.m2.j(a15.a1.f577r, "setScreenShotShareContentProvider", null);
            ((a15.a1) ((vr.c2) mVarC)).f587o = new mz(this);
        }
    }
}
