package ac1;

import com.tencent.mm.plugin.appbrand.shortlink.WxaShortLinkRiskManager$UploadResult;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes6.dex */
public final class g0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f2308d;

    public g0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f2308d = rVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        com.tencent.mm.ipcinvoker.r rVar = this.f2308d;
        if (gVar == null) {
            if (rVar != null) {
                rVar.a(new WxaShortLinkRiskManager$UploadResult(false, null, 2, null));
            }
            return 0;
        }
        if (i16 != 0) {
            if (rVar != null) {
                rVar.a(new WxaShortLinkRiskManager$UploadResult(false, null, 2, null));
            }
            m2.j("MicroMsg.WxaShortLinkRiskManager", "cdn upload failed, startRet : %d", Integer.valueOf(i16));
            return 0;
        }
        int i17 = gVar.field_retCode;
        if (i17 != 0) {
            m2.e("MicroMsg.WxaShortLinkRiskManager", "cdn upload failed, retCode:%d sceneResult[%s]", Integer.valueOf(i17), gVar);
            if (rVar != null) {
                rVar.a(new WxaShortLinkRiskManager$UploadResult(false, null, 2, null));
            }
        } else {
            m2.j("MicroMsg.WxaShortLinkRiskManager", "cdn upload success, media id : %s  file url=%s   thumb url=%s", str, gVar.field_fileUrl, gVar.field_thumbUrl);
            if (rVar != null) {
                String field_fileUrl = gVar.field_fileUrl;
                kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
                rVar.a(new WxaShortLinkRiskManager$UploadResult(true, field_fileUrl));
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
