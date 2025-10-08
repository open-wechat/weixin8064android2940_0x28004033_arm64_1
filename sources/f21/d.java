package f21;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.jsapi.media.JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask;
import com.tencent.mm.plugin.appbrand.jsapi.media.w6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dm.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import wv.l;
import xv.z;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public final Vector f225709b = new Vector();

    /* renamed from: a, reason: collision with root package name */
    public final Vector f225708a = new Vector();

    /* renamed from: c, reason: collision with root package name */
    public final j f225710c = new c(this);

    public d() {
        new HashMap();
    }

    public static void a(d dVar, boolean z16, String str, String str2, String str3) {
        Vector vector = dVar.f225708a;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            w6 w6Var = (w6) ((h) it.next());
            w6Var.getClass();
            m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", " on cdn finish,  is success : %s, mediaId : %s, localId : %s, mediaUrl : %s", Boolean.valueOf(z16), str2, str, str3);
            if (!x8.K0(str)) {
                AppBrandLocalMediaObject appBrandLocalMediaObject = w6Var.f77269a;
                if (str.equals(appBrandLocalMediaObject.f71700d)) {
                    d dVarMa = h9.ma();
                    JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = w6Var.f77270b;
                    g gVar = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76857x;
                    Vector vector2 = dVarMa.f225709b;
                    if (vector2 != null && gVar != null) {
                        vector2.remove(gVar);
                    }
                    d dVarMa2 = h9.ma();
                    h hVar = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76858y;
                    Vector vector3 = dVarMa2.f225708a;
                    if (vector3 != null && hVar != null) {
                        vector3.remove(hVar);
                    }
                    h9.ma().b(appBrandLocalMediaObject.f71700d);
                    if (z16) {
                        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76845i = str2;
                        m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "upload encrypt file success", null);
                    } else {
                        m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "upload encrypt file false", null);
                    }
                    e eVarIa = h9.Ia();
                    String str4 = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76845i;
                    eVarIa.getClass();
                    if (!x8.K0(str4)) {
                        for (b bVar : eVarIa.f225711a.values()) {
                            String str5 = bVar.f225703c;
                            if (str5 == null) {
                                str5 = "";
                            }
                            if (str5.equals(str4)) {
                                break;
                            }
                        }
                    } else {
                        m2.e("MicroMsg.AppbrandMediaCdnItemManager", "getItemByServerId error, media id is null or nil", null);
                    }
                    bVar = null;
                    if (bVar == null || bVar.f225705e == null) {
                        m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "cdn info is null", null);
                    } else {
                        m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "cdn info is valid", null);
                        a aVar = bVar.f225705e;
                        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76846m = aVar.field_aesKey;
                        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76845i = aVar.field_fileId;
                        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76847n = aVar.field_fileUrl;
                        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76848o = aVar.field_fileLength;
                    }
                    jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76851r = 1;
                    jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.c();
                }
            }
        }
    }

    public boolean b(String str) {
        b bVar;
        e eVarIa = h9.Ia();
        eVarIa.getClass();
        if (x8.K0(str)) {
            bVar = null;
            m2.e("MicroMsg.AppbrandMediaCdnItemManager", "get by local id error, local id is null or nil", null);
        } else {
            bVar = (b) eVarIa.f225711a.get(str);
        }
        if (bVar == null) {
            m2.e("MicroMsg.AppbrandCdnService", "cancelUploadTask get webview file chooser item  by local id failed : %s", str);
            return false;
        }
        ((l) ((z) n0.c(z.class))).ma(bVar.f225704d);
        return true;
    }
}
