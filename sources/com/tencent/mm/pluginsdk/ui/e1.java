package com.tencent.mm.pluginsdk.ui;

import tw4.d5;

/* loaded from: classes13.dex */
public class e1 implements com.tencent.mm.ui.tools.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GetHdHeadImageGalleryView f180375a;

    public e1(GetHdHeadImageGalleryView getHdHeadImageGalleryView, y0 y0Var) {
        this.f180375a = getHdHeadImageGalleryView;
    }

    @Override // com.tencent.mm.ui.tools.m4
    public void a() {
        d5 d5Var = this.f180375a.f179479x0;
        if (d5Var != null) {
            d5Var.dismiss();
        }
    }
}
