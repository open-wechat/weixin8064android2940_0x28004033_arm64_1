package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class r implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ String f122032a;

    /* renamed from: b */
    public final /* synthetic */ FinderActivityDescUI f122033b;

    public r(String str, FinderActivityDescUI finderActivityDescUI) {
        this.f122032a = str;
        this.f122033b = finderActivityDescUI;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new q(this.f122033b));
            f fVar = FinderActivityDescUI.f120786y0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActivityDescUI", "[handleActivityProfileCover] [" + bitmap.getWidth() + ':' + bitmap.getHeight() + "] allocationByteCount=" + com.tencent.mm.sdk.platformtools.x8.e0(bitmap.getAllocationByteCount()) + " coverUrl=" + this.f122032a, null);
        }
    }
}
