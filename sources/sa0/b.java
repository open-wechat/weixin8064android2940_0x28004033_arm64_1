package sa0;

import b94.p4;
import com.tencent.mm.sdk.platformtools.m2;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f354214d;

    public b(a aVar) {
        this.f354214d = aVar;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        o.g(mediaId, "mediaId");
        o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, f fVar, g gVar, boolean z16) {
        o.g(mediaId, "mediaId");
        a aVar = this.f354214d;
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.Ting.TingAudioUploader", "cdn upload success, clientId: %s, startRet: %d, progressInfo: [%s], res: [%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
            String field_fileUrl = gVar.field_fileUrl;
            o.f(field_fileUrl, "field_fileUrl");
            ((p4) aVar).a(0, true, field_fileUrl, gVar);
            return 0;
        }
        if (gVar == null || gVar.field_retCode == 0) {
            if (i16 != 0) {
                m2.j("MicroMsg.Ting.TingAudioUploader", "cdn upload fail, startRet is not 0, clientId: %s, startRet: %d, progressInfo: [%s], res: [%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
                ((p4) aVar).a(i16, false, "", gVar);
            }
            return 0;
        }
        m2.j("MicroMsg.Ting.TingAudioUploader", "cdn upload fail, retCode is not 0, clientId: %s, startRet: %d, progressInfo: [%s], res: [%s]", mediaId, Integer.valueOf(i16), fVar, gVar);
        ((p4) aVar).a(gVar.field_retCode, false, "", gVar);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        o.g(mediaId, "mediaId");
        o.g(inbuf, "inbuf");
        return null;
    }
}
