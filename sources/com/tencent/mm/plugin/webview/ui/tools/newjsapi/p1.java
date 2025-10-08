package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f176303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f176304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f176305f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176306g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176307h;

    public p1(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, float f16, gj4.j jVar, gj4.y2 y2Var, long j16) {
        this.f176303d = h0Var;
        this.f176304e = h0Var2;
        this.f176305f = f16;
        this.f176306g = jVar;
        this.f176307h = y2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        gj4.y2 y2Var = this.f176307h;
        gj4.j jVar = this.f176306g;
        kotlin.jvm.internal.h0 h0Var = this.f176304e;
        try {
            int iA = com.tencent.mm.sdk.platformtools.l.a((String) this.f176303d.f292782d);
            h0Var.f292782d = com.tencent.mm.sdk.platformtools.x.s0((Bitmap) h0Var.f292782d, iA);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            float f16 = this.f176305f;
            int i16 = (int) (100 * f16);
            if (i16 < 10) {
                i16 = 10;
            }
            if (i16 > 99) {
                i16 = 99;
            }
            ((Bitmap) h0Var.f292782d).compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            String strEncodeToString = Base64.encodeToString(byteArray, 2);
            HashMap map = new HashMap();
            kotlin.jvm.internal.o.d(strEncodeToString);
            map.put("localData", strEncodeToString);
            jVar.f247399d.c(y2Var.f247558c, "getLocalImgData:ok", map);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLocalImgData", "getLocalImgData rawData size = " + byteArray.length + ", base64 size = " + strEncodeToString.length() + ", compressionRatio=" + f16 + ", quality=" + i16 + ", degree=" + iA + ", width=" + ((Bitmap) h0Var.f292782d).getWidth() + ", height=" + ((Bitmap) h0Var.f292782d).getHeight(), null);
            System.currentTimeMillis();
            try {
                byteArrayOutputStream.close();
            } catch (Exception unused) {
            }
            ((Bitmap) h0Var.f292782d).recycle();
        } catch (Exception e16) {
            jVar.f247399d.c(y2Var.f247558c, "getLocalImgData:fail", null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetLocalImgData", "getLocalImgData fail %s", e16.getMessage());
        }
    }
}
