package cx3;

import com.tencent.mm.plugin.sns.statistics.o0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public final class a implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f206688d;

    public a(e eVar) {
        this.f206688d = eVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        SnsMethodCalculate.markStartTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
        SnsMethodCalculate.markEndTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        e eVar = this.f206688d;
        if (i16 == -21005) {
            m2.j("MicroMsg.SnsLivePhotoImgUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", e.O(eVar), Integer.valueOf(i16), fVar, gVar);
            o0.a(e.K(eVar), 3, -1);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
            return 0;
        }
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.SnsLivePhotoImgUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", e.O(eVar), Integer.valueOf(i16), fVar, gVar);
            e eVar2 = this.f206688d;
            String field_fileUrl = gVar.field_fileUrl;
            kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
            String field_thumbUrl = gVar.field_thumbUrl;
            kotlin.jvm.internal.o.f(field_thumbUrl, "field_thumbUrl");
            String str = "upload_" + e.O(eVar);
            String str2 = gVar.field_filemd5;
            SnsMethodCalculate.markStartTimeMs("access$onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            eVar2.R(field_fileUrl, 1, field_thumbUrl, 1, str, str2);
            SnsMethodCalculate.markEndTimeMs("access$onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            StringBuilder sb6 = new StringBuilder("uploadsns cdndone pass: ");
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$getSt_new$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            long j16 = eVar.f206712t;
            SnsMethodCalculate.markEndTimeMs("access$getSt_new$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            sb6.append(jCurrentTimeMillis - j16);
            sb6.append(' ');
            sb6.append(gVar.field_filemd5);
            m2.j("MicroMsg.SnsLivePhotoImgUpload", sb6.toString(), null);
            o0.a(e.K(eVar), 0, 0);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
            return 0;
        }
        if (gVar == null || gVar.field_retCode == 0) {
            if (i16 == 0) {
                m2.j("MicroMsg.SnsLivePhotoImgUpload", "cdn tra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", e.O(eVar), Integer.valueOf(i16), fVar, gVar);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
                return 0;
            }
            m2.j("MicroMsg.SnsLivePhotoImgUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", e.O(eVar), Integer.valueOf(i16), fVar, gVar);
            SnsMethodCalculate.markStartTimeMs("access$onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            eVar.Q(0);
            SnsMethodCalculate.markEndTimeMs("access$onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            o0.a(e.K(eVar), 3, -1);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
            return 0;
        }
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", e.O(eVar), Integer.valueOf(i16), fVar, gVar);
        int i17 = gVar.field_retCode;
        SnsMethodCalculate.markStartTimeMs("access$processError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("processError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        int i18 = 0;
        while (true) {
            if (i18 >= 8) {
                eVar.P();
                SnsMethodCalculate.markEndTimeMs("processError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
                break;
            }
            if (i17 == dm.a.f214919a[i18]) {
                eVar.Q(0);
                SnsMethodCalculate.markEndTimeMs("processError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
                break;
            }
            i18++;
        }
        SnsMethodCalculate.markEndTimeMs("access$processError", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        o0.a(e.K(eVar), 3, -1);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        SnsMethodCalculate.markStartTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        SnsMethodCalculate.markEndTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$cdnCallback$1");
        return null;
    }
}
