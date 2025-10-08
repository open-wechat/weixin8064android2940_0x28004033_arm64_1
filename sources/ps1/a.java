package ps1;

import android.content.Intent;
import com.tencent.mm.plugin.downloader.model.FileDownloadService;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClient;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import oq4.l;
import qd3.p;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f330479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f330480e;

    public a(h hVar, os1.a aVar) {
        this.f330480e = hVar;
        this.f330479d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f330480e;
        os1.a aVar = this.f330479d;
        int iStartDownloadTask = -1;
        try {
            com.tencent.mm.plugin.downloader.api.f.c(aVar.field_appId, aVar.field_downloadUrl, aVar.field_secondaryUrl);
            p.ya().d(aVar.field_appId);
            TMAssistantDownloadSDKClient tMAssistantDownloadSDKClientJ = hVar.j();
            String str = aVar.field_downloadUrl;
            iStartDownloadTask = tMAssistantDownloadSDKClientJ.startDownloadTask(str, aVar.field_secondaryUrl, aVar.field_fileSize, 0, "resource/tm.android.unknown", z0.f(str), aVar.field_autoDownload, hVar.f330500i);
            if (iStartDownloadTask == 0) {
                TMAssistantDownloadTaskInfo downloadTaskState = hVar.j().getDownloadTaskState(aVar.field_downloadUrl);
                String str2 = downloadTaskState.mSavePath;
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "Task Info from TMAssistant: URL: %s, PATH: %s, fileLen: %d, receiveLen: %d", aVar.field_downloadUrl, str2, Long.valueOf(w6.l(str2)), Long.valueOf(downloadTaskState.mReceiveDataLen));
                aVar.field_status = 1;
                aVar.field_startTime = System.currentTimeMillis();
                long j16 = downloadTaskState.mReceiveDataLen;
                aVar.field_startSize = j16;
                aVar.field_filePath = downloadTaskState.mSavePath;
                aVar.field_downloadedSize = j16;
                aVar.field_totalSize = downloadTaskState.mTotalDataLen;
                m0.k(aVar);
                hVar.f330499h.add(Long.valueOf(aVar.field_downloadId));
                h.g(hVar, aVar.field_downloadUrl, downloadTaskState.mState, 0, true);
                hVar.f91849a.i(aVar.field_downloadId, downloadTaskState.mSavePath);
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "addDownloadTask: id: %d, url: %s, path: %s", Long.valueOf(aVar.field_downloadId), aVar.field_downloadUrl, aVar.field_filePath);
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
            TMAssistantDownloadTaskInfo downloadTaskState2 = hVar.j().getDownloadTaskState(aVar.field_downloadUrl);
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVar.field_finishTime = jCurrentTimeMillis;
            aVar.field_startTime = jCurrentTimeMillis;
            aVar.field_status = 6;
            aVar.field_filePath = downloadTaskState2.mSavePath;
            long j17 = downloadTaskState2.mReceiveDataLen;
            aVar.field_startSize = j17;
            aVar.field_downloadedSize = j17;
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
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "Adding task to TMAssistant failed: ", e17.getMessage());
            aVar.field_errCode = 102;
            aVar.field_status = 4;
            m0.k(aVar);
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "Adding Task via TMAssistant Failed: %d, url: %s", Integer.valueOf(iStartDownloadTask), aVar.field_downloadUrl);
            hVar.f91849a.c(aVar.field_downloadId, 102, false);
        }
    }
}
