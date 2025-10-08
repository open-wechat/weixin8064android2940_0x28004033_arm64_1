package com.tencent.mm.plugin.ball.ui;

import android.graphics.Point;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class k extends zh1.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f87888a;

    public k(n nVar) {
        this.f87888a = nVar;
    }

    @Override // zh1.l
    public Point a(int i16, int i17) {
        FloatBallView floatBallView = this.f87888a.f87901c;
        if (floatBallView == null) {
            return new Point(i16, i17);
        }
        if (floatBallView.L != null && floatBallView.R1 && (floatBallView.X() || floatBallView.f88117e2 || floatBallView.S1)) {
            i17 = floatBallView.L.getCollapseViewPosY();
        }
        return new Point(i16 + ji1.e0.a(ji1.c0.f280164p), i17 + ji1.e0.a(ji1.c0.f280161m));
    }

    @Override // zh1.l
    public Point b() {
        FloatBallView floatBallView = this.f87888a.f87901c;
        if (floatBallView != null) {
            return floatBallView.getFloatBallCurrentSizeExceptShadow();
        }
        return null;
    }

    @Override // zh1.l
    public Point c() {
        FloatBallView floatBallView = this.f87888a.f87901c;
        if (floatBallView != null) {
            return floatBallView.getFloatBallCurrentPositionExceptShadow();
        }
        return null;
    }

    @Override // zh1.l
    public Point d(int i16, int i17) {
        FloatBallView floatBallView = this.f87888a.f87901c;
        return floatBallView != null ? floatBallView.v(i16, i17) : new Point(i16, i17);
    }

    @Override // zh1.l
    public Boolean e() {
        FloatBallView floatBallView = this.f87888a.f87901c;
        if (floatBallView != null) {
            return Boolean.valueOf(floatBallView.f88138q1);
        }
        return null;
    }

    @Override // zh1.l
    public Integer f() {
        FloatBallView floatBallView = this.f87888a.f87901c;
        if (floatBallView != null) {
            return Integer.valueOf(floatBallView.getCurrentOrientation());
        }
        return null;
    }
}
