package ls1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class h implements ip.a {

    /* renamed from: c */
    public static h f300229c;

    /* renamed from: a */
    public final Map f300230a = new ConcurrentHashMap();

    /* renamed from: b */
    public final CdnLogic.DownloadCallback f300231b = new f(this);

    public static void b(h hVar, String str, int i16, int i17, String str2, boolean z16) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hVar.f300230a;
        m2.j("ChannelPatchDownloader", "updateDownloadState, mediaId = %s, state = %d, errCode= %d, errMsg = %s, containCallback = %b", str, numValueOf, numValueOf2, str2, Boolean.valueOf(concurrentHashMap.containsKey(str)));
        if (concurrentHashMap.containsKey(str)) {
            ip.b bVar = ((g) concurrentHashMap.get(str)).f300227a;
            if (bVar == null) {
                m2.e("ChannelPatchDownloader", "error proxy_callback null", null);
            } else if (i16 == 3) {
                bVar.a(str, ((g) concurrentHashMap.get(str)).f300228b, z16);
            } else {
                bVar.b(str, i17, z16);
            }
        }
    }

    @Override // ip.a
    public int a(String str, String str2, int i16, ip.b bVar) {
        m2.j("ChannelPatchDownloader", "addDownloadTask: %s filepath:%s", str, str2);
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
        g gVar = new g(null);
        gVar.f300227a = bVar;
        gVar.f300228b = str2;
        ((ConcurrentHashMap) this.f300230a).put(strB, gVar);
        int iStartHttpsDownload = CdnLogic.startHttpsDownload(c2CDownloadRequest, this.f300231b);
        m2.j("ChannelPatchDownloader", "addDownloadTask: " + iStartHttpsDownload, null);
        return iStartHttpsDownload;
    }
}
