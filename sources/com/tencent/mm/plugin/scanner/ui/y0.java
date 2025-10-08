package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class y0 implements yy0.o0 {

    /* renamed from: a */
    public final go3.e3 f150448a;

    public y0(go3.e3 e3Var) {
        this.f150448a = e3Var;
    }

    @Override // yy0.o0
    public boolean a() {
        return false;
    }

    @Override // yy0.o0
    public void b(yy0.m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public yy0.n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        go3.e3 e3Var = this.f150448a;
        return e3Var == null ? "" : e3Var.field_thumburl;
    }

    @Override // yy0.o0
    public String e() {
        go3.e3 e3Var = this.f150448a;
        return e3Var == null ? "" : e3Var.field_thumburl;
    }

    @Override // yy0.o0
    public Bitmap f() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkr));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ProductUI$BookImgGetStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/scanner/ui/ProductUI$BookImgGetStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        go3.e3 e3Var = this.f150448a;
        return e3Var == null ? "" : e3Var.field_thumburl;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, yy0.m0 m0Var, String str) {
        if (yy0.m0.NET == m0Var) {
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.scanner.ProductUI", e16, "", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return com.tencent.mm.plugin.scanner.l1.da().ga(this.f150448a.field_thumburl, "@S");
    }
}
