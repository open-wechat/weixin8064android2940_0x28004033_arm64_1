package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;

/* loaded from: classes8.dex */
public class o2 implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77117d;

    /* renamed from: e */
    public final /* synthetic */ int f77118e;

    /* renamed from: f */
    public final /* synthetic */ c3 f77119f;

    public o2(c3 c3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77119f = c3Var;
        this.f77117d = lVar;
        this.f77118e = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 == 145) {
            if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "requestExternalStoragePermission sys perm denied for choose image", null);
                com.tencent.mm.plugin.appbrand.i6.a(this.f77117d.getAppId()).f73910f = false;
                this.f77117d.a(this.f77118e, this.f77119f.o("fail:system permission denied"));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "requestExternalStoragePermission permission is grant for choose image", null);
                Context f139119d = this.f77117d.getF139119d();
                c3 c3Var = this.f77119f;
                com.tencent.mm.plugin.appbrand.ipc.d.b(f139119d, c3Var.f76904h, c3Var.f76905i);
            }
            ib1.e1.c(this.f77117d.getAppId());
            this.f77119f.f76903g = false;
            return;
        }
        if (i16 == 113) {
            if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "requestCameraPermission sys perm denied for choose image", null);
                com.tencent.mm.plugin.appbrand.i6.a(this.f77117d.getAppId()).f73910f = false;
                this.f77117d.a(this.f77118e, this.f77119f.o("fail:system permission denied"));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "requestCameraPermission permission is grant for choose image", null);
                Context f139119d2 = this.f77117d.getF139119d();
                c3 c3Var2 = this.f77119f;
                com.tencent.mm.plugin.appbrand.ipc.d.b(f139119d2, c3Var2.f76904h, c3Var2.f76905i);
            }
            ib1.e1.c(this.f77117d.getAppId());
            this.f77119f.f76903g = false;
        }
    }
}
