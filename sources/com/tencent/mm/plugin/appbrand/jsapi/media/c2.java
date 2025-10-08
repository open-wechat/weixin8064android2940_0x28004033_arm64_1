package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONStringer;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b0\u00101Jl\u0010\u000b\u001a\u00020\u00032\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004H\u0002Jt\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004H\u0002J\u00b4\u0001\u0010\u0014\u001a\u00020\u00032\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u00042\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0002j\b\u0012\u0004\u0012\u00020\u0012`\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004H\u0002JH\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002Jh\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00032\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0002j\b\u0012\u0004\u0012\u00020\u0012`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u0004H\u0002J0\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\"\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0012H\u0002J\u0012\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b-\u0010.\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/media/c2;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "localIds", "", "sizeLists", "", "longitudeList", "latitudeList", "n", "Lorg/json/JSONStringer;", "jsonStringer", "Loh5/f0;", "b", "livePhotoVideoPathList", "videoFileSizeList", "", "isLivePhotoList", "m", gl.d4.COL_LOCALID, "size", "livePhotoVideoPath", "videoFileSize", "isLivePhoto", "longitude", "latitude", "c", ConstantsKinda.INTENT_LITEAPP_PATH, "l", "a", "Lcom/tencent/mm/plugin/appbrand/appstorage/AppBrandLocalVideoObject;", "k", "videoPath", "shouldRemux", "j", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "handleRequest", "Lcom/tencent/mm/plugin/appbrand/jsapi/media/JSApiBizChooseImage$ChooseTaskRequest;", "d", "Lcom/tencent/mm/plugin/appbrand/jsapi/media/JSApiBizChooseImage$ChooseTaskRequest;", "mRequest", "Lcom/tencent/mm/plugin/appbrand/jsapi/media/JSApiBizChooseImage$ChooseResult;", "e", "Lcom/tencent/mm/plugin/appbrand/jsapi/media/JSApiBizChooseImage$ChooseResult;", "mResult", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class c2 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d, reason: from kotlin metadata */
    private JSApiBizChooseImage$ChooseTaskRequest mRequest;

    /* renamed from: e, reason: from kotlin metadata */
    private final JSApiBizChooseImage$ChooseResult mResult = new JSApiBizChooseImage$ChooseResult();

    private final void a(JSONStringer jSONStringer, String str, long j16, double d16, double d17) throws JSONException {
        try {
            jSONStringer.object();
            jSONStringer.key("tempFilePath");
            jSONStringer.value(str);
            jSONStringer.key("size");
            jSONStringer.value(j16);
            jSONStringer.key("fileType");
            jSONStringer.value("image");
            jSONStringer.key("longitude");
            jSONStringer.value(d16);
            jSONStringer.key("latitude");
            jSONStringer.value(d17);
            jSONStringer.endObject();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JSApiBizChooseImage", e16, "", new Object[0]);
        }
    }

    private final void b(JSONStringer jSONStringer, ArrayList<String> arrayList, ArrayList<Long> arrayList2, ArrayList<Double> arrayList3, ArrayList<Double> arrayList4) throws JSONException {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            String str = arrayList.get(i16);
            kotlin.jvm.internal.o.f(str, "get(...)");
            Long l16 = arrayList2.get(i16);
            kotlin.jvm.internal.o.f(l16, "get(...)");
            long jLongValue = l16.longValue();
            Double d16 = arrayList3.get(i16);
            kotlin.jvm.internal.o.f(d16, "get(...)");
            double dDoubleValue = d16.doubleValue();
            Double d17 = arrayList4.get(i16);
            kotlin.jvm.internal.o.f(d17, "get(...)");
            a(jSONStringer, str, jLongValue, dDoubleValue, d17.doubleValue());
        }
    }

    private final void c(JSONStringer jSONStringer, String str, long j16, String str2, long j17, boolean z16, double d16, double d17) throws JSONException {
        try {
            jSONStringer.object();
            jSONStringer.key("tempFilePath");
            jSONStringer.value(str);
            jSONStringer.key("size");
            jSONStringer.value(j16);
            jSONStringer.key("fileType");
            jSONStringer.value("image");
            jSONStringer.key("longitude");
            jSONStringer.value(d16);
            jSONStringer.key("latitude");
            jSONStringer.value(d17);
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
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JSApiBizChooseImage", e16, "", new Object[0]);
        }
    }

    private final AppBrandLocalVideoObject j(String videoPath, boolean shouldRemux) throws IOException {
        fo.d dVar;
        if (shouldRemux) {
            try {
                videoPath = p7.e(videoPath);
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "addVideoItem, remux failed, exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            }
        }
        try {
            dVar = new fo.d();
            dVar.setDataSource(videoPath);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "addVideoItem, MetaDataRetriever setDataSource failed, e = %s", e17);
            dVar = null;
        }
        if (dVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "addVideoItem, null meta data", null);
            return null;
        }
        int iO = x8.O(dVar.extractMetadata(18), 0);
        int iO2 = x8.O(dVar.extractMetadata(19), 0);
        int iO3 = x8.O(dVar.extractMetadata(9), 0);
        int iO4 = x8.O(dVar.extractMetadata(24), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSApiBizChooseImage", "outputWidth:%d, outputHeight:%d, rotation:%d", Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(iO4));
        if (iO4 == 90 || iO4 == 270) {
            iO2 = iO;
            iO = iO2;
        }
        try {
            dVar.release();
        } catch (IOException unused) {
        }
        JSApiBizChooseImage$ChooseTaskRequest jSApiBizChooseImage$ChooseTaskRequest = this.mRequest;
        if (jSApiBizChooseImage$ChooseTaskRequest == null) {
            kotlin.jvm.internal.o.o("mRequest");
            throw null;
        }
        AppBrandLocalVideoObject appBrandLocalVideoObject = (AppBrandLocalVideoObject) AppBrandLocalMediaObjectManager.c(jSApiBizChooseImage$ChooseTaskRequest.getAppId(), videoPath, AppBrandLocalVideoObject.class, "mp4", false);
        if (appBrandLocalVideoObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "attachVideo error, return null", null);
            return null;
        }
        appBrandLocalVideoObject.f71710n = (iO3 + 500) / 1000;
        appBrandLocalVideoObject.f71712p = iO;
        appBrandLocalVideoObject.f71713q = iO2;
        appBrandLocalVideoObject.f71711o = com.tencent.mm.vfs.w6.l(videoPath);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSApiBizChooseImage", "addVideoItem, return %s", appBrandLocalVideoObject);
        return appBrandLocalVideoObject;
    }

    private final AppBrandLocalVideoObject k(String str, boolean isLivePhoto, String livePhotoVideoPath) {
        if (isLivePhoto) {
            String strI = com.tencent.mm.vfs.w6.i(livePhotoVideoPath, false);
            if (!x8.K0(strI)) {
                kotlin.jvm.internal.o.d(strI);
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strI);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    return j(strI, false);
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "take live photo local failed, path:%s", str);
            }
        }
        return null;
    }

    public final void l(String str, boolean z16, String str2, ArrayList<Boolean> arrayList, ArrayList<String> arrayList2, ArrayList<Long> arrayList3) {
        AppBrandLocalVideoObject appBrandLocalVideoObjectK = !x8.K0(str) ? k(str, z16, str2) : null;
        arrayList.add(Boolean.valueOf(z16));
        if (!z16 || appBrandLocalVideoObjectK == null) {
            arrayList2.add("");
            arrayList3.add(0L);
        } else {
            arrayList2.add(appBrandLocalVideoObjectK.f71700d);
            arrayList3.add(Long.valueOf(appBrandLocalVideoObjectK.f71711o));
        }
    }

    public final String m(ArrayList<String> localIds, ArrayList<Long> sizeLists, ArrayList<String> livePhotoVideoPathList, ArrayList<Long> videoFileSizeList, ArrayList<Boolean> isLivePhotoList, ArrayList<Double> longitudeList, ArrayList<Double> latitudeList) throws JSONException {
        ArrayList<String> arrayList = localIds;
        if (arrayList == null || localIds.isEmpty()) {
            return "";
        }
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            int size = localIds.size();
            int i16 = 0;
            while (i16 < size) {
                String str = arrayList.get(i16);
                kotlin.jvm.internal.o.f(str, "get(...)");
                String str2 = str;
                Long l16 = sizeLists.get(i16);
                kotlin.jvm.internal.o.f(l16, "get(...)");
                long jLongValue = l16.longValue();
                String str3 = livePhotoVideoPathList.get(i16);
                kotlin.jvm.internal.o.f(str3, "get(...)");
                String str4 = str3;
                Long l17 = videoFileSizeList.get(i16);
                kotlin.jvm.internal.o.f(l17, "get(...)");
                long jLongValue2 = l17.longValue();
                Boolean bool = isLivePhotoList.get(i16);
                kotlin.jvm.internal.o.f(bool, "get(...)");
                boolean zBooleanValue = bool.booleanValue();
                Double d16 = longitudeList.get(i16);
                kotlin.jvm.internal.o.f(d16, "get(...)");
                double dDoubleValue = d16.doubleValue();
                Double d17 = latitudeList.get(i16);
                kotlin.jvm.internal.o.f(d17, "get(...)");
                c(jSONStringer, str2, jLongValue, str4, jLongValue2, zBooleanValue, dDoubleValue, d17.doubleValue());
                i16++;
                size = size;
                arrayList = localIds;
            }
            jSONStringer.endArray();
            String string = jSONStringer.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JSApiBizChooseImage", e16, "", new Object[0]);
            return "";
        }
    }

    public final String n(ArrayList<String> localIds, ArrayList<Long> sizeLists, ArrayList<Double> longitudeList, ArrayList<Double> latitudeList) throws JSONException {
        if (localIds == null || localIds.isEmpty()) {
            return "";
        }
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            b(jSONStringer, localIds, sizeLists, longitudeList, latitudeList);
            jSONStringer.endArray();
            String string = jSONStringer.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JSApiBizChooseImage", e16, "", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        kotlin.jvm.internal.o.e(appBrandProxyUIProcessTask$ProcessRequest, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.media.JSApiBizChooseImage.ChooseTaskRequest");
        JSApiBizChooseImage$ChooseTaskRequest jSApiBizChooseImage$ChooseTaskRequest = (JSApiBizChooseImage$ChooseTaskRequest) appBrandProxyUIProcessTask$ProcessRequest;
        this.mRequest = jSApiBizChooseImage$ChooseTaskRequest;
        if (((xj.i) bv4.n0.c(xj.i.class)) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "service is null", null);
            JSApiBizChooseImage$ChooseResult jSApiBizChooseImage$ChooseResult = this.mResult;
            jSApiBizChooseImage$ChooseResult.f76789d = -2;
            finishProcess(jSApiBizChooseImage$ChooseResult);
            return;
        }
        dv.l.f216220a.a(getActivityContext(), 45, jSApiBizChooseImage$ChooseTaskRequest.getCount(), jSApiBizChooseImage$ChooseTaskRequest.getSupportLivePhoto(), new b2(this), false);
    }
}
