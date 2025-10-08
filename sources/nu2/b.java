package nu2;

import com.tencent.mm.sdk.platformtools.m2;
import dm.j;
import du2.i;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f314750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f314751e;

    public b(i iVar, String str) {
        this.f314750d = iVar;
        this.f314751e = str;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        o.g(mediaId, "mediaId");
        o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String string;
        String string2;
        o.g(mediaId, "mediaId");
        Object[] objArr = new Object[4];
        objArr[0] = mediaId;
        objArr[1] = Integer.valueOf(i16);
        String str = "null";
        if (fVar == null || (string = fVar.toString()) == null) {
            string = "null";
        }
        objArr[2] = string;
        if (gVar != null && (string2 = gVar.toString()) != null) {
            str = string2;
        }
        objArr[3] = str;
        m2.j("MicroMsg.ChatRoomMediaDownloader", "on cdn callback mediaId = %s, startRet = %d, keep_ProgressInfo = %s, keep_SceneResult = %s", objArr);
        if (i16 == -21005) {
            m2.j("MicroMsg.ChatRoomMediaDownloader", "duplicate request, ignore this request, media id is %s", mediaId);
            return 0;
        }
        i iVar = this.f314750d;
        if (i16 != 0) {
            m2.e("MicroMsg.ChatRoomMediaDownloader", "start failed : %d, media id is :%s", Integer.valueOf(i16), mediaId);
            iVar.b(false, i16, mediaId, "");
            return 0;
        }
        if (fVar == null) {
            if (gVar != null) {
                int i17 = gVar.field_retCode;
                if (i17 != 0) {
                    m2.e("MicroMsg.ChatRoomMediaDownloader", "cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", mediaId, Integer.valueOf(i17), gVar);
                    iVar.b(false, gVar.field_retCode, mediaId, "");
                } else {
                    m2.j("MicroMsg.ChatRoomMediaDownloader", "cdn trans suceess, media id : %s", mediaId);
                    iVar.b(true, 0, mediaId, this.f314751e);
                }
            }
            return 0;
        }
        m2.j("MicroMsg.ChatRoomMediaDownloader", "progressInfo : %s", fVar.toString());
        long j16 = fVar.field_toltalLength;
        long j17 = 0;
        long j18 = j16 > 0 ? (fVar.field_finishedLength * 100) / j16 : 0L;
        if (j18 >= 0) {
            j17 = 100;
            if (j18 <= 100) {
                j17 = j18;
            }
        }
        iVar.a((int) j17, mediaId);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        o.g(mediaId, "mediaId");
        o.g(inbuf, "inbuf");
        return null;
    }
}
