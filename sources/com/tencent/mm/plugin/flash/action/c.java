package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements com.tencent.mm.plugin.flash.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128922a;

    public c(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128922a = faceFlashActionPreviewLayout;
    }

    @Override // com.tencent.mm.plugin.flash.b0
    public void a(Boolean bool, com.tencent.mm.plugin.flash.d0 d0Var) {
        if (bool.booleanValue()) {
            return;
        }
        m2.e("MicroMsg.FaceFlashActionPreviewLayout", "logicReset startPreview open camera failed", null);
        lq2.c.k("openCamera", -1);
        lq2.c.b().B = 1;
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128922a;
        faceFlashActionPreviewLayout.f128881r.R6(faceFlashActionPreviewLayout.d(90038, is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7m)));
    }
}
