package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public class bd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f75390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f75391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f75392f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wc f75393g;

    public bd(wc wcVar, com.tencent.mm.vfs.r6 r6Var, Bitmap bitmap, Bitmap bitmap2) {
        this.f75393g = wcVar;
        this.f75390d = r6Var;
        this.f75391e = bitmap;
        this.f75392f = bitmap2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f75391e;
        Bitmap bitmap2 = this.f75392f;
        com.tencent.mm.vfs.r6 r6Var = this.f75390d;
        String strO = r6Var.o();
        String str = r6Var.o() + "_full";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "processRecognizeQRCodeLogic capturePath:%s", strO);
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam = new JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam();
        try {
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str, true);
                jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam.f74217d = str;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam.f74218e = null;
                } else {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap2, 100, Bitmap.CompressFormat.JPEG, strO, true);
                    jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam.f74217d = strO;
                    jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam.f74218e = str;
                }
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "bitmap recycle %s", bitmap2);
                    bitmap2.recycle();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "save temp bitmap to file failed, . exception : %s", e16);
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "bitmap recycle %s", bitmap2);
                    bitmap2.recycle();
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                }
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam, od.class, new ad(this));
        } catch (Throwable th6) {
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "bitmap recycle %s", bitmap2);
                bitmap2.recycle();
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th6;
        }
    }
}
