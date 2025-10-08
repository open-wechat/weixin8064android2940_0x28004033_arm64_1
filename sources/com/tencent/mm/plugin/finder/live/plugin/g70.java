package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class g70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f106717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h70 f106718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.ui.tools.widget.y1 f106719f;

    public g70(View view, h70 h70Var, com.tencent.mm.plugin.webview.ui.tools.widget.y1 y1Var) {
        this.f106717d = view;
        this.f106718e = h70Var;
        this.f106719f = y1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f106717d;
        Object parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        h70 h70Var = this.f106718e;
        h70Var.f106823c.addView(view, new ViewGroup.LayoutParams(-1, -1));
        h70Var.a(((com.tencent.mm.plugin.webview.ui.tools.widget.n4) this.f106719f).f());
        Bundle bundle = new Bundle();
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", v0Var != null ? v0Var.Y3() : false);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", true);
        h70Var.f106822b.f106920g.statusChange(aj0.b.T3, bundle);
    }
}
