package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class v6 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderImagePreviewUI f122178a;

    public v6(FinderImagePreviewUI finderImagePreviewUI) {
        this.f122178a = finderImagePreviewUI;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.f122178a.D = bitmap;
            com.tencent.mm.sdk.platformtools.x3.h(new u6(nVar, bitmap));
        }
    }
}
