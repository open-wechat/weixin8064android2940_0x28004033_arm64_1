package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f131290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f131291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f131292f;

    public l(m mVar, ArrayList arrayList, Intent intent) {
        this.f131292f = mVar;
        this.f131290d = arrayList;
        this.f131291e = intent;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        o oVar = this.f131292f.f131301f;
        String str = o.f131306g;
        oVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f131290d.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder();
            String str3 = o.f131306g;
            sb6.append(str3);
            sb6.append("microMsg.image.");
            sb6.append(jCurrentTimeMillis);
            sb6.append(".");
            sb6.append(str2.hashCode() & 65535);
            String string = sb6.toString();
            String str4 = str3 + "microMsg.thumb." + jCurrentTimeMillis + "." + (str2.hashCode() & 65535);
            if ((x8.K0(str2) || Exif.fromFile(str2).getOrientationInDegree() == 0) ? false : true) {
                int orientationInDegree = Exif.fromFile(str2).getOrientationInDegree();
                if (orientationInDegree != 0) {
                    int i16 = orientationInDegree % v2helper.VOIP_ENC_HEIGHT_LV1;
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        Bitmap bitmapD = com.tencent.mm.graphics.e.d(str2, options);
                        if (bitmapD == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseHaowanMedia", "rotate image, get null bmp", null);
                        } else {
                            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapD, i16);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseHaowanMedia", "doRotate, dstPath : %s", string);
                            try {
                                com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 80, qd.a.d(options) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, string, true);
                                if (qd.a.d(options)) {
                                    u31.d.b(str2, string);
                                }
                                str2 = string;
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseHaowanMedia", "rotate image, exception occurred when saving | %s", e16);
                                w6.h(string);
                            }
                        }
                    } catch (NullPointerException | OutOfMemoryError unused) {
                    }
                }
            } else if (w6.d(str2, string, false) > 0) {
                str2 = string;
            }
            WebViewJSSDKFileItem webViewJSSDKFileItemE = com.tencent.mm.plugin.webview.model.h4.e(str2, str4);
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str2);
            webViewJSSDKFileItemE.f172712p = optionsJ0.outWidth;
            webViewJSSDKFileItemE.f172713q = optionsJ0.outHeight;
            ((WebViewJSSDKImageItem) webViewJSSDKFileItemE).f172719w = com.tencent.mm.sdk.platformtools.y1.c(str2);
            String str5 = webViewJSSDKFileItemE.f172704e;
            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemE);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseHaowanMedia", "now filepath is : %s, local id is : %s", str2, str5);
            arrayList.add(str5);
        }
        String strA = com.tencent.mm.plugin.webview.model.j5.a(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseHaowanMedia", "after parse to json data : %s", strA);
        com.tencent.mm.sdk.platformtools.x3.h(new k(this, strA));
    }
}
