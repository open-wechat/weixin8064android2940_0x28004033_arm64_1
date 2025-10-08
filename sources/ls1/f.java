package ls1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class f implements CdnLogic.DownloadCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f300226d;

    public f(h hVar) {
        this.f300226d = hVar;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        int i16 = c2CDownloadResult.errorCode;
        if (i16 != 0) {
            h.b(this.f300226d, str, 4, i16, "", false);
        } else {
            h.b(this.f300226d, str, 3, i16, "", false);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f300226d.f300230a;
        concurrentHashMap.containsKey(str);
        if (concurrentHashMap.containsKey(str)) {
            ip.b bVar = ((g) concurrentHashMap.get(str)).f300227a;
            if (bVar == null) {
                m2.e("ChannelPatchDownloader", "error proxy_callback null", null);
            } else {
                bVar.c(str, j16, j17);
            }
        }
    }
}
