package f21;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.jsapi.media.JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask;
import com.tencent.mm.plugin.appbrand.jsapi.media.v6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dm.j;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes14.dex */
public class c implements j {

    /* renamed from: d */
    public final /* synthetic */ d f225707d;

    public c(d dVar) {
        this.f225707d = dVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        m2.j("MicroMsg.AppbrandCdnService", "getCdnAuthInfo, mediaId = %s", str);
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = fVar == null ? "null" : fVar.toString();
        objArr[3] = gVar != null ? gVar.toString() : "null";
        m2.j("MicroMsg.AppbrandCdnService", "on cdn callback mediaId = %s, startRet = %d, keep_ProgressInfo = %s, keep_SceneResult = %s", objArr);
        e eVarIa = h9.Ia();
        eVarIa.getClass();
        if (!x8.K0(str)) {
            for (b bVar : eVarIa.f225711a.values()) {
                String str2 = bVar.f225704d;
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.equals(str)) {
                    break;
                }
            }
        } else {
            m2.e("MicroMsg.AppbrandMediaCdnItemManager", "getItemByMediaID error, media id is null or nil", null);
        }
        bVar = null;
        if (bVar == null) {
            m2.e("MicroMsg.AppbrandCdnService", "get item by media id failed, media is : %s", str);
            return 0;
        }
        if (i16 == -21005) {
            m2.j("MicroMsg.AppbrandCdnService", "duplicate request, ignore this request, media id is %s", str);
            return 0;
        }
        d dVar = this.f225707d;
        if (i16 != 0) {
            m2.e("MicroMsg.AppbrandCdnService", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            d.a(dVar, false, bVar.f225701a, bVar.f225704d, null);
            return 0;
        }
        if (fVar == null) {
            if (gVar != null) {
                int i17 = gVar.field_retCode;
                if (i17 != 0) {
                    m2.e("MicroMsg.AppbrandCdnService", "cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", str, Integer.valueOf(i17), gVar);
                    d.a(dVar, false, bVar.f225701a, bVar.f225704d, null);
                } else {
                    m2.j("MicroMsg.AppbrandCdnService", "cdn trans suceess, media id : %s", str);
                    if (bVar.f225705e == null) {
                        bVar.f225705e = new a();
                    }
                    a aVar = bVar.f225705e;
                    aVar.field_aesKey = gVar.field_aesKey;
                    String str3 = gVar.field_fileId;
                    aVar.field_fileId = str3;
                    aVar.field_fileUrl = gVar.field_fileUrl;
                    aVar.field_fileLength = (int) gVar.field_fileLength;
                    bVar.f225703c = str3;
                    h9.Ia().a(bVar);
                    d.a(dVar, true, bVar.f225701a, bVar.f225703c, bVar.f225705e.field_fileUrl);
                }
            }
            return 0;
        }
        m2.j("MicroMsg.AppbrandCdnService", "progressInfo : %s", fVar.toString());
        long j16 = fVar.field_toltalLength;
        long j17 = j16 > 0 ? (fVar.field_finishedLength * 100) / j16 : 0L;
        long j18 = j17 >= 0 ? j17 > 100 ? 100L : j17 : 0L;
        boolean z17 = bVar.f225706f;
        int i18 = (int) j18;
        String str4 = bVar.f225701a;
        String str5 = bVar.f225704d;
        dVar.getClass();
        m2.j("MicroMsg.AppbrandCdnService", "notifyProgressCallback, upload : %b, mediaType : %d, percent : %d, localId : %s, mediaId : %s", Boolean.valueOf(z17), 0, Integer.valueOf(i18), str4, str5);
        Vector vector = dVar.f225709b;
        if (vector != null && vector.size() > 0) {
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = ((v6) ((g) it.next())).f77254a;
                jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76849p = i18;
                jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76851r = 3;
                jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.c();
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        m2.j("MicroMsg.AppbrandCdnService", "decodePrepareResponse, mediaId = %s", str);
        return null;
    }
}
