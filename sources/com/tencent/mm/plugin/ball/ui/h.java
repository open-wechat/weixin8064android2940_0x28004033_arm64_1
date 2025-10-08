package com.tencent.mm.plugin.ball.ui;

import android.graphics.Point;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public class h extends zh1.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f87879a;

    public h(n nVar) {
        this.f87879a = nVar;
    }

    @Override // zh1.l
    public Point a(int i16, int i17) {
        ContentFloatBallView contentFloatBallView = this.f87879a.f87903e;
        return contentFloatBallView != null ? contentFloatBallView.j(i16, i17) : new Point(i16, i17);
    }

    @Override // zh1.l
    public Point b() {
        ContentFloatBallView contentFloatBallView = this.f87879a.f87903e;
        if (contentFloatBallView != null) {
            return contentFloatBallView.getCurrentBallSizeForConflict();
        }
        return null;
    }

    @Override // zh1.l
    public Point c() {
        ContentFloatBallView contentFloatBallView = this.f87879a.f87903e;
        if (contentFloatBallView != null) {
            return contentFloatBallView.getCurrentBallPosForConflict();
        }
        return null;
    }

    @Override // zh1.l
    public Point d(int i16, int i17) {
        ContentFloatBallView contentFloatBallView = this.f87879a.f87903e;
        return contentFloatBallView != null ? contentFloatBallView.k(i16, i17) : new Point(i16, i17);
    }

    @Override // zh1.l
    public Boolean e() {
        ContentFloatBallView contentFloatBallView = this.f87879a.f87903e;
        if (contentFloatBallView != null) {
            return Boolean.valueOf(contentFloatBallView.A);
        }
        return null;
    }

    @Override // zh1.l
    public Integer f() {
        ContentFloatBallView contentFloatBallView = this.f87879a.f87903e;
        if (contentFloatBallView != null) {
            return Integer.valueOf(contentFloatBallView.getF88021z());
        }
        return null;
    }
}
