package ju2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class k implements ip.a {

    /* renamed from: c */
    public static k f284314c;

    /* renamed from: a */
    public final Map f284315a = new ConcurrentHashMap();

    /* renamed from: b */
    public final CdnLogic.DownloadCallback f284316b = new i(this);

    public static void b(k kVar, String str, int i16, int i17, String str2, boolean z16) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) kVar.f284315a;
        m2.j("PagCdnDownloader", "updateDownloadState, mediaId = %s, state = %d, errCode= %d, errMsg = %s, containCallback = %b", str, numValueOf, numValueOf2, str2, Boolean.valueOf(concurrentHashMap.containsKey(str)));
        if (concurrentHashMap.containsKey(str)) {
            ip.b bVar = ((j) concurrentHashMap.get(str)).f284312a;
            if (bVar == null) {
                m2.e("PagCdnDownloader", "error proxy_callback null", null);
            } else if (i16 == 3) {
                bVar.a(str, ((j) concurrentHashMap.get(str)).f284313b, z16);
            } else {
                bVar.b(str, i17, z16);
            }
        }
    }

    @Override // ip.a
    public int a(String str, String str2, int i16, ip.b bVar) {
        m2.j("PagCdnDownloader", "addDownloadTask: %s filepath:%s", str, str2);
        char[] cArr = z2.f182641a;
        String strB = z2.b(str.getBytes());
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.queueTimeoutSeconds = 60;
        c2CDownloadRequest.transforTimeoutSeconds = 60;
        c2CDownloadRequest.taskStartTime = jCurrentTimeMillis;
        c2CDownloadRequest.fileKey = strB;
        c2CDownloadRequest.url = str;
        c2CDownloadRequest.setSavePath(str2);
        j jVar = new j(null);
        jVar.f284312a = bVar;
        jVar.f284313b = str2;
        ((ConcurrentHashMap) this.f284315a).put(strB, jVar);
        int iStartHttpsDownload = CdnLogic.startHttpsDownload(c2CDownloadRequest, this.f284316b);
        m2.j("PagCdnDownloader", "addDownloadTask: " + iStartHttpsDownload, null);
        return iStartHttpsDownload;
    }
}
