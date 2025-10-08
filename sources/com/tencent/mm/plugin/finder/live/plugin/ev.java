package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;
import com.tencent.mm.ui.MMActivity;
import wq4.bq2;

/* loaded from: classes3.dex */
public final class ev extends i {

    /* renamed from: p, reason: collision with root package name */
    public final boolean f106568p;

    /* renamed from: q, reason: collision with root package name */
    public final di5.l f106569q;

    /* renamed from: r, reason: collision with root package name */
    public final q62.a f106570r;

    /* renamed from: s, reason: collision with root package name */
    public bq2 f106571s;

    /* renamed from: t, reason: collision with root package name */
    public int f106572t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(ViewGroup root, FinderLiveLogoGroupView finderLiveLogoGroupView, aj0.c statusMonitor, boolean z16, di5.l choiceData) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(choiceData, "choiceData");
        this.f106568p = z16;
        this.f106569q = choiceData;
        this.f106572t = root.getVisibility();
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q62.c cVar = new q62.c(root, context, S0(), statusMonitor, this);
        this.f106570r = cVar;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        cVar.f333471f = new q62.d(root, finderLiveLogoGroupView, (MMActivity) context2, cVar);
        ((zd2.w) P0(zd2.w.class)).f444284o.observe(this, new cv(this, root));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        byte[] byteArray;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        if (dv.f106441a[status.ordinal()] != 1 || bundle == null || (byteArray = bundle.getByteArray("PARAM_FINDER_LIVE_RECEIVE_LOGO_RESP_KEY")) == null) {
            return;
        }
        try {
            bq2 bq2Var = new bq2();
            bq2Var.parseFrom(byteArray);
            this.f106571s = bq2Var;
            t1();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoForViewPlugin", "#statusChange-parse err ".concat(oh5.a.b(e16)), null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoForViewPlugin", "#unMount", null);
        q62.a aVar = this.f106570r;
        if (aVar != null) {
            ((q62.c) aVar).c();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public void h0(boolean z16) {
        c1(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoForViewPlugin", "#onClearScreenEndNotify clear=" + z16, null);
        t1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void onResume() {
        q62.a aVar = this.f106570r;
        if (aVar != null) {
            q62.c cVar = (q62.c) aVar;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoPresenter", "#reloadData", null);
            cVar.e(cVar.f333472g);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public void r(boolean z16) {
        d1(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoForViewPlugin", "#onClearScreenStartNotify clear=" + z16, null);
        t1();
    }

    public final void s1(int i16) {
        boolean zV0 = v0();
        boolean z16 = this.f106568p;
        ViewGroup viewGroup = this.f3734d;
        if (!zV0) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = Math.max(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 120), i16) + is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
            if (z16) {
                layoutParams2.leftMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
            } else {
                layoutParams2.rightMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
            }
            viewGroup.setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 72);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 104);
        if (!z16) {
            iB = iB2;
        }
        layoutParams4.topMargin = iB;
        float fN = ((com.tencent.mm.ui.oj.n(1.0f) - (com.tencent.mm.ui.oj.o(1.0f) * (((zd2.v0) P0(zd2.v0.class)).f444162i2 / ((zd2.v0) P0(zd2.v0.class)).f444167j2))) / 2) + is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
        int iB3 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
        if (z16) {
            layoutParams4.leftMargin = Math.max((int) fN, iB3);
        } else {
            layoutParams4.rightMargin = Math.max((int) fN, iB3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1() {
        /*
            r5 = this;
            java.lang.String r0 = "FinderLiveLogoForViewPlugin"
            java.lang.String r1 = "#updateGiftInfo"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            wq4.bq2 r0 = r5.f106571s
            q62.a r1 = r5.f106570r
            if (r0 == 0) goto L54
            di5.l r3 = r5.f106569q
            java.lang.Object r0 = r3.invoke(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L54
            java.lang.Object r0 = ph5.n0.X(r0)
            wq4.t24 r0 = (wq4.t24) r0
            if (r0 == 0) goto L54
            r4 = 6
            boolean r0 = r0.getBoolean(r4)
            oh5.f0 r4 = oh5.f0.f319900a
            if (r0 == 0) goto L3c
            com.tencent.mm.plugin.finder.live.view.k0 r0 = r5.R0()
            boolean r0 = r0.isScreenClear()
            if (r0 != 0) goto L3c
            if (r1 == 0) goto L51
            r0 = r1
            q62.c r0 = (q62.c) r0
            r0.e(r2)
            goto L52
        L3c:
            if (r1 == 0) goto L51
            wq4.bq2 r0 = r5.f106571s
            if (r0 == 0) goto L49
            java.lang.Object r0 = r3.invoke(r0)
            java.util.List r0 = (java.util.List) r0
            goto L4a
        L49:
            r0 = r2
        L4a:
            r3 = r1
            q62.c r3 = (q62.c) r3
            r3.e(r0)
            goto L52
        L51:
            r4 = r2
        L52:
            if (r4 != 0) goto L5b
        L54:
            if (r1 == 0) goto L5b
            q62.c r1 = (q62.c) r1
            r1.e(r2)
        L5b:
            java.lang.Class<zd2.w> r0 = zd2.w.class
            androidx.lifecycle.c1 r0 = r5.P0(r0)
            zd2.w r0 = (zd2.w) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.f444284o
            java.lang.Object r0 = r0.getValue()
            zd2.f r0 = (zd2.f) r0
            zd2.f r1 = zd2.f.f443760g
            r2 = 0
            if (r0 != r1) goto L72
            r0 = 1
            goto L73
        L72:
            r0 = r2
        L73:
            if (r0 == 0) goto L7d
            r5.f106572t = r2
            r0 = 8
            r5.K0(r0)
            goto L80
        L7d:
            r5.K0(r2)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ev.t1():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoForViewPlugin", "#mount", null);
    }
}
