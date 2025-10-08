package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class g implements c93.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f113938a;

    public g(h hVar) {
        this.f113938a = hVar;
    }

    @Override // c93.d
    public void c(Bitmap bitmap, int i16) {
        m2.j("FinderVideoMultiTaskHelper", "startMaskAnim: transform to float ball animation end ,way:" + i16, null);
        x3.i(new f(this.f113938a), 150L);
    }

    @Override // c93.d
    public void e(Bitmap bitmap, boolean z16, int i16) {
        m2.j("FinderVideoMultiTaskHelper", "startMaskAnim: transform to float ball animation start, isSwipeBack:" + z16 + ", way:" + i16, null);
        h hVar = this.f113938a;
        b93.f fVar = hVar.f13445r;
        if (fVar != null) {
            c93.c.f(fVar, hVar.f13397a, null, 2, null);
        }
    }

    @Override // c93.d
    public void f(int i16) {
        m2.j("FinderVideoMultiTaskHelper", "startMaskAnim: transform to float ball animation cancel, way:" + i16, null);
        b93.f fVar = this.f113938a.f13445r;
        if (fVar != null) {
            x3.h(new h93.j((h93.l) fVar, false, false, null));
        }
    }
}
