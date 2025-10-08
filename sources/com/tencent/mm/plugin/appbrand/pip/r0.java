package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public final class r0 implements com.tencent.mm.plugin.appbrand.widget.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f82454a;

    public r0(s0 s0Var) {
        this.f82454a = s0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.m
    public final void a(int i16, int i17) {
        s0 s0Var = this.f82454a;
        Point point = new Point(i16, i17);
        x0 x0Var = (x0) s0Var;
        x0Var.getClass();
        if (kotlin.jvm.internal.o.b(point, x0Var.f82470b)) {
            m2.j("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "saveStablePos, same pos", null);
        } else {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new PipStablePos(x0Var.f82456a, point), c1.class, new w0(x0Var, point));
        }
    }
}
