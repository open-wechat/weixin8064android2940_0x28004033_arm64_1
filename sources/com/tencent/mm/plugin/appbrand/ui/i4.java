package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class i4 implements wt0.r {

    /* renamed from: d */
    public final /* synthetic */ v4 f84552d;

    public i4(v4 v4Var) {
        this.f84552d = v4Var;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) {
        return com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, is4.a.b(this.f84552d.getContext(), 3) * 1.0f, false, null);
    }

    @Override // wt0.i0
    public String key() {
        return "appbrand_game_loading_age";
    }
}
