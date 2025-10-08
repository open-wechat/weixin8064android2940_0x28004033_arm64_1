package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;

/* loaded from: classes10.dex */
public final class k3 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142430d;

    public k3(h4 h4Var) {
        this.f142430d = h4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "initEditUI: " + i17 + ", " + i19 + "; " + i27 + ", " + i29, null);
        this.f142430d.f142353o.f142343a = i18 - i16;
    }
}
