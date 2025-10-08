package com.tencent.mm.plugin.appbrand.report.quality;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f83257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f83258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f83259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f83260g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j0 f83261h;

    public s0(b1 b1Var, h7 h7Var, h0 h0Var, Bitmap bitmap, j0 j0Var) {
        this.f83257d = b1Var;
        this.f83258e = h7Var;
        this.f83259f = h0Var;
        this.f83260g = bitmap;
        this.f83261h = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0 h0Var = this.f83259f;
        h7 h7Var = this.f83258e;
        try {
            b1.a(this.f83257d, h7Var, h0Var, this.f83260g, this.f83261h);
        } catch (Exception e16) {
            m2.j("MicroMsg.AppBrand.QualityPageWhiteScreenDetector", "checkContentSnapshotIsBlank(page:" + h7Var.e1() + "), scene:" + h0Var + ", failed " + e16, null);
        }
    }
}
