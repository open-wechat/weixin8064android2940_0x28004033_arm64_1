package d64;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f208429d;

    public d(c cVar) {
        this.f208429d = cVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        o.g(mediaId, "mediaId");
        o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        o.g(mediaId, "mediaId");
        if (i16 == -21005) {
            return 0;
        }
        c cVar = this.f208429d;
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.TextStatus.TextStatusUploader", "cdntra cdnCallback2 clientid:%s startRet:%d proginfo:[%s] res:[%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
            ((m) cVar).a(0, true, gVar);
            return 0;
        }
        if (gVar == null || gVar.field_retCode == 0) {
            if (i16 != 0) {
                m2.j("MicroMsg.TextStatus.TextStatusUploader", "cdntra cdnCallback4 clientid:%s startRet:%d proginfo:[%s] res:[%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
                ((m) cVar).a(i16, false, gVar);
            }
            return 0;
        }
        m2.j("MicroMsg.TextStatus.TextStatusUploader", "cdntra cdnCallback3 clientid:%s startRet:%d proginfo:[%s] res:[%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
        ((m) cVar).a(gVar.field_retCode, false, gVar);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        o.g(mediaId, "mediaId");
        o.g(inbuf, "inbuf");
        return null;
    }
}
