package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.e8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONStringer;

/* loaded from: classes10.dex */
final class w3 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: e */
    private JsApiChooseMedia$ChooseRequest f77259e;

    /* renamed from: f */
    private String f77260f;

    /* renamed from: g */
    private String f77261g;

    /* renamed from: h */
    private com.tencent.mm.ui.widget.dialog.r3 f77262h;

    /* renamed from: i */
    private DialogInterface.OnCancelListener f77263i;

    /* renamed from: m */
    int f77264m;

    /* renamed from: d */
    private JsApiChooseMedia$ChooseResult f77258d = new JsApiChooseMedia$ChooseResult();

    /* renamed from: n */
    private int f77265n = -1;

    private w3() {
    }

    public String N() {
        if (!TextUtils.isEmpty(this.f77261g)) {
            AppBrandLocalMediaObject appBrandLocalMediaObjectB = AppBrandLocalMediaObjectManager.b(this.f77259e.f76804d, this.f77261g, null, true);
            if (appBrandLocalMediaObjectB != null && !x8.K0(appBrandLocalMediaObjectB.f71700d)) {
                return appBrandLocalMediaObjectB.f71700d;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addThumbItem error, localId is null", null);
        }
        return "";
    }

    public AppBrandLocalVideoObject O(String str, boolean z16) throws IOException {
        fo.d dVar;
        if (z16) {
            try {
                str = p7.e(str);
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addVideoItem, remux failed, exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            }
        }
        try {
            dVar = new fo.d();
            dVar.setDataSource(str);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addVideoItem, MetaDataRetriever setDataSource failed, e = %s", e17);
            dVar = null;
        }
        if (dVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addVideoItem, null meta data", null);
            return null;
        }
        int iO = x8.O(dVar.extractMetadata(18), 0);
        int iO2 = x8.O(dVar.extractMetadata(19), 0);
        int iO3 = x8.O(dVar.extractMetadata(9), 0);
        int iO4 = x8.O(dVar.extractMetadata(24), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "outputWidth:%d, outputHeight:%d, rotation:%d", Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(iO4));
        if (iO4 == 90 || iO4 == 270) {
            iO2 = iO;
            iO = iO2;
        }
        try {
            dVar.release();
        } catch (IOException unused) {
        }
        AppBrandLocalVideoObject appBrandLocalVideoObject = (AppBrandLocalVideoObject) AppBrandLocalMediaObjectManager.c(this.f77259e.f76804d, str, AppBrandLocalVideoObject.class, "mp4", false);
        if (appBrandLocalVideoObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "attachVideo error, return null", null);
            return null;
        }
        appBrandLocalVideoObject.f71710n = (iO3 + 500) / 1000;
        appBrandLocalVideoObject.f71712p = iO;
        appBrandLocalVideoObject.f71713q = iO2;
        appBrandLocalVideoObject.f71711o = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "addVideoItem, return %s", appBrandLocalVideoObject);
        return appBrandLocalVideoObject;
    }

    private void P() {
        boolean z16;
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMediaFromAlbum", null);
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f77259e;
        boolean z17 = jsApiChooseMedia$ChooseRequest.f76815r;
        int i17 = 3;
        if (jsApiChooseMedia$ChooseRequest.f76809i || ((z16 = jsApiChooseMedia$ChooseRequest.f76807g) && jsApiChooseMedia$ChooseRequest.f76808h)) {
            i16 = i17;
        } else if (z16) {
            i16 = 1;
        } else {
            if (jsApiChooseMedia$ChooseRequest.f76808h) {
                i17 = 2;
            }
            i16 = i17;
        }
        Intent intent = new Intent();
        if (!this.f77259e.f76809i) {
            intent.putExtra("key_can_select_video_and_pic", true);
        }
        intent.putExtra("key_send_raw_image", !this.f77259e.f76814q);
        intent.putExtra("key_force_show_raw_image_button", z17);
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest2 = this.f77259e;
        intent.putExtra("key_is_raw_image_button_disable", jsApiChooseMedia$ChooseRequest2.f76815r && !jsApiChooseMedia$ChooseRequest2.f76814q);
        intent.putExtra("gallery_report_tag", 16);
        intent.putExtra("album_video_max_duration", 86400);
        intent.putExtra("album_business_tag", "album_business_bubble_media_by_jsapi_choosevideo");
        if (this.f77259e.f76813p) {
            intent.putExtra("Gallery_LivePhoto_Need_Query", true);
        }
        yt4.g0 g0VarAa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).aa(this.f77259e.f76816s);
        if (g0VarAa != null) {
            intent.putExtra("album_business_by_real_scene", g0VarAa.f439616d);
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        MMActivity activityContext = getActivityContext();
        int i18 = this.f77259e.f76812o;
        int i19 = this.f77264m;
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.c(activityContext, 8, i18, i19, i16, false, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Q() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.w3.Q():void");
    }

    private static List<String> S(List<GalleryItem$MediaItem> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (GalleryItem$MediaItem galleryItem$MediaItem : list) {
            if (galleryItem$MediaItem.getType() == 6) {
                arrayList.add(galleryItem$MediaItem.n());
            } else {
                arrayList.add(galleryItem$MediaItem.f130043d);
            }
        }
        return arrayList;
    }

    public void T(String str) throws IOException {
        com.tencent.mm.vfs.r6 r6Var;
        if (TextUtils.isEmpty(this.f77261g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mThumbFilePath is empty!", null);
            r6Var = null;
        } else {
            r6Var = new com.tencent.mm.vfs.r6(this.f77261g);
        }
        if (r6Var != null && r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "file is exist!, path:%s", this.f77261g);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "file == null or file not exist for path:%s!", this.f77261g);
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        String strSubstring2 = (TextUtils.isEmpty(strSubstring) || !strSubstring.contains(".")) ? null : strSubstring.substring(0, strSubstring.lastIndexOf("."));
        String strL = vj0.b.L();
        if (TextUtils.isEmpty(strSubstring2)) {
            this.f77261g = com.tencent.mm.vfs.w6.i(strL + ("microMsg_" + System.currentTimeMillis()) + ".jpeg", true);
        } else if (strL == null || !strL.endsWith("/")) {
            this.f77261g = com.tencent.mm.vfs.w6.i(strL + "/" + strSubstring2 + ".jpeg", true);
        } else {
            this.f77261g = com.tencent.mm.vfs.w6.i(strL + strSubstring2 + ".jpeg", true);
        }
        com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(this.f77261g);
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = e8.k(str3, false, false);
            if (!str3.equals(strK2)) {
                z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "file is exist for path:%s!", this.f77261g);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "file not exist for path:%s!", this.f77261g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "create new thumb path:%s!", this.f77261g);
        Bitmap bitmapZ = com.tencent.mm.sdk.platformtools.x.z(str, 1, -1);
        if (bitmapZ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "createVideoThumbnail bitmap fail for path:%s!", this.f77261g);
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmapZ, 30, Bitmap.CompressFormat.JPEG, this.f77261g, true);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "saveBitmapToImage exist IOException:" + e16.getMessage(), null);
        }
    }

    public AppBrandLocalVideoObject U(String str, boolean z16, GalleryItem$MediaItem galleryItem$MediaItem, boolean z17) {
        String str2;
        if (z16 && galleryItem$MediaItem != null) {
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) galleryItem$MediaItem;
            if (galleryItem$LivePhotoMediaItem.C == 1) {
                str2 = galleryItem$LivePhotoMediaItem.f130043d;
            } else {
                str2 = vj0.b.L() + "microMsg." + System.currentTimeMillis() + ".mp4";
                if (!((br.q) ((vj.u7) bv4.n0.c(vj.u7.class))).da(galleryItem$LivePhotoMediaItem.f130047h, str2, str).f438078a.f438063a) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parse failed: %s", str);
                    return null;
                }
            }
            String strI = com.tencent.mm.vfs.w6.i(str2, false);
            if (!x8.K0(strI)) {
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strI);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                    return O(strI, z17);
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "take live photo local failed, path:%s", str);
            }
        }
        return null;
    }

    private SightParams V(int i16) {
        String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        this.f77260f = com.tencent.mm.vfs.w6.i(vj0.b.L() + "microMsg." + str + ".mp4", false);
        this.f77261g = com.tencent.mm.vfs.w6.i(vj0.b.L() + "microMsg." + str + ".jpeg", true);
        int i17 = this.f77259e.f76811n;
        SightParams sightParams = new SightParams(3, 1);
        sightParams.f140015e = this.f77259e.f76810m ? 1 : 2;
        sightParams.f140014d = i16;
        if (sightParams.f140016f == null) {
            sightParams.f140016f = new VideoTransPara();
        }
        sightParams.f140016f.f66757h = i17;
        sightParams.f140023p = false;
        sightParams.a(str, this.f77260f, this.f77261g, vj0.b.L());
        return sightParams;
    }

    private void W() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "goVideo", null);
        getActivityContext().mmSetOnActivityResultCallback(this);
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f77259e;
        if (jsApiChooseMedia$ChooseRequest.f76805e) {
            P();
        } else {
            if (jsApiChooseMedia$ChooseRequest.f76806f) {
                Q();
                return;
            }
            this.f77258d.f76817d = -2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parameter is invalid, fail and finish process", null);
            finishProcess(this.f77258d);
        }
    }

    public void X(String str, String str2) {
        String strI = com.tencent.mm.vfs.w6.i(str, false);
        this.f77260f = strI;
        if (x8.K0(strI)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mVideoFilePath is null", null);
            JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult = this.f77258d;
            jsApiChooseMedia$ChooseResult.f76817d = -2;
            finishProcess(jsApiChooseMedia$ChooseResult);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "mVideoFilePath:%s", this.f77260f);
        if (!b0(this.f77261g) && b0(str2)) {
            this.f77261g = com.tencent.mm.vfs.w6.i(str2, true);
        }
        f0(R.string.kc);
        zc1.k0.a().postToWorker(new u3(this));
    }

    public void Y(String str, Intent intent) {
        boolean z16 = false;
        String imageFile = com.tencent.mm.vfs.w6.i(str, false);
        if (x8.K0(imageFile)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "picture_picturePath file is not exist! path:%s", imageFile);
            JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult = this.f77258d;
            jsApiChooseMedia$ChooseResult.f76817d = -2;
            finishProcess(jsApiChooseMedia$ChooseResult);
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("CropImage_Compress_Img", false);
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f77259e;
        boolean z17 = jsApiChooseMedia$ChooseRequest.f76814q;
        boolean z18 = jsApiChooseMedia$ChooseRequest.f76815r;
        boolean z19 = ((z18 ^ true) && z17) || (booleanExtra && (z18 & z17));
        boolean z26 = this.f77259e.f76815r;
        if (z19) {
            f0(R.string.kc);
        }
        if (!z19) {
            kotlin.jvm.internal.o.g(imageFile, "imageFile");
            if ((x8.K0(imageFile) || Exif.fromFile(imageFile).getOrientationInDegree() == 0) ? false : true) {
                z16 = true;
            }
        }
        if (z16) {
            f0(R.string.kd);
        }
        zc1.k0.a().postToWorker(new t3(this, imageFile, z19, z16));
    }

    public void Z(String str, List<GalleryItem$MediaItem> list, int i16, boolean z16, ArrayList<Boolean> arrayList, ArrayList<String> arrayList2, ArrayList<Long> arrayList3) {
        AppBrandLocalVideoObject appBrandLocalVideoObjectU;
        if (x8.K0(str) || list == null || i16 == -1 || i16 >= list.size()) {
            appBrandLocalVideoObjectU = null;
        } else {
            GalleryItem$MediaItem galleryItem$MediaItem = list.get(i16);
            z = galleryItem$MediaItem.getType() == 6;
            appBrandLocalVideoObjectU = U(str, z, galleryItem$MediaItem, z16);
        }
        arrayList.add(Boolean.valueOf(z));
        if (!z || appBrandLocalVideoObjectU == null) {
            arrayList2.add("");
            arrayList3.add(0L);
        } else {
            arrayList2.add(appBrandLocalVideoObjectU.f71700d);
            arrayList3.add(Long.valueOf(appBrandLocalVideoObjectU.f71711o));
        }
    }

    public static void a(JSONStringer jSONStringer, String str, long j16) throws JSONException {
        try {
            jSONStringer.object();
            jSONStringer.key("tempFilePath");
            jSONStringer.value(str);
            jSONStringer.key("size");
            jSONStringer.value(j16);
            jSONStringer.key("fileType");
            jSONStringer.value("image");
            jSONStringer.endObject();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
        }
    }

    private boolean a0() {
        return x8.w(getActivityContext()) > 200;
    }

    private static void b(JSONStringer jSONStringer, ArrayList<String> arrayList, ArrayList<Long> arrayList2) throws JSONException {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "_parseImageItemToJson localIds is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "_parseImageItemToJson()", null);
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            a(jSONStringer, arrayList.get(i16), arrayList2.get(i16).longValue());
        }
    }

    private boolean b0(String str) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "video thumb file path is null", null);
            return false;
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "thumbFilePath:%s", str);
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "video thumb file is exist", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "video thumb file is not exist", null);
        return false;
    }

    public static void c(JSONStringer jSONStringer, String str, long j16, String str2, long j17, boolean z16) throws JSONException {
        try {
            jSONStringer.object();
            jSONStringer.key("tempFilePath");
            jSONStringer.value(str);
            jSONStringer.key("size");
            jSONStringer.value(j16);
            jSONStringer.key("fileType");
            jSONStringer.value("image");
            if (z16 && j17 > 0) {
                jSONStringer.key("isLivePhoto");
                jSONStringer.value(true);
                jSONStringer.key("livePhotoVideoPath");
                jSONStringer.value(str2);
                jSONStringer.key("livePhotoVideoFileSize");
                jSONStringer.value(j17);
            }
            jSONStringer.endObject();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
        }
    }

    public static String c0(ArrayList<String> arrayList, ArrayList<Long> arrayList2, ArrayList<String> arrayList3, ArrayList<Long> arrayList4, ArrayList<Boolean> arrayList5) throws JSONException {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parseMediaItemToJson localIds is null", null);
            return "";
        }
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                c(jSONStringer, arrayList.get(i16), arrayList2.get(i16).longValue(), arrayList3.get(i16), arrayList4.get(i16).longValue(), arrayList5.get(i16).booleanValue());
            }
            jSONStringer.endArray();
            return jSONStringer.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
            return "";
        }
    }

    public static void d(JSONStringer jSONStringer, String str, String str2, int i16, int i17, int i18, long j16) throws JSONException {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parseVideoItemToJson localId is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "parseVideoItemToJson()", null);
        try {
            jSONStringer.object();
            jSONStringer.key("tempFilePath");
            jSONStringer.value(str);
            jSONStringer.key("thumbTempFilePath");
            jSONStringer.value(str2);
            jSONStringer.key("duration");
            jSONStringer.value(i16);
            jSONStringer.key("height");
            jSONStringer.value(i17);
            jSONStringer.key("width");
            jSONStringer.value(i18);
            jSONStringer.key("size");
            jSONStringer.value(j16);
            jSONStringer.key("fileType");
            jSONStringer.value("video");
            jSONStringer.endObject();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
        }
    }

    public static String d0(ArrayList<String> arrayList, ArrayList<Long> arrayList2, boolean z16) throws JSONException {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parseImageItemToJson localIds is null", null);
            return "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "parseImageItemToJson()", null);
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            b(jSONStringer, arrayList, arrayList2);
            jSONStringer.endArray();
            return jSONStringer.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
            return "";
        }
    }

    public static String e0(String str, String str2, int i16, int i17, int i18, long j16) throws JSONException {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parseVideoItemToJson localId is null", null);
            return "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "parseVideoItemToJson()", null);
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            d(jSONStringer, str, str2, i16, i17, i18, j16);
            jSONStringer.endArray();
            return jSONStringer.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
            return "";
        }
    }

    private void f0(int i16) {
        this.f77263i = new v3(this);
        this.f77262h = tw4.e1.P(getActivityContext(), getString(R.string.yv), getString(i16), true, true, this.f77263i);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        this.f77259e = (JsApiChooseMedia$ChooseRequest) appBrandProxyUIProcessTask$ProcessRequest;
        this.f77264m = 16;
        if (!a0()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "memory is not enough!", null);
            tw4.u7.makeText(getActivityContext(), getString(R.string.kb), 1).show();
        }
        W();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == this.f77265n) {
            return;
        }
        if (i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mmOnActivityResult resultCode is canceled", null);
            JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult = this.f77258d;
            jsApiChooseMedia$ChooseResult.f76817d = 0;
            finishProcess(jsApiChooseMedia$ChooseResult);
            return;
        }
        if (-1 != i17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mmOnActivityResult resultCode is not RESULT_OK", null);
            JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult2 = this.f77258d;
            jsApiChooseMedia$ChooseResult2.f76817d = -2;
            finishProcess(jsApiChooseMedia$ChooseResult2);
            return;
        }
        if (i16 == 7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "REQUEST_CODE_TAKE_MEDIA_CAMERA", null);
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "data is null!", null);
                JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult3 = this.f77258d;
                jsApiChooseMedia$ChooseResult3.f76817d = -2;
                finishProcess(jsApiChooseMedia$ChooseResult3);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "data is valid!", null);
            SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
            if (sightCaptureResult == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "sight capture result is null!", null);
                JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult4 = this.f77258d;
                jsApiChooseMedia$ChooseResult4.f76817d = -2;
                finishProcess(jsApiChooseMedia$ChooseResult4);
                return;
            }
            if (sightCaptureResult.f140004e) {
                Y(sightCaptureResult.f140012p, intent);
                return;
            } else {
                X(sightCaptureResult.f140006g, sightCaptureResult.f140007h);
                return;
            }
        }
        if (i16 != 8) {
            if (i16 != 9) {
                JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult5 = this.f77258d;
                jsApiChooseMedia$ChooseResult5.f76817d = -2;
                finishProcess(jsApiChooseMedia$ChooseResult5);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "REQUEST_CODE_TAKE_MEDIA_MMRECORDUI", null);
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "data is null!", null);
                JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult6 = this.f77258d;
                jsApiChooseMedia$ChooseResult6.f76817d = -2;
                finishProcess(jsApiChooseMedia$ChooseResult6);
                return;
            }
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
            if (captureDataManager$CaptureVideoNormalModel == null) {
                JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult7 = this.f77258d;
                jsApiChooseMedia$ChooseResult7.f76817d = 0;
                finishProcess(jsApiChooseMedia$ChooseResult7);
                return;
            } else if (captureDataManager$CaptureVideoNormalModel.f146450h.booleanValue()) {
                Y(captureDataManager$CaptureVideoNormalModel.f146448f, intent);
                return;
            } else {
                X(captureDataManager$CaptureVideoNormalModel.f146447e, captureDataManager$CaptureVideoNormalModel.f146448f);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "REQUEST_CODE_TAKE_MEDIA_LOCAL", null);
        if (!this.f77259e.f76809i) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
            boolean booleanExtra = intent.getBooleanExtra("CropImage_Compress_Img", false);
            JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f77259e;
            boolean z16 = jsApiChooseMedia$ChooseRequest.f76814q;
            boolean z17 = jsApiChooseMedia$ChooseRequest.f76815r;
            boolean z18 = ((z17 ^ true) && z16) || ((z17 & z16) && booleanExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "onActivityResult, fromAlbum, canCompress = %b, canOriginal = %b, CropImageUI.KCompressImg = %b, doCompress = %b", Boolean.valueOf(z16), Boolean.valueOf(this.f77259e.f76815r), Boolean.valueOf(booleanExtra), Boolean.valueOf(z18));
            if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                f0(R.string.kc);
                Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
                zc1.k0.a().postToWorker(new p3(this, stringArrayListExtra, z18));
                return;
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_multi_pic_item");
            List listS = this.f77259e.f76813p ? S(parcelableArrayListExtra) : intent.getStringArrayListExtra("CropImage_OutputPath_List");
            if (listS == null || listS.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chosen is null,  fail", null);
                JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult8 = this.f77258d;
                jsApiChooseMedia$ChooseResult8.f76817d = -2;
                finishProcess(jsApiChooseMedia$ChooseResult8);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "onActivityResult, fromCamera = %b, canCompress = %b, canOriginal = %b, CropImageUI.KCompressImg = %b, doCompress = %b", Boolean.FALSE, Boolean.valueOf(this.f77259e.f76814q), Boolean.valueOf(this.f77259e.f76815r), Boolean.valueOf(booleanExtra), Boolean.valueOf(z18));
            if (z18) {
                f0(R.string.kc);
            }
            boolean z19 = !z18 && l7.f(listS);
            if (z19) {
                f0(R.string.kd);
            }
            zc1.k0.a().postToWorker(new r3(this, listS, z18, z19, parcelableArrayListExtra));
            return;
        }
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_video_list");
        ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("key_select_multi_pic_item");
        List listS2 = this.f77259e.f76813p ? S(parcelableArrayListExtra2) : intent.getStringArrayListExtra("CropImage_OutputPath_List");
        ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("key_select_mix_media_list");
        boolean z26 = stringArrayListExtra2 != null && stringArrayListExtra2.size() > 0;
        boolean z27 = listS2 != null && listS2.size() > 0;
        if (stringArrayListExtra3 == null || stringArrayListExtra3.size() == 0 || this.f77259e.f76813p) {
            stringArrayListExtra3 = new ArrayList<>();
            if (z26) {
                stringArrayListExtra3.addAll(stringArrayListExtra2);
            }
            if (z27) {
                stringArrayListExtra3.addAll(listS2);
            }
        }
        ArrayList<String> arrayList = stringArrayListExtra3;
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "mediaPath:%s", it.next());
        }
        if (!z26 && !z27) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "none select any image or video", null);
            JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult9 = this.f77258d;
            jsApiChooseMedia$ChooseResult9.f76817d = -2;
            finishProcess(jsApiChooseMedia$ChooseResult9);
            return;
        }
        boolean booleanExtra2 = intent.getBooleanExtra("CropImage_Compress_Img", false);
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest2 = this.f77259e;
        boolean z28 = jsApiChooseMedia$ChooseRequest2.f76814q;
        boolean z29 = jsApiChooseMedia$ChooseRequest2.f76815r;
        boolean z36 = ((z29 ^ true) && z28) || ((z29 & z28) && booleanExtra2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "onActivityResult, fromAlbum, canCompress = %b, canOriginal = %b, CropImageUI.KCompressImg = %b, doCompress = %b", Boolean.valueOf(z28), Boolean.valueOf(this.f77259e.f76815r), Boolean.valueOf(booleanExtra2), Boolean.valueOf(z36));
        if (z36 ? true : z26) {
            f0(R.string.kc);
        }
        boolean z37 = (z36 || listS2 == null || !l7.f(listS2)) ? false : true;
        if (z37) {
            f0(R.string.kd);
        }
        Set set2 = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
        zc1.k0.a().postToWorker(new o3(this, z26, z27, arrayList, stringArrayListExtra2, z36, listS2, z37, parcelableArrayListExtra2));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void onProcessInterrupted() {
        super.onProcessInterrupted();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f77262h;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f77262h = null;
        }
    }
}
