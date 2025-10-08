package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g implements l61.i {

    /* renamed from: a */
    public final /* synthetic */ Point f82364a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f82365b;

    /* renamed from: c */
    public final /* synthetic */ i f82366c;

    public g(i iVar, Point point, Runnable runnable) {
        this.f82366c = iVar;
        this.f82364a = point;
        this.f82365b = runnable;
    }

    @Override // l61.i
    public void a(int i16, int i17) {
        if (this.f82366c.f82383i) {
            m2.j(this.f82366c.f82375a, "handleVideoPage2PipStart, onVideoPositionGot, released", null);
            return;
        }
        Point point = this.f82364a;
        point.x = i16;
        point.y = i17;
        this.f82365b.run();
    }
}
