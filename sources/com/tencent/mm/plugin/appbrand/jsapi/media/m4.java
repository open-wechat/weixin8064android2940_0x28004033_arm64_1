package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.sdk.platformtools.BackwardSupportUtil$ExifHelper$LatLongData;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.e8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wxmm.v2helper;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
final class m4 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: i */
    private static final int f77083i = 1;

    /* renamed from: m */
    private static final int f77084m = 2;

    /* renamed from: d */
    JsApiChooseMultiMedia$ChooseRequest f77085d;

    /* renamed from: e */
    JsApiChooseMultiMedia$ChooseResult f77086e = new JsApiChooseMultiMedia$ChooseResult();

    /* renamed from: f */
    int f77087f = 7;

    /* renamed from: g */
    private com.tencent.mm.ui.widget.dialog.r3 f77088g;

    /* renamed from: h */
    private DialogInterface.OnCancelListener f77089h;

    private m4() {
    }

    private void A() {
        boolean z16;
        getActivityContext().mmSetOnActivityResultCallback(this);
        JsApiChooseMultiMedia$ChooseRequest jsApiChooseMultiMedia$ChooseRequest = this.f77085d;
        int i16 = jsApiChooseMultiMedia$ChooseRequest.f76831r;
        int i17 = 0;
        if (i16 == 1) {
            z16 = true;
        } else if (i16 == 2) {
            z16 = false;
            i = 1;
        } else {
            i = i16 == 3 ? 2 : 3;
            z16 = false;
        }
        boolean z17 = jsApiChooseMultiMedia$ChooseRequest.f76826m;
        if (z17 && jsApiChooseMultiMedia$ChooseRequest.f76827n) {
            Intent intentG = G();
            intentG.putExtra("query_media_type", i);
            intentG.putExtra("key_can_select_video_and_pic", z16);
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            MMActivity activityContext = getActivityContext();
            int i18 = this.f77085d.f76821e;
            int i19 = this.f77087f;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.d(activityContext, 1, i18, i19, intentG);
            return;
        }
        if (jsApiChooseMultiMedia$ChooseRequest.f76827n) {
            Intent intentG2 = G();
            intentG2.putExtra("show_header_view", false);
            intentG2.putExtra("query_media_type", i);
            intentG2.putExtra("key_can_select_video_and_pic", z16);
            j70.o oVar2 = (j70.o) bv4.n0.c(j70.o.class);
            MMActivity activityContext2 = getActivityContext();
            int i26 = this.f77085d.f76821e;
            int i27 = this.f77087f;
            ((i70.e) oVar2).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.d(activityContext2, 1, i26, i27, intentG2);
            return;
        }
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "unknown scene, ignore this request", null);
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult = this.f77086e;
            jsApiChooseMultiMedia$ChooseResult.f76833d = -2;
            finishProcess(jsApiChooseMultiMedia$ChooseResult);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("album_business_bubble_media_by_coordinate_latitude", this.f77085d.f76823g);
        intent.putExtra("album_business_bubble_media_by_coordinate_longitude", this.f77085d.f76822f);
        JsApiChooseMultiMedia$ChooseRequest jsApiChooseMultiMedia$ChooseRequest2 = this.f77085d;
        boolean z18 = jsApiChooseMultiMedia$ChooseRequest2.f76829p;
        if (z18 && !jsApiChooseMultiMedia$ChooseRequest2.f76830q) {
            i17 = 1;
        } else if (jsApiChooseMultiMedia$ChooseRequest2.f76830q && !z18) {
            i17 = 2;
        }
        intent.putExtra("KEY_SIGHT_PARAMS", z(i17));
        j70.o oVar3 = (j70.o) bv4.n0.c(j70.o.class);
        MMActivity activityContext3 = getActivityContext();
        ((i70.e) oVar3).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.i(activityContext3, 2, intent, 7, i17);
    }

    private boolean B() {
        return x8.w(getActivityContext()) > 200;
    }

    public static String C(String str, long j16, int i16, int i17, String str2, String str3) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "image");
            jSONObject.put("tempFilePath", str);
            jSONObject.put("size", j16);
            jSONObject.put("width", i16);
            jSONObject.put("height", i17);
            jSONObject.put("orientation", str2);
            jSONObject.put("mark", str3);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "camera");
            jSONArray.put(jSONObject);
            String string = jSONArray.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "parseImageItemToJson, res: %s.", string);
            return string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMultiMedia", e16, "", new Object[0]);
            return "";
        }
    }

    public static String D(String str, long j16, int i16, int i17, int i18, String str2, String str3) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "parseImageItemToJson()", null);
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "video");
            jSONObject.put("tempFilePath", str);
            jSONObject.put("size", j16);
            jSONObject.put("width", i16);
            jSONObject.put("height", i17);
            jSONObject.put("duration", i18);
            jSONObject.put("thumbTempFilePath", str2);
            jSONObject.put("mark", str3);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "camera");
            jSONArray.put(jSONObject);
            return jSONArray.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMultiMedia", e16, "", new Object[0]);
            return "";
        }
    }

    private static String E(String str) throws Throwable {
        int[] iArr = new int[2];
        y(str, iArr, false);
        int i16 = iArr[0];
        int i17 = iArr[1];
        String str2 = vj0.b.m() + "microMsg." + System.currentTimeMillis() + ".mp4";
        VideoTransPara videoTransParaGa = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).ga();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((v40.y) bv4.n0.c(v40.y.class)).getClass();
        om0.a1.f320671a.a(str, str2, i16, i17, videoTransParaGa.f66756g, videoTransParaGa.f66755f, videoTransParaGa.D, videoTransParaGa.E, new l4(countDownLatch)).b();
        try {
            countDownLatch.await();
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "latch await exception, %s.", e16.getMessage());
        }
        return str2;
    }

    private static Point F(int i16, int i17, int i18, int i19) {
        int iMin;
        int i26;
        if (i16 <= i18 && i17 <= i19) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "calc scale, small or equal to spec size", null);
            return null;
        }
        int iMax = Math.max(i16, i17);
        int iMin2 = Math.min(i16, i17);
        int iMax2 = Math.max(i18, i19);
        int iMin3 = Math.min(i18, i19);
        if (iMax % 16 == 0 && Math.abs(iMax - iMax2) < 16 && iMin2 % 16 == 0 && Math.abs(iMin2 - iMin3) < 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "calc scale, same len divide by 16, no need scale", null);
            return null;
        }
        int i27 = iMax / 2;
        int i28 = iMin2 / 2;
        if (i27 % 16 == 0 && Math.abs(i27 - iMax2) < 16 && i28 % 16 == 0 && Math.abs(i28 - iMin3) < 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "calc scale, double ratio divide by 16", null);
            int i29 = i16 / 2;
            int i36 = i17 / 2;
            if (i29 % 2 != 0) {
                i29++;
            }
            if (i36 % 2 != 0) {
                i36++;
            }
            return new Point(i29, i36);
        }
        Point point = new Point();
        if (i16 < i17) {
            iMin = Math.min(i18, i19);
            i26 = (int) (i17 / ((i16 * 1.0d) / iMin));
        } else {
            int iMin4 = Math.min(i18, i19);
            iMin = (int) (i16 / ((i17 * 1.0d) / iMin4));
            i26 = iMin4;
        }
        if (i26 % 2 != 0) {
            i26++;
        }
        if (iMin % 2 != 0) {
            iMin++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "calc scale, outputsize: %s %s", Integer.valueOf(iMin), Integer.valueOf(i26));
        point.x = iMin;
        point.y = i26;
        return point;
    }

    private Intent G() {
        Intent intent = new Intent();
        intent.putExtra("album_business_tag", "album_business_bubble_media_by_coordinate");
        intent.putExtra("album_video_max_duration", this.f77085d.f76828o);
        intent.putExtra("album_business_bubble_media_by_coordinate_distance", this.f77085d.f76825i);
        intent.putExtra("album_business_bubble_media_by_coordinate_latitude", this.f77085d.f76823g);
        intent.putExtra("album_business_bubble_media_by_coordinate_longitude", this.f77085d.f76822f);
        intent.putExtra("album_business_bubble_media_by_coordinate_posname", this.f77085d.f76824h);
        intent.putExtra("query_media_type", 3);
        intent.putExtra("send_btn_string", getString(R.string.ww));
        intent.putExtra("gallery_report_tag", 18);
        return intent;
    }

    private boolean H(List<String> list) {
        if (x8.L0(list)) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Exif.fromFile(it.next()).getOrientationInDegree() != 0) {
                return true;
            }
        }
        return false;
    }

    private void I() {
        this.f77089h = new k4(this);
        this.f77088g = tw4.e1.P(getActivityContext(), getString(R.string.yv), getString(R.string.kd), true, true, this.f77089h);
    }

    public String r(String str) {
        if (!TextUtils.isEmpty(str)) {
            AppBrandLocalMediaObject appBrandLocalMediaObjectB = AppBrandLocalMediaObjectManager.b(this.f77085d.f76820d, str, null, true);
            if (appBrandLocalMediaObjectB != null && !x8.K0(appBrandLocalMediaObjectB.f71700d)) {
                return appBrandLocalMediaObjectB.f71700d;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "addThumbItem error, localId is null", null);
        }
        return "";
    }

    public AppBrandLocalVideoObject s(String str, boolean z16) throws Throwable {
        fo.d dVar;
        if (z16) {
            try {
                str = E(str);
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "addVideoItem, remux failed, exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            }
        }
        try {
            dVar = new fo.d();
            dVar.setDataSource(str);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "addVideoItem, MetaDataRetriever setDataSource failed, e = %s", e17);
            dVar = null;
        }
        if (dVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "addVideoItem, null meta data", null);
            return null;
        }
        int iO = x8.O(dVar.extractMetadata(18), 0);
        int iO2 = x8.O(dVar.extractMetadata(19), 0);
        int iO3 = x8.O(dVar.extractMetadata(9), 0);
        if ("90".equals(dVar.extractMetadata(24)) && iO > iO2) {
            iO2 = iO;
            iO = iO2;
        }
        try {
            dVar.release();
        } catch (IOException unused) {
        }
        AppBrandLocalVideoObject appBrandLocalVideoObject = (AppBrandLocalVideoObject) AppBrandLocalMediaObjectManager.c(this.f77085d.f76820d, str, AppBrandLocalVideoObject.class, "mp4", false);
        if (appBrandLocalVideoObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "attachVideo error, return null", null);
            return null;
        }
        appBrandLocalVideoObject.f71710n = (iO3 + 500) / 1000;
        appBrandLocalVideoObject.f71712p = iO;
        appBrandLocalVideoObject.f71713q = iO2;
        appBrandLocalVideoObject.f71711o = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "addVideoItem, return %s", appBrandLocalVideoObject);
        return appBrandLocalVideoObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String t(java.lang.String r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.JsApiChooseMultiMedia"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = vj0.b.m()
            r1.append(r2)
            java.lang.String r2 = "microMsg."
            r1.append(r2)
            long r2 = java.lang.System.currentTimeMillis()
            r1.append(r2)
            java.lang.String r2 = ".jpg"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 1
            java.lang.String r1 = com.tencent.mm.vfs.w6.i(r1, r2)
            r2 = 0
            android.graphics.Bitmap r3 = com.tencent.mm.graphics.e.c(r11)     // Catch: java.lang.Exception -> L2e java.lang.NullPointerException -> L42 java.lang.OutOfMemoryError -> L5a
            goto L7d
        L2e:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "doCompressImage, decode bmp e "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
        L40:
            r3 = r2
            goto L7d
        L42:
            android.graphics.Bitmap r3 = com.tencent.mm.sdk.platformtools.x.F(r11, r2)     // Catch: java.lang.Exception -> L47
            goto L7d
        L47:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "doCompressImage, decode bmp npe retry, e "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
            goto L40
        L5a:
            java.lang.String r3 = "doCompressImage, decode bmp oom"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
            android.graphics.Bitmap r3 = com.tencent.mm.sdk.platformtools.x.F(r11, r2)     // Catch: java.lang.Exception -> L64 java.lang.OutOfMemoryError -> L77
            goto L7d
        L64:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "doCompressImage, decode bmp oom retry, e "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
            goto L40
        L77:
            java.lang.String r3 = "doCompressImage, decode bmp oom retry, oom again"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
            goto L40
        L7d:
            if (r3 != 0) goto L85
            java.lang.String r11 = "doCompressImage, decode bmp return null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r11, r2)
            return r2
        L85:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = java.lang.System.currentTimeMillis()
            r4 = -1
            r5 = 70
            boolean r9 = com.tencent.mm.plugin.appbrand.utils.e0.a(r1, r11, r4, r4, r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r9)
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r2
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            long r5 = com.tencent.mm.vfs.w6.l(r11)
            java.lang.Long r6 = java.lang.Long.valueOf(r5)
            long r7 = com.tencent.mm.vfs.w6.l(r1)
            java.lang.Long r8 = java.lang.Long.valueOf(r7)
            r3 = r4
            r4 = r2
            r5 = r11
            r7 = r1
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r4, r5, r6, r7, r8}
            java.lang.String r3 = "doCompressImage, ret = %b, cost = %d, %s (%d) -> %s (%d)"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r2)
            if (r9 == 0) goto Lbf
            r11 = r1
        Lbf:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.m4.t(java.lang.String):java.lang.String");
    }

    public String u(String str) throws IOException {
        String str2;
        if (x8.K0(str)) {
            return "";
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            return "";
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        String strSubstring2 = (TextUtils.isEmpty(strSubstring) || !strSubstring.contains(".")) ? null : strSubstring.substring(0, strSubstring.lastIndexOf("."));
        if (TextUtils.isEmpty(strSubstring2)) {
            str2 = vj0.b.m() + ("microMsg_" + System.currentTimeMillis()) + ".jpeg";
        } else if (vj0.b.m() == null || !vj0.b.m().endsWith("/")) {
            str2 = vj0.b.m() + "/" + strSubstring2 + System.currentTimeMillis() + ".jpeg";
        } else {
            str2 = vj0.b.m() + strSubstring2 + System.currentTimeMillis() + ".jpeg";
        }
        com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(str2);
        String str4 = z7VarA2.f199965f;
        if (str4 != null) {
            String strK2 = e8.k(str4, false, false);
            if (!str4.equals(strK2)) {
                z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        if (z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "file is exist for path:%s!", str2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "file not exist for path:%s! create it!", str2);
            Bitmap bitmapZ = com.tencent.mm.sdk.platformtools.x.z(str, 2, -1);
            if (bitmapZ == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "createVideoThumbnail bitmap fail for path:%s!", str2);
                return "";
            }
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapZ, 80, Bitmap.CompressFormat.JPEG, str2, true);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "saveBitmapToImage exist IOException:" + e16.getMessage(), null);
            }
        }
        return str2;
    }

    public String v(String str) {
        int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
        if (orientationInDegree != 0) {
            int i16 = orientationInDegree % v2helper.VOIP_ENC_HEIGHT_LV1;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
                if (bitmapD == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "rotate image, get null bmp", null);
                    return str;
                }
                Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapD, i16);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(vj0.b.m());
                sb6.append("microMsg.tmp.");
                sb6.append(System.currentTimeMillis());
                sb6.append(qd.a.d(options) ? ResourcesUtils.JPG : ".png");
                String string = sb6.toString();
                try {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 80, qd.a.d(options) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, string, true);
                    if (qd.a.d(options)) {
                        u31.d.b(str, string);
                    }
                    return string;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "rotate image, exception occurred when saving | %s", e16);
                    com.tencent.mm.vfs.w6.h(string);
                }
            } catch (NullPointerException | OutOfMemoryError unused) {
            }
        }
        return str;
    }

    public String w(long j16, double d16) {
        String str;
        String str2 = j16 + "";
        if (d16 < 0.0d) {
            str = str2 + "00";
        } else if (d16 <= 20.0d) {
            str = str2 + "99";
        } else if (d16 <= 40.0d) {
            str = str2 + "97";
        } else if (d16 <= 60.0d) {
            str = str2 + "95";
        } else if (d16 <= 80.0d) {
            str = str2 + "93";
        } else if (d16 <= 100.0d) {
            str = str2 + "91";
        } else if (d16 <= 120.0d) {
            str = str2 + "89";
        } else if (d16 <= 140.0d) {
            str = str2 + "87";
        } else if (d16 <= 160.0d) {
            str = str2 + "85";
        } else if (d16 <= 180.0d) {
            str = str2 + "83";
        } else if (d16 <= 200.0d) {
            str = str2 + "81";
        } else if (d16 <= 250.0d) {
            str = str2 + "76";
        } else if (d16 <= 300.0d) {
            str = str2 + "71";
        } else if (d16 <= 350.0d) {
            str = str2 + "66";
        } else if (d16 <= 400.0d) {
            str = str2 + "61";
        } else if (d16 <= 450.0d) {
            str = str2 + "56";
        } else if (d16 <= 500.0d) {
            str = str2 + "51";
        } else if (d16 <= 1000.0d) {
            str = str2 + "20";
        } else {
            str = str2 + PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT;
        }
        if (!this.f77085d.f76832s) {
            return str;
        }
        return j16 + "01";
    }

    public BackwardSupportUtil$ExifHelper$LatLongData x() {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e() + "_locCache", 0).getString("locStr", null);
        if (string != null) {
            String[] strArrSplit = string.split(",");
            return new BackwardSupportUtil$ExifHelper$LatLongData(x8.O(strArrSplit[0], 0) / 1000000.0f, x8.O(strArrSplit[1], 0) / 1000000.0f);
        }
        String str = (String) rg0.j1.u().d().l(67591, null);
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "lbs location is null, no cached data!", null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "location get error!", null);
            return null;
        }
        try {
            String[] strArrSplit2 = str.split(",");
            Integer.valueOf(strArrSplit2[0]).intValue();
            Integer.valueOf(strArrSplit2[1]).intValue();
            return new BackwardSupportUtil$ExifHelper$LatLongData(Integer.valueOf(strArrSplit2[2]).intValue() / 1000000.0f, Integer.valueOf(strArrSplit2[3]).intValue() / 1000000.0f);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "getCurrentGPSData parse value error.", e16);
            return null;
        }
    }

    private static void y(String str, int[] iArr, boolean z16) throws Throwable {
        fo.d dVar;
        fo.d dVar2 = null;
        try {
            dVar = new fo.d();
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            dVar.setDataSource(str);
            int iO = x8.O(dVar.extractMetadata(18), 0);
            int iO2 = x8.O(dVar.extractMetadata(19), 0);
            if (z16 && "90".equals(dVar.extractMetadata(24)) && iO > iO2) {
                iO2 = iO;
                iO = iO2;
            }
            iArr[0] = iO;
            iArr[1] = iO2;
            VideoTransPara videoTransParaGa = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).ga();
            Point pointF = F(iO, iO2, videoTransParaGa.f66753d, videoTransParaGa.f66754e);
            if (pointF != null) {
                iArr[0] = pointF.x;
                iArr[1] = pointF.y;
            }
            int i16 = iArr[0];
            int i17 = iArr[1];
            try {
                dVar.release();
            } catch (IOException unused) {
            }
        } catch (Throwable th7) {
            th = th7;
            dVar2 = dVar;
            if (dVar2 != null) {
                try {
                    dVar2.release();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private SightParams z(int i16) {
        SightParams sightParams = new SightParams(7, 1);
        sightParams.f140014d = i16;
        sightParams.f140016f.f66757h = this.f77085d.f76828o;
        return sightParams;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        this.f77085d = (JsApiChooseMultiMedia$ChooseRequest) appBrandProxyUIProcessTask$ProcessRequest;
        if (!B()) {
            tw4.u7.makeText(getActivityContext(), getString(R.string.kb), 1).show();
        }
        A();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == 0) {
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult = this.f77086e;
            jsApiChooseMultiMedia$ChooseResult.f76833d = 0;
            finishProcess(jsApiChooseMultiMedia$ChooseResult);
            return;
        }
        double doubleExtra = intent != null ? intent.getDoubleExtra("longitude", 181.0d) : 181.0d;
        double doubleExtra2 = intent != null ? intent.getDoubleExtra("latitude", 91.0d) : 91.0d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "requestCode: %d.", Integer.valueOf(i16));
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "REQUEST_CODE_GALLERY", null);
            if (intent == null) {
                JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult2 = this.f77086e;
                jsApiChooseMultiMedia$ChooseResult2.f76833d = 0;
                finishProcess(jsApiChooseMultiMedia$ChooseResult2);
                return;
            } else {
                List<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_video_list");
                boolean booleanExtra = intent.getBooleanExtra("CropImage_Compress_Img", false);
                I();
                zc1.k0.a().postToWorker(new h4(this, stringArrayListExtra, doubleExtra2, doubleExtra, booleanExtra, !booleanExtra && H(stringArrayListExtra), stringArrayListExtra2));
                return;
            }
        }
        if (i16 != 2) {
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult3 = this.f77086e;
            jsApiChooseMultiMedia$ChooseResult3.f76833d = -2;
            finishProcess(jsApiChooseMultiMedia$ChooseResult3);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "REQUEST_CODE_TAKE_MEDIA_CAMERA", null);
        if (intent == null) {
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult4 = this.f77086e;
            jsApiChooseMultiMedia$ChooseResult4.f76833d = 0;
            finishProcess(jsApiChooseMultiMedia$ChooseResult4);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "data is valid!", null);
        SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
        if (sightCaptureResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "sight capture result is null!", null);
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult5 = this.f77086e;
            jsApiChooseMultiMedia$ChooseResult5.f76833d = -2;
            finishProcess(jsApiChooseMultiMedia$ChooseResult5);
            return;
        }
        if (!sightCaptureResult.f140004e) {
            String str = sightCaptureResult.f140006g;
            if (!x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "mVideoFilePath:%s", str);
                I();
                zc1.k0.a().postToWorker(new j4(this, str, doubleExtra2, doubleExtra));
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "mVideoFilePath is null", null);
                JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult6 = this.f77086e;
                jsApiChooseMultiMedia$ChooseResult6.f76833d = -2;
                finishProcess(jsApiChooseMultiMedia$ChooseResult6);
                return;
            }
        }
        String str2 = sightCaptureResult.f140012p;
        if (x8.K0(str2) || !com.tencent.mm.vfs.w6.k(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "picture_picturePath file is not exist! path:%s", str2);
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult7 = this.f77086e;
            jsApiChooseMultiMedia$ChooseResult7.f76833d = -2;
            finishProcess(jsApiChooseMultiMedia$ChooseResult7);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "filePath:%s", str2);
        boolean booleanExtra2 = intent.getBooleanExtra("CropImage_Compress_Img", false);
        I();
        zc1.k0.a().postToWorker(new i4(this, booleanExtra2, str2, doubleExtra2, doubleExtra));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void onProcessInterrupted() {
        super.onProcessInterrupted();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f77088g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f77088g = null;
        }
    }
}
