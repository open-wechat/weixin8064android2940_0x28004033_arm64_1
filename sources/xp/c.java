package xp;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c implements CdnLogic.DownloadCallback {

    /* renamed from: d */
    public final /* synthetic */ d f425750d;

    public c(d dVar) {
        this.f425750d = dVar;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String filekey, CdnLogic.C2CDownloadResult result) {
        o.g(filekey, "filekey");
        o.g(result, "result");
        d dVar = this.f425750d;
        dVar.getClass();
        m2.j("MicroMsg.EmojiCdnHttpsFetcher", "onC2CDownloadCompleted: " + filekey + ", " + result.errorCode, null);
        if (result.errorCode != 0) {
            di5.l lVar = dVar.f425752b;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            dVar.b(false);
            return;
        }
        di5.l lVar2 = dVar.f425752b;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.TRUE);
        }
        dVar.b(true);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String filekey, long j16, long j17, boolean z16) {
        o.g(filekey, "filekey");
    }
}
