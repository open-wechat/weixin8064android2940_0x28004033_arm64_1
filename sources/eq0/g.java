package eq0;

import com.tencent.mm.sdk.platformtools.m2;
import dm.j;
import java.io.ByteArrayOutputStream;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f223086d;

    public g(Continuation continuation) {
        this.f223086d = continuation;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String string;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        if (gVar == null || (string = gVar.toString()) == null) {
            string = "null";
        }
        objArr[2] = string;
        m2.j("RecommendTitleService", "on cdn callback  mediaId = %s, startRet = %d, sceneResult %s", objArr);
        StringBuilder sb6 = new StringBuilder("on cdn callback  progressInfo = ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.field_status) : null);
        sb6.append(' ');
        m2.j("RecommendTitleService", sb6.toString(), null);
        if (!(str == null || str.length() == 0) && i16 == 0 && gVar != null) {
            String field_fileUrl = gVar.field_fileUrl;
            o.f(field_fileUrl, "field_fileUrl");
            if ((field_fileUrl.length() > 0) && gVar.field_retCode == 0) {
                Result.Companion companion = Result.INSTANCE;
                this.f223086d.resumeWith(Result.m311constructorimpl(gVar.field_fileUrl));
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
