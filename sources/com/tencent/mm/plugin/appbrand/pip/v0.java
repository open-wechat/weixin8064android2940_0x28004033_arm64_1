package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ x0 f82463d;

    /* renamed from: e */
    public final /* synthetic */ q0 f82464e;

    public v0(x0 x0Var, q0 q0Var) {
        this.f82463d = x0Var;
        this.f82464e = q0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Point point = (Point) obj;
        this.f82463d.f82470b = point;
        i0 i0Var = (i0) this.f82464e;
        if (point == null) {
            m2.j(i0Var.f82401a.f82422a, "onPipStablePosGot, point is null", null);
            return;
        }
        i0Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).B(new h0(i0Var, point));
    }
}
