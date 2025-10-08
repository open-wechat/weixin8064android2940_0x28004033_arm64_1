package cx3;

import aw0.g2;
import com.tencent.mm.plugin.sns.statistics.o0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public final class p implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f206737d;

    public p(s sVar) {
        this.f206737d = sVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        SnsMethodCalculate.markStartTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
        SnsMethodCalculate.markEndTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        s sVar = this.f206737d;
        if (i16 == -21005) {
            m2.e("MicroMsg.SnsLivePhotoVideoUpload", "cdnTra cdnCallback clientId: " + s.a(sVar) + " startRet:" + i16 + " progInfo:" + fVar + " res:" + gVar, null);
            o0.a(s.c(sVar), 3, -1);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
            return 0;
        }
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.SnsLivePhotoVideoUpload", "cdnTra cdnCallback clientId:" + s.a(sVar) + " startRet:" + i16 + " progInfo:" + fVar + " res:" + gVar, null);
            String field_fileUrl = gVar.field_fileUrl;
            kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
            String str = gVar.field_thumbUrl;
            StringBuilder sb6 = new StringBuilder("upload_");
            sb6.append(s.a(sVar));
            String string = sb6.toString();
            SnsMethodCalculate.markStartTimeMs("access$onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            SnsMethodCalculate.markStartTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            sVar.f206753h.a("VideoOnPostScene", new r(sVar, field_fileUrl, string, 1, str, 1));
            SnsMethodCalculate.markEndTimeMs("onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            SnsMethodCalculate.markEndTimeMs("access$onPostScene", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            g2 g2VarAa = g2.aa();
            int iC = s.c(sVar);
            SnsMethodCalculate.markStartTimeMs("access$getSendScene$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            int i17 = sVar.f206758m;
            SnsMethodCalculate.markEndTimeMs("access$getSendScene$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            g2VarAa.da(iC, gVar, i17);
            o0.a(s.c(sVar), 0, 0);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
            return 0;
        }
        if (gVar != null && gVar.field_retCode != 0) {
            m2.e("MicroMsg.SnsLivePhotoVideoUpload", "sceneResult.field_retCode != 0 cdnTra cdnCallback clientId:" + s.a(sVar) + " startRet:" + i16 + " progInfo:" + fVar + " res:" + gVar, null);
            SnsMethodCalculate.markStartTimeMs("access$onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            SnsMethodCalculate.markStartTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            sVar.f206753h.a("VideoOnErrorServer", new q(0, sVar));
            SnsMethodCalculate.markEndTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            SnsMethodCalculate.markEndTimeMs("access$onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            o0.a(s.c(sVar), 3, -1);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
            return 0;
        }
        if (i16 == 0) {
            m2.j("MicroMsg.SnsLivePhotoVideoUpload", "cdnTra cdnCallback clientId:" + s.a(sVar) + " startRet:" + i16 + " progInfo: " + fVar + " res:" + gVar, null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
            return 0;
        }
        m2.e("MicroMsg.SnsLivePhotoVideoUpload", "start ret != 0 cdnTra cdnCallback clientId:" + s.a(sVar) + " startRet:" + i16 + " progInfo: " + fVar + " res:" + gVar, null);
        SnsMethodCalculate.markStartTimeMs("access$onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        SnsMethodCalculate.markStartTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        sVar.f206753h.a("VideoOnErrorServer", new q(0, sVar));
        SnsMethodCalculate.markEndTimeMs("onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        SnsMethodCalculate.markEndTimeMs("access$onErrorServer", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        o0.a(s.c(sVar), 3, -1);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        SnsMethodCalculate.markStartTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        SnsMethodCalculate.markEndTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$cdnCallback$1");
        return null;
    }
}
