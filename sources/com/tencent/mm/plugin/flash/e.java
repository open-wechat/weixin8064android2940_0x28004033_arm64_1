package com.tencent.mm.plugin.flash;

import rd5.t0;

/* loaded from: classes13.dex */
public class e implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPreviewLayout f129019a;

    public e(FaceFlashPreviewLayout faceFlashPreviewLayout) {
        this.f129019a = faceFlashPreviewLayout;
    }

    @Override // com.tencent.mm.plugin.flash.b0
    public void a(Boolean bool, d0 d0Var) {
        if (bool.booleanValue()) {
            FaceFlashPreviewLayout faceFlashPreviewLayout = this.f129019a;
            int i16 = FaceFlashPreviewLayout.P;
            faceFlashPreviewLayout.getClass();
            ((t0) t0.f344539d).B(new f(faceFlashPreviewLayout, d0Var));
            this.f129019a.f128837u.b(d0Var.f129004d.c());
            d0Var.e(new d(this, d0Var.c()));
        }
    }
}
