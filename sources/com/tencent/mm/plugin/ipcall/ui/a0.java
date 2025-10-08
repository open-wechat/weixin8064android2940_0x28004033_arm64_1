package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class a0 implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d */
    public final /* synthetic */ String f134270d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f134271e;

    /* renamed from: f */
    public final /* synthetic */ String f134272f;

    /* renamed from: g */
    public final /* synthetic */ c0 f134273g;

    public a0(c0 c0Var, String str, ImageView imageView, String str2) {
        this.f134273g = c0Var;
        this.f134270d = str;
        this.f134271e = imageView;
        this.f134272f = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        String str = this.f134270d;
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            bitmapA = com.tencent.mm.modelavatar.y.e(com.tencent.mm.modelavatar.b1.da().g(str, false), str, false);
        }
        c0.a(this.f134273g, this.f134271e, this.f134272f, bitmapA);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        return false;
    }
}
