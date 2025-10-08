package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.AppBrandCustomLoadingConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.page.m5;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class d1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 74;
    public static final String NAME = "shareTimeline";

    /* renamed from: g, reason: collision with root package name */
    public final int f78227g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        int i17;
        String str;
        boolean z16;
        String strO;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        AppBrandInitConfigWC appBrandInitConfigWCA0 = c0Var.I0().a0();
        String appId = c0Var.getAppId();
        String str2 = appBrandInitConfigWCA0.f28810x;
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString3 = jSONObject.optString("imageUrl");
        String strOptString4 = jSONObject.optString("messageExtraData");
        String strOptString5 = jSONObject.optString("preloadResources");
        int iOptInt = jSONObject.optInt("cardSubType", 0);
        if (x8.K0(strOptString)) {
            strOptString = c0Var.l0().V0();
        }
        if (x8.K0(strOptString)) {
            strOptString = appBrandInitConfigWCA0.f72849e;
        }
        String str3 = strOptString;
        String strB = l9.b(c0Var.getAppId());
        int i18 = appBrandInitConfigWCA0.L;
        int i19 = appBrandInitConfigWCA0.f72851g;
        String string = j2.a(appId, i6.a(appId).f73906b.getAndIncrement()).toString();
        m2 m2Var = new m2();
        m2Var.f78284a = 1;
        m2Var.f78285b = str3;
        m2Var.f78286c = strOptString2;
        m2Var.f78287d = strOptString3;
        m2Var.f78288e = 0;
        jSONObject.toString();
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_link", strB);
        intent.putExtra("Ksnsupload_contentattribute", 0);
        intent.putExtra("ksnsis_appbrand", true);
        intent.putExtra("Ksnsupload_source", 1);
        intent.putExtra("Ksnsupload_type", 1);
        intent.putExtra("need_result", true);
        intent.putExtra("KsnsUpload_BrandUsername", str2);
        intent.putExtra("KsnsUpload_BrandPath", strOptString2);
        intent.putExtra("KsnsUpload_BrandVersion", i18);
        intent.putExtra("KsnsUpload_BrandVersionType", i19);
        intent.putExtra("KsnsUpload_BrandShareActionId", string);
        intent.putExtra("KsnsUpload_isGame", appBrandInitConfigWCA0.k());
        intent.putExtra("KsnsUpload_MessageExtraData", strOptString4);
        intent.putExtra("Ksnsupload_title", str3);
        intent.putExtra("KsnsUpload_SubType", iOptInt);
        intent.putExtra("KsnsUpload_PreloadResouces", strOptString5);
        if (strOptString3.startsWith("http://") || strOptString3.startsWith("https://") || x8.K0(strOptString3)) {
            i17 = i18;
            str = strOptString4;
            if (x8.K0(strOptString3)) {
                strOptString3 = appBrandInitConfigWCA0.f72850f;
            }
            intent.putExtra("Ksnsupload_imgurl", strOptString3);
        } else if (strOptString3.startsWith("wxfile://")) {
            r6 absoluteFile = c0Var.getFileSystem().getAbsoluteFile(strOptString3);
            if (absoluteFile == null || !absoluteFile.m()) {
                intent.putExtra("Ksnsupload_imgurl", appBrandInitConfigWCA0.f72850f);
                strO = null;
            } else {
                strO = absoluteFile.o();
                intent.putExtra("KsnsUpload_imgPath", strO);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeline", "local imagePath:%s", strO);
            i17 = i18;
            str = strOptString4;
        } else {
            byte[] bArr = new byte[0];
            Bitmap bitmapB = m5.b(c0Var.I0(), strOptString3);
            if (bitmapB == null || bitmapB.isRecycled()) {
                i17 = i18;
                str = strOptString4;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareTimeline", "thumb image is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeline", "thumb image is not null ", null);
                int width = bitmapB.getWidth();
                int height = bitmapB.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                i17 = i18;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(width));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/share/JsApiShareTimeline", "getImageBufferFromPkg", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/service/AppBrandServiceWC;)[B", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                str = strOptString4;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/share/JsApiShareTimeline", "getImageBufferFromPkg", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/service/AppBrandServiceWC;)[B", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawBitmap(bitmapB, 0.0f, 0.0f, (Paint) null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeline", "bitmap recycle %s", bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
                bitmapB.recycle();
                bArr = byteArray;
            }
            int length = bArr.length;
            if (bArr.length > 0) {
                intent.putExtra("Ksnsupload_imgbuf", bArr);
            } else {
                intent.putExtra("Ksnsupload_imgurl", appBrandInitConfigWCA0.f72850f);
            }
        }
        String str4 = strOptString3;
        if (vt0.h.f385975a.b(null, appId)) {
            intent.putExtra("Ksnsupload_type", 34);
            intent.putExtra("ksnsis_appbrand", false);
            intent.putExtra("ksnsis_gamesharecard", true);
            intent.putExtra("Ksnsupload_appid", "wx62d9035fd4fd2059");
            AppBrandCustomLoadingConfig appBrandCustomLoadingConfig = appBrandInitConfigWCA0.f28805u1;
            if (appBrandCustomLoadingConfig != null) {
                intent.putExtra("ksnsUpload_gameShareLiteGameInfo", appBrandCustomLoadingConfig.f72776e);
            }
            z16 = true;
            intent.putExtra("ksnsUpload_gameShareAppBrandPriority", jSONObject.optInt("appBrandPriority", 1));
        } else {
            z16 = true;
        }
        String strA = nt0.k2.a("wxapp_" + appId + strOptString2);
        nt0.k2.d().c(strA, z16).i("prePublishId", "wxapp_" + appId + strOptString2);
        intent.putExtra("reportSessionId", strA);
        ue.h.a(activityP0).f(new c1(this, activityP0, appId, strOptString2, c0Var, i16, appBrandInitConfigWCA0, string, m2Var, str3, str4, i17, str));
        oq4.l.o(activityP0, "sns", ".ui.SnsUploadUI", intent, this.f78227g, false);
    }
}
