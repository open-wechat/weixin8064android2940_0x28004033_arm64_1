package xn1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dm.j;
import dm.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import qn1.d;

/* loaded from: classes14.dex */
public class c implements ip.a {

    /* renamed from: c */
    public static c f425457c;

    /* renamed from: a */
    public final Map f425458a = new ConcurrentHashMap();

    /* renamed from: b */
    public final j f425459b = new a(this);

    public static void b(c cVar, String str, int i16, int i17, String str2, boolean z16) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cVar.f425458a;
        m2.j("FileDownloaderWAGameProxy", "updateDownloadState, mediaId = %s, state = %d, errCode= %d, errMsg = %s, containCallback = %b", str, numValueOf, numValueOf2, str2, Boolean.valueOf(concurrentHashMap.containsKey(str)));
        if (concurrentHashMap.containsKey(str)) {
            ip.b bVar = ((b) concurrentHashMap.get(str)).f425455a;
            if (bVar == null) {
                m2.e("FileDownloaderWAGameProxy", "error proxy_callback null", null);
            } else if (i16 == 3) {
                bVar.a(str, ((b) concurrentHashMap.get(str)).f425456b, z16);
            } else {
                bVar.b(str, i17, z16);
            }
        }
    }

    @Override // ip.a
    public int a(String str, String str2, int i16, ip.b bVar) {
        m2.j("FileDownloaderWAGameProxy", "addDownloadTask: %s filepath:%s", str, str2);
        l lVar = new l();
        lVar.f214947d = "task_FileDownloaderWAGameProxy";
        lVar.field_mediaId = str;
        lVar.field_fullpath = str2;
        lVar.f214975z = str;
        lVar.field_fileType = CodecError.QUEUEINPUTBUFFER_CODEC_EXCEPTION;
        lVar.f214949f = this.f425459b;
        lVar.A = 60;
        lVar.B = 600;
        lVar.C = false;
        b bVar2 = new b(this, null);
        bVar2.f425455a = bVar;
        bVar2.f425456b = str2;
        ((ConcurrentHashMap) this.f425458a).put(str, bVar2);
        int iA = d.e().a(lVar);
        m2.j("FileDownloaderWAGameProxy", "addDownloadTask: " + iA, null);
        return iA;
    }
}
