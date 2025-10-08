package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.util.CommonCircleIndicator;

/* loaded from: classes3.dex */
public final class sx implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ tx f108321d;

    public sx(tx txVar) {
        this.f108321d = txVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamIndicatorPlugin", "onVideoPlayStateChange: " + ((zd2.f) obj), null);
        tx txVar = this.f108321d;
        boolean zB3 = ((zd2.w) txVar.P0(zd2.w.class)).B3();
        CommonCircleIndicator commonCircleIndicator = txVar.f108470p;
        if (zB3) {
            commonCircleIndicator.setAlpha(0.0f);
        } else {
            commonCircleIndicator.setAlpha(1.0f);
        }
    }
}
