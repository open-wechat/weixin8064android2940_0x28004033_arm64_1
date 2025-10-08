package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class w0 extends i implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p, reason: collision with root package name */
    public final p62.a f108784p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p62.l lVar = new p62.l(root, context, S0(), statusMonitor, R0());
        this.f108784p = lVar;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        p62.o oVar = new p62.o(root, (MMActivity) context2, lVar, new u0(this));
        lVar.f324905n = oVar;
        oVar.f324999h = new p62.c(lVar);
        if (v0()) {
            md2.k4.f304092a.f(this, false);
            return;
        }
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += com.tencent.mm.ui.nk.c(root.getContext());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            super.K0(i16);
        } else {
            this.f3734d.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAllowanceGiftBubblePlugin", "setVisible return for isTeenMode", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        p62.a aVar;
        kotlin.jvm.internal.o.g(status, "status");
        if (v0.f108604a[status.ordinal()] != 1 || (aVar = this.f108784p) == null) {
            return;
        }
        ((p62.l) aVar).f();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePlugin", "#unMount", null);
        p62.a aVar = this.f108784p;
        if (aVar != null) {
            ((p62.l) aVar).onDetach();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePlugin", "#mount", null);
        p62.a aVar = this.f108784p;
        if (aVar != null) {
            ((p62.l) aVar).f();
        }
    }
}
