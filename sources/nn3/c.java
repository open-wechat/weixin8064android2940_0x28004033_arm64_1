package nn3;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public final class c implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f312850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f312851e;

    public c(q qVar, w wVar) {
        this.f312850d = qVar;
        this.f312851e = wVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        m2.j("MicroMsg.AIScanImageCdnUploadUtil", "checkCDNImage getCdnAuthInfo, mediaId = " + str, null);
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        q qVar = this.f312850d;
        if (i16 != 0) {
            m2.e("MicroMsg.AIScanImageCdnUploadUtil", "checkCDNImage AIScanImageCdnUploader upload start fail: " + i16, null);
            ((u) qVar).a(new x(3, 402));
            return 0;
        }
        StringBuilder sb6 = new StringBuilder("checkCDNImage callback, mediaId:");
        sb6.append(str);
        sb6.append(" len:");
        sb6.append(fVar != null ? Long.valueOf(fVar.field_finishedLength) : null);
        sb6.append(", totalLen:");
        sb6.append(fVar != null ? Long.valueOf(fVar.field_toltalLength) : null);
        sb6.append(", sceneResult.retCode: ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        m2.j("MicroMsg.AIScanImageCdnUploadUtil", sb6.toString(), null);
        if (gVar != null) {
            if (gVar.field_retCode != 0) {
                m2.e("MicroMsg.AIScanImageCdnUploadUtil", "checkCDNImage result fail: " + gVar.field_retCode, null);
                ((u) qVar).a(new x(3, 403));
            } else {
                m2.j("MicroMsg.AIScanImageCdnUploadUtil", "checkCDNImage success", null);
                x xVar = new x(0, 0);
                int i17 = this.f312851e.f312903c;
                String field_fileId = gVar.field_fileId;
                kotlin.jvm.internal.o.f(field_fileId, "field_fileId");
                xVar.f312908c = field_fileId;
                String field_aesKey = gVar.field_aesKey;
                kotlin.jvm.internal.o.f(field_aesKey, "field_aesKey");
                xVar.f312909d = field_aesKey;
                ((u) qVar).a(xVar);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        m2.j("MicroMsg.AIScanImageCdnUploadUtil", "decodePrepareResponse, mediaId = %s", str);
        return new byte[0];
    }
}
