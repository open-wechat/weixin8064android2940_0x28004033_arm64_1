package md2;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class g0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f304042d;

    public g0(kotlinx.coroutines.q qVar) {
        this.f304042d = qVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (gVar == null) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUploadUtil", "[uploadCryptoImage] upload end,field_retCode:" + gVar.field_retCode + ",field_fileUrl:" + gVar.field_fileUrl, null);
        int i17 = gVar.field_retCode;
        kotlinx.coroutines.q qVar = this.f304042d;
        if (i17 != 0 || x8.K0(gVar.field_fileUrl)) {
            qVar.resumeWith(Result.m311constructorimpl(null));
            return 0;
        }
        Result.Companion companion = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(gVar.field_fileUrl));
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
