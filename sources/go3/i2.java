package go3;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class i2 implements dm.j {
    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "getCdnAuthInfo, mediaId = %s", mediaId);
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "scanTranslateUploadCdn on cdn callback mediaId = %s, startRet = %d, keep_ProgressInfo = %s, keep_SceneResult = %s", mediaId, Integer.valueOf(i16), fVar, gVar);
        k2 k2Var = new k2();
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCdnService", "scanTranslateUploadCdn start failed : %d, media id is :%s", Integer.valueOf(i16), mediaId);
            k2Var.f254929a = i16;
            m2 m2Var = m2.f254946a;
            HashMap map = (HashMap) m2.f254948c;
            if (map.containsKey(mediaId)) {
                Object objRemove = map.remove(mediaId);
                kotlin.jvm.internal.o.d(objRemove);
                ((j2) objRemove).a(mediaId, k2Var);
            }
            return 0;
        }
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            k2Var.f254929a = i17;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCdnService", "scanTranslateUploadCdn cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", mediaId, Integer.valueOf(i17), gVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "scanTranslateUploadCdn cdn trans suceess, media id : %s", mediaId);
                k2Var.f254930b = gVar.field_fileId;
                k2Var.f254931c = gVar.field_aesKey;
            }
            m2 m2Var2 = m2.f254946a;
            HashMap map2 = (HashMap) m2.f254948c;
            if (map2.containsKey(mediaId)) {
                Object objRemove2 = map2.remove(mediaId);
                kotlin.jvm.internal.o.d(objRemove2);
                ((j2) objRemove2).a(mediaId, k2Var);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "decodePrepareResponse, mediaId = %s", mediaId);
        return null;
    }
}
