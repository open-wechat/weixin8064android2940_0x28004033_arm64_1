package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import wq4.ph;

/* loaded from: classes13.dex */
public final class f implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph f149525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f149526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f149527f;

    public f(ph phVar, int i16, g gVar) {
        this.f149525d = phVar;
        this.f149526e = i16;
        this.f149527f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ph response = this.f149525d;
        int i16 = this.f149526e;
        h1 h1Var = h1.f149559a;
        kotlin.jvm.internal.o.g(response, "response");
        j1 j1Var = new j1();
        j1Var.f149629e = response.f407361g;
        j1Var.f149628d = response.f407358d;
        j1Var.f149630f = response.f407365n;
        int i17 = response.f407366o;
        j1Var.f149631g = response.f407368q;
        GoodsObject goodsObject = response.f407363i;
        if (goodsObject != null) {
            if (i16 == 1) {
                ScanFrameProcessResult scanFrameProcessResultShouldJump = h1.f149569k == b1.f149491e ? h1.f149568j.shouldJump(goodsObject.relative_minx, goodsObject.relative_miny, goodsObject.relative_maxx, goodsObject.relative_maxy, i17, response.f407367p) : null;
                if (scanFrameProcessResultShouldJump != null) {
                    j1Var.f149625a = scanFrameProcessResultShouldJump.shouldJump;
                    float f16 = 2;
                    j1Var.f149626b = (scanFrameProcessResultShouldJump.minX + scanFrameProcessResultShouldJump.maxX) / f16;
                    j1Var.f149627c = (scanFrameProcessResultShouldJump.minY + scanFrameProcessResultShouldJump.maxY) / f16;
                }
            } else if (i16 == 2 || i16 == 4) {
                j1Var.f149625a = true;
                float f17 = 2;
                j1Var.f149626b = (goodsObject.relative_minx + goodsObject.relative_maxx) / f17;
                j1Var.f149627c = (goodsObject.relative_miny + goodsObject.relative_maxy) / f17;
            }
            float fMax = Math.max(0.0f, j1Var.f149626b);
            j1Var.f149626b = fMax;
            j1Var.f149626b = Math.min(1.0f, fMax);
            float fMax2 = Math.max(0.0f, j1Var.f149627c);
            j1Var.f149627c = fMax2;
            j1Var.f149627c = Math.min(1.0f, fMax2);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new e(j1Var, this.f149526e, this.f149527f));
    }
}
