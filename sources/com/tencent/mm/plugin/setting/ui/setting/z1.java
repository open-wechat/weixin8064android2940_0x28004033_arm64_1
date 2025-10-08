package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes6.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f152247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f152248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152249f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f152250g;

    public z1(Bitmap bitmap, String str, ColorfulSelfQRCodeUI colorfulSelfQRCodeUI, di5.a aVar) {
        this.f152247d = bitmap;
        this.f152248e = str;
        this.f152249f = colorfulSelfQRCodeUI;
        this.f152250g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Bitmap bitmap = this.f152247d;
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
            h0Var.f292782d = byteArrayOutputStream.toByteArray();
        }
        Object obj = h0Var.f292782d;
        if (obj == null || ((byte[]) obj).length <= 0) {
            return;
        }
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f152249f;
        di5.a aVar = this.f152250g;
        String str = this.f152248e;
        com.tencent.mm.sdk.platformtools.x.k0(str, new y1(h0Var, str, colorfulSelfQRCodeUI, aVar));
    }
}
