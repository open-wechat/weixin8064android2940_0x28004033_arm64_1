package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ go3.e3 f150228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150229e;

    public i0(ProductUI productUI, go3.e3 e3Var) {
        this.f150229e = productUI;
        this.f150228d = e3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ProductUI.T;
        ProductUI productUI = this.f150229e;
        go3.e3 e3Var = this.f150228d;
        productUI.S6(e3Var);
        productUI.getClass();
        if (e3Var == null || x8.K0(e3Var.field_thumburl)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "product == null || Util.isNullOrNil(product.field_thumburl)", null);
            return;
        }
        try {
            productUI.f149967h.setBackgroundColor(Color.parseColor(e3Var.field_headermask));
            if (!x8.K0(e3Var.field_headermask) && e3Var.field_headermask.length() == 9) {
                productUI.f149975s.setBackgroundColor(Color.parseColor("#" + e3Var.field_headermask.substring(3, 9)));
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", "parse maskColor wrong", null);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "begin to get the url " + e3Var.field_thumburl, null);
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        y0 y0Var = productUI.A;
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(y0Var);
        if (bitmapD != null) {
            productUI.f149965f.setImageBitmap(bitmapD);
            productUI.f149965f.setBackgroundDrawable(null);
            productUI.f149965f.setBackgroundColor(-1);
            productUI.Y6();
        } else {
            productUI.f149965f.setImageBitmap(null);
        }
        if (x8.K0(e3Var.field_headerbackgroundurl)) {
            return;
        }
        go3.j3 j3Var = new go3.j3(e3Var.field_headerbackgroundurl);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD2 = yy0.w0.d(j3Var);
        if (bitmapD2 == null || bitmapD2.isRecycled()) {
            return;
        }
        productUI.f149966g.setImageBitmap(bitmapD2);
    }
}
