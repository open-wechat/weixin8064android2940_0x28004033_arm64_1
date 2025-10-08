package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class y implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f134603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f134604f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f134605g;

    public y(c0 c0Var, String str, ImageView imageView, String str2) {
        this.f134605g = c0Var;
        this.f134602d = str;
        this.f134603e = imageView;
        this.f134604f = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        String str = this.f134602d;
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            bitmapA = com.tencent.mm.modelavatar.y.e(com.tencent.mm.modelavatar.b1.da().g(str, false), str, false);
        }
        c0.a(this.f134605g, this.f134603e, this.f134604f, bitmapA);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        return false;
    }
}
