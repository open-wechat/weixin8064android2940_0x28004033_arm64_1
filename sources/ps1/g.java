package ps1;

import android.content.Intent;
import com.tencent.mm.plugin.downloader.model.FileDownloadService;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClient;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import oq4.l;
import qd3.p;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f330490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f330491e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f330492f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f330493g;

    public g(h hVar, os1.a aVar, boolean z16, long j16) {
        this.f330493g = hVar;
        this.f330490d = aVar;
        this.f330491e = z16;
        this.f330492f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        h hVar = this.f330493g;
        os1.a aVar = this.f330490d;
        try {
            com.tencent.mm.plugin.downloader.api.f.c(aVar.field_appId, aVar.field_downloadUrl, aVar.field_secondaryUrl);
            p.ya().d(aVar.field_appId);
            TMAssistantDownloadTaskInfo downloadTaskState = hVar.j().getDownloadTaskState(aVar.field_downloadUrl);
            if (downloadTaskState != null && ((i16 = downloadTaskState.mState) == 1 || i16 == 2)) {
                m2.s("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask, is running", null);
                return;
            }
            TMAssistantDownloadSDKClient tMAssistantDownloadSDKClientJ = hVar.j();
            String str = aVar.field_downloadUrl;
            int iStartDownloadTask = tMAssistantDownloadSDKClientJ.startDownloadTask(str, aVar.field_secondaryUrl, aVar.field_fileSize, 0, "resource/tm.android.unknown", z0.f(str), aVar.field_autoDownload, hVar.f330500i);
            TMAssistantDownloadTaskInfo downloadTaskState2 = hVar.j().getDownloadTaskState(aVar.field_downloadUrl);
            if (iStartDownloadTask == 0) {
                aVar.field_status = 1;
                aVar.field_startTime = System.currentTimeMillis();
                aVar.field_filePath = downloadTaskState2.mSavePath;
                aVar.field_totalSize = downloadTaskState2.mTotalDataLen;
                aVar.field_status = 1;
                m0.k(aVar);
                hVar.f330499h.add(Long.valueOf(aVar.field_downloadId));
                h.g(hVar, aVar.field_downloadUrl, 2, 0, true);
                if (this.f330491e) {
                    hVar.f91849a.h(aVar.field_downloadId, aVar.field_filePath);
                }
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask: %d", Long.valueOf(this.f330492f));
                return;
            }
            if (iStartDownloadTask == 1) {
                aVar.field_status = 4;
                aVar.field_errCode = 803;
                m0.k(aVar);
                hVar.f91849a.c(aVar.field_downloadId, 803, false);
                return;
            }
            if (iStartDownloadTask == 2) {
                aVar.field_status = 4;
                aVar.field_errCode = 104;
                m0.k(aVar);
                hVar.f91849a.c(aVar.field_downloadId, 104, false);
                return;
            }
            if (iStartDownloadTask == 3) {
                aVar.field_status = 4;
                aVar.field_errCode = 700;
                m0.k(aVar);
                hVar.f91849a.c(aVar.field_downloadId, 700, false);
                return;
            }
            if (iStartDownloadTask != 4) {
                if (iStartDownloadTask != 5) {
                    return;
                }
                aVar.field_startTime = System.currentTimeMillis();
                aVar.field_status = 1;
                m0.k(aVar);
                hVar.f330499h.add(Long.valueOf(aVar.field_downloadId));
                h.g(hVar, aVar.field_downloadUrl, 2, 0, true);
                return;
            }
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "file has existed", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVar.field_finishTime = jCurrentTimeMillis;
            aVar.field_startTime = jCurrentTimeMillis;
            aVar.field_status = 6;
            aVar.field_filePath = downloadTaskState2.mSavePath;
            long j16 = downloadTaskState2.mReceiveDataLen;
            aVar.field_startSize = j16;
            aVar.field_downloadedSize = j16;
            aVar.field_totalSize = downloadTaskState2.mTotalDataLen;
            m0.k(aVar);
            hVar.f91849a.b(aVar.field_downloadId);
            Intent intent = new Intent();
            intent.putExtra(FileDownloadService.f91596n, 1);
            intent.setClass(hVar.f330495d, FileDownloadService.class);
            intent.putExtra(FileDownloadService.f91595m, aVar.field_downloadId);
            try {
                l.A(intent);
            } catch (Exception e16) {
                m2.e("MicroMsg.FileDownloaderImplTMAssistant", e16.getMessage(), null);
            }
            hVar.f330499h.remove(Long.valueOf(aVar.field_downloadId));
        } catch (Exception e17) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTask: %s", e17.toString());
            m2.n("MicroMsg.FileDownloaderImplTMAssistant", e17, "", new Object[0]);
            aVar.field_status = 4;
            aVar.field_errCode = 103;
            m0.k(aVar);
            hVar.f91849a.c(aVar.field_downloadId, 103, false);
        }
    }
}
