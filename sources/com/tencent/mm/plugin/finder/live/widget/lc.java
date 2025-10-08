package com.tencent.mm.plugin.finder.live.widget;

import android.os.Looper;

/* loaded from: classes3.dex */
public final class lc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveConfettiView f112419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(FinderLiveConfettiView finderLiveConfettiView) {
        super(0);
        this.f112419d = finderLiveConfettiView;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new kc(this.f112419d), true);
        e4Var.setLogging(false);
        return e4Var;
    }
}
