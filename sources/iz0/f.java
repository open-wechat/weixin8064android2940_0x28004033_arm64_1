package iz0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class f implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ h f275164d;

    public f(h hVar) {
        this.f275164d = hVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (i16 == -21005) {
            return 0;
        }
        h hVar = this.f275164d;
        if (gVar == null || gVar.field_retCode != 0) {
            if (gVar != null && gVar.field_retCode != 0) {
                m2.j("MicroMsg.Aa.AAImagUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                hVar.f275165a.j(3, -1, "doScene failed");
                return 0;
            }
            if (i16 != 0) {
                m2.j("MicroMsg.Aa.AAImagUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                hVar.f275165a.j(3, -1, "doScene failed");
            }
            return 0;
        }
        m2.j("MicroMsg.Aa.AAImagUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
        hVar.f275165a.k(gVar.field_fileUrl, 1, gVar.field_thumbUrl, 1, "upload_" + str, gVar.field_filemd5);
        m2.j("MicroMsg.Aa.AAImagUpload", "uploadsns cdndone pass: " + (System.currentTimeMillis() - hVar.f275168d) + " " + gVar.field_filemd5, null);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
