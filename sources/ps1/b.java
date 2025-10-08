package ps1;

import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rs1.m;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f330481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f330482e;

    public b(h hVar, long j16) {
        this.f330482e = hVar;
        this.f330481d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f330482e;
        long j16 = this.f330481d;
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return;
        }
        try {
            hVar.j().cancelDownloadTask(aVarC.field_downloadUrl);
            w6.h(aVarC.field_filePath);
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "removeDownloadTask, delete file, path: %s", aVarC.field_filePath);
            hVar.f330499h.remove(Long.valueOf(aVarC.field_downloadId));
            hVar.h(aVarC.field_downloadUrl);
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "removeDownloadTask: status = " + aVarC.field_status, null);
            if (aVarC.field_status == 5) {
                return;
            }
            aVarC.field_status = 5;
            aVarC.field_finishTime = System.currentTimeMillis();
            m0.k(aVarC);
            long jK1 = x8.k1((Long) hVar.f330502k.get(aVarC.field_downloadUrl), aVarC.field_startTime);
            long jK12 = x8.k1((Long) hVar.f330501j.get(aVarC.field_downloadUrl), aVarC.field_startSize);
            m.a(aVarC.field_downloadId, (((r7 - jK12) * 1000.0f) / (System.currentTimeMillis() - jK1)) / 1048576.0f, (int) ((aVarC.field_downloadedSize / aVarC.field_totalSize) * 100.0f));
            hVar.f91849a.g(aVarC.field_downloadId);
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "removeDownloadTask: id: %d, path: %s", Long.valueOf(j16), aVarC.field_filePath);
        } catch (Exception e16) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "TMAssistant remove task failed: " + e16.toString(), null);
        }
    }
}
