package e84;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class d extends a {

    /* renamed from: d */
    public final /* synthetic */ h f219769d;

    public d(h hVar) {
        this.f219769d = hVar;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        h hVar = this.f219769d;
        if (o.b(str, hVar.f219775b)) {
            StringBuilder sb6 = new StringBuilder("onC2CDownloadCompleted mediaId:");
            sb6.append(hVar.f219775b);
            sb6.append(" onC2CDownloadCompleted result:");
            sb6.append(c2CDownloadResult != null ? Integer.valueOf(c2CDownloadResult.errorCode) : null);
            m2.j("MicroMsg.TingTPResourceLoader", sb6.toString(), null);
            boolean z16 = false;
            if (c2CDownloadResult != null && c2CDownloadResult.errorCode == 0) {
                z16 = true;
            }
            if (!z16) {
                if (c2CDownloadResult == null || c2CDownloadResult.errorCode == 0) {
                    return;
                }
                hVar.f219777d.invoke("download error: " + c2CDownloadResult.errorCode);
                return;
            }
            hVar.f219783j = true;
            try {
                String field_fullpath = hVar.f219791r.field_fullpath;
                o.f(field_fullpath, "field_fullpath");
                m2.j("MicroMsg.TingTPResourceLoader", "markDownloadCompleted createNewFile ret: " + w6.e(field_fullpath.concat(".finish")), null);
            } catch (Exception e16) {
                m2.s("MicroMsg.TingTPResourceLoader", "markDownloadCompleted createNewFile failed e " + e16.getMessage(), null);
            }
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
        h hVar = this.f219769d;
        if (o.b(str, hVar.f219775b)) {
            m2.j("MicroMsg.TingTPResourceLoader", "onDownloadProgressChanged mediaId:" + hVar.f219775b + " onProgress finished:" + j16 + " total:" + j17, null);
            if (hVar.f219782i <= 0 && j17 > 0) {
                hVar.f219782i = j17;
                l lVar = hVar.f219790q;
                if (lVar != null) {
                    lVar.invoke(Long.valueOf(j17));
                }
            }
            if (j16 > 0) {
                hVar.e();
            }
        }
    }
}
