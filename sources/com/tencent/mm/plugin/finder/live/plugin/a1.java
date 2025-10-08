package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class a1 extends i implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p, reason: collision with root package name */
    public final p62.u f105903p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p62.w wVar = new p62.w(context, S0(), statusMonitor);
        this.f105903p = wVar;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        wVar.f325182e = new p62.a0(root, (MMActivity) context2, wVar);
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r8, android.os.Bundle r9) {
        /*
            r7 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r8, r0)
            int[] r0 = com.tencent.mm.plugin.finder.live.plugin.z0.f109194a
            int r8 = r8.ordinal()
            r8 = r0[r8]
            r0 = 1
            if (r8 != r0) goto L94
            r8 = 0
            if (r9 == 0) goto L1a
            java.lang.String r1 = "PARAM_FINDER_LIVE_ALLOWANCE_GIFT_ICON_URL"
            java.lang.String r9 = r9.getString(r1)
            goto L1b
        L1a:
            r9 = r8
        L1b:
            p62.u r1 = r7.f105903p
            if (r1 == 0) goto L94
            p62.w r1 = (p62.w) r1
            p62.v r1 = r1.f325182e
            if (r1 == 0) goto L94
            p62.a0 r1 = (p62.a0) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "#showPagView giftIcon="
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "FinderLiveAllowanceGiftPagViewCallback"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r8)
            com.tencent.mm.view.MMPAGView r2 = r1.f324606i
            if (r2 == 0) goto L94
            p62.z r3 = new p62.z
            r3.<init>(r1, r9)
            r2.a(r3)
            android.widget.ImageView r3 = r1.f324607m
            if (r3 == 0) goto L76
            r4 = 8
            r3.setVisibility(r4)
            r4 = 0
            if (r9 == 0) goto L5e
            int r5 = r9.length()
            if (r5 <= 0) goto L5a
            r5 = r0
            goto L5b
        L5a:
            r5 = r4
        L5b:
            if (r5 != r0) goto L5e
            goto L5f
        L5e:
            r0 = r4
        L5f:
            if (r0 == 0) goto L76
            oe2.p1 r0 = oe2.p1.f319052a
            fj0.d r4 = r0.e()
            oe2.w r5 = new oe2.w
            r6 = 2
            r5.<init>(r9, r8, r6, r8)
            oe2.o1 r8 = oe2.o1.f319029h
            ij0.i r8 = r0.h(r8)
            r4.c(r5, r3, r8)
        L76:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.graphics.Point r8 = com.tencent.mm.ui.nk.b(r8)
            int r9 = r8.x
            int r8 = r8.y
            int r8 = java.lang.Math.min(r9, r8)
            android.widget.FrameLayout$LayoutParams r9 = new android.widget.FrameLayout$LayoutParams
            r9.<init>(r8, r8)
            com.tencent.mm.view.MMPAGView r8 = r1.f324606i
            if (r8 != 0) goto L8e
            goto L91
        L8e:
            r8.setLayoutParams(r9)
        L91:
            r2.n()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.a1.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
    }
}
