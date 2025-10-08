package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f175195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f175197f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f175198g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175199h;

    public o3(y0 y0Var, ArrayList arrayList, String str, ArrayList arrayList2, Intent intent) {
        this.f175199h = y0Var;
        this.f175195d = arrayList;
        this.f175196e = str;
        this.f175197f = arrayList2;
        this.f175198g = intent;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Iterator it = this.f175195d.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder();
            String str2 = this.f175196e;
            sb6.append(str2);
            sb6.append("microMsg.image.");
            sb6.append(jCurrentTimeMillis);
            sb6.append(".");
            sb6.append(str.hashCode() & 65535);
            String string = sb6.toString();
            String str3 = str2 + "microMsg.thumb." + jCurrentTimeMillis + "." + (str.hashCode() & 65535);
            y0 y0Var = this.f175199h;
            y0Var.getClass();
            if ((com.tencent.mm.sdk.platformtools.x8.K0(str) || Exif.fromFile(str).getOrientationInDegree() == 0) ? false : true) {
                y0Var.getClass();
                int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
                if (orientationInDegree != 0) {
                    int i16 = orientationInDegree % v2helper.VOIP_ENC_HEIGHT_LV1;
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
                        if (bitmapD == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "rotate image, get null bmp", null);
                        } else {
                            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapD, i16);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doRotate, dstPath : %s", string);
                            try {
                                com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 80, qd.a.d(options) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, string, true);
                                if (qd.a.d(options)) {
                                    u31.d.b(str, string);
                                }
                                str = string;
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "rotate image, exception occurred when saving | %s", e16);
                                com.tencent.mm.vfs.w6.h(string);
                            }
                        }
                    } catch (NullPointerException | OutOfMemoryError unused) {
                    }
                }
            } else if (com.tencent.mm.vfs.w6.d(str, string, false) > 0) {
                str = string;
            }
            WebViewJSSDKFileItem webViewJSSDKFileItemE = com.tencent.mm.plugin.webview.model.h4.e(str, str3);
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
            webViewJSSDKFileItemE.f172712p = optionsJ0.outWidth;
            webViewJSSDKFileItemE.f172713q = optionsJ0.outHeight;
            ((WebViewJSSDKImageItem) webViewJSSDKFileItemE).f172719w = com.tencent.mm.sdk.platformtools.y1.c(str);
            String str4 = webViewJSSDKFileItemE.f172704e;
            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemE);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "now filepath is : %s, local id is : %s", str, str4);
            this.f175197f.add(str4);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new n3(this));
    }
}
