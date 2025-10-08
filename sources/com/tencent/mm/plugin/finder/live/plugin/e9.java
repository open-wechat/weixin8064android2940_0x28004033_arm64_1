package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e9 extends i {

    /* renamed from: p */
    public final aj0.c f106480p;

    /* renamed from: q */
    public final String f106481q;

    /* renamed from: r */
    public final TextView f106482r;

    /* renamed from: s */
    public int f106483s;

    /* renamed from: t */
    public boolean f106484t;

    /* renamed from: u */
    public boolean f106485u;

    /* renamed from: v */
    public final oh5.g f106486v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106480p = statusMonitor;
        this.f106481q = "Finder.FinderLiveAnchorPauseRecoveryPlugin";
        TextView textView = (TextView) root.findViewById(R.id.cjv);
        this.f106482r = textView;
        TextView textView2 = (TextView) root.findViewById(R.id.lq3);
        this.f106483s = 3;
        root.setOnClickListener(x8.f108960d);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        this.f106486v = oh5.h.a(new d9(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 193) {
            this.f106484t = false;
            s1();
        } else {
            if (iOrdinal != 208) {
                return;
            }
            this.f106484t = true;
            s1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) this.f106486v).getValue()).d();
        this.f106485u = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        String str = this.f106481q;
        com.tencent.mm.sdk.platformtools.m2.o(str, "show onlyShowView:" + this.f106484t, new Object[0]);
        if (this.f106484t && this.f106485u) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onlyShowView and showing resume, ignore", null);
            com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(R0(), false, 1, null);
            return;
        }
        this.f106483s = 3;
        this.f106482r.setText(String.valueOf(3));
        this.f106485u = true;
        oh5.g gVar = this.f106486v;
        ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) gVar).getValue()).d();
        ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) gVar).getValue()).c(1000L, 1000L);
        com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(R0(), false, 1, null);
        K0(0);
    }
}
