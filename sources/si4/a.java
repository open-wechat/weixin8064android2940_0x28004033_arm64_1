package si4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import kotlin.Result;
import kotlinx.coroutines.q;

/* loaded from: classes3.dex */
public final class a implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f356656d;

    public a(q qVar) {
        this.f356656d = qVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, f fVar, g gVar, boolean z16) {
        if (gVar == null) {
            return 0;
        }
        m2.j("MicroMsg.FTSImageRecognizeUploader", "[uploadImage] upload end,field_retCode:" + gVar.field_retCode + ",field_fileUrl:" + gVar.field_fileUrl, null);
        int i17 = gVar.field_retCode;
        q qVar = this.f356656d;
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
