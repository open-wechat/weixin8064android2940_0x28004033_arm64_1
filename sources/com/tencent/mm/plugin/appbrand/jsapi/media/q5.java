package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;

/* loaded from: classes6.dex */
public class q5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f77160d;

    /* renamed from: e */
    public final /* synthetic */ String f77161e;

    /* renamed from: f */
    public final /* synthetic */ r5 f77162f;

    public q5(r5 r5Var, boolean z16, String str) {
        this.f77162f = r5Var;
        this.f77160d = z16;
        this.f77161e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        r5 r5Var = this.f77162f;
        ue.h.a(r5Var.f77193b.getF139119d()).f(new p5(this));
        String str = vj0.b.L() + "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        Intent intent = new Intent();
        intent.putExtra("CropImageMode", 1);
        intent.putExtra("CropImage_OutputPath", str);
        intent.putExtra("CropImage_ImgPath", this.f77161e);
        intent.putExtra("CropImage_from_scene", 5);
        int i16 = r5Var.f77195d;
        float f16 = i16 > 0 ? r5Var.f77196e / i16 : 1.0f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCropImage", "aspectRatio:%f", Float.valueOf(f16));
        intent.putExtra("CropImage_aspect_ratio", f16);
        oq4.l.o(r5Var.f77193b.getF139119d(), "gallery", ".picker.view.ImageCropUI", intent, r5Var.f77197f.f77206g, false);
    }
}
