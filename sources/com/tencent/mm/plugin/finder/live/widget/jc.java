package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Bitmap;
import java.util.Random;

/* loaded from: classes3.dex */
public final class jc implements fy0.f {

    /* renamed from: a */
    public final /* synthetic */ Bitmap f112180a;

    /* renamed from: b */
    public final /* synthetic */ FinderLiveConfettiView f112181b;

    public jc(Bitmap bitmap, FinderLiveConfettiView finderLiveConfettiView) {
        this.f112180a = bitmap;
        this.f112181b = finderLiveConfettiView;
    }

    @Override // fy0.f
    public final gy0.b a(Random random) {
        return new ej0.a(this.f112180a, this.f112181b.f111121s);
    }
}
