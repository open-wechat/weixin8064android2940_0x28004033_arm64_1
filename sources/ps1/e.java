package ps1;

import android.content.Intent;
import com.tencent.mm.autogen.events.GameWatchReportEvent;
import com.tencent.mm.plugin.downloader.model.FileDownloadService;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClient;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import dl.ye;
import java.util.Iterator;
import oq4.l;
import rs1.m;

/* loaded from: classes9.dex */
public class e implements ITMAssistantDownloadSDKClientListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f330486a;

    public e(h hVar) {
        this.f330486a = hVar;
    }

    @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener
    public void OnDownloadSDKTaskProgressChanged(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, String str, long j16, long j17) {
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "getDownloadInfoByURL failed", null);
            return;
        }
        h hVar = this.f330486a;
        Long lValueOf = Long.valueOf(x8.r1((Long) hVar.f330501j.get(aVarE.field_downloadUrl)));
        if (lValueOf.longValue() == 0) {
            lValueOf = Long.valueOf(j16);
            hVar.f330501j.put(aVarE.field_downloadUrl, Long.valueOf(j16));
        }
        long jLongValue = j16 - lValueOf.longValue();
        if (j17 == 0) {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "onDownloadTaskProgressChanged, totalDataLen = 0", null);
        } else {
            int i16 = (int) ((j16 / j17) * 100.0f);
            if ((jLongValue * 100) / j17 >= 1) {
                long jK1 = x8.k1((Long) hVar.f330502k.get(aVarE.field_downloadUrl), aVarE.field_startTime);
                long jCurrentTimeMillis = System.currentTimeMillis();
                m.a(aVarE.field_downloadId, ((jLongValue * 1000.0f) / (jCurrentTimeMillis - jK1)) / 1048576.0f, i16);
                hVar.f330502k.put(aVarE.field_downloadUrl, Long.valueOf(jCurrentTimeMillis));
                hVar.f330501j.put(aVarE.field_downloadUrl, Long.valueOf(j16));
            }
        }
        Long l16 = (Long) hVar.f330497f.get(str);
        Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
        if (l16 != null) {
            long jLongValue2 = lValueOf2.longValue() - l16.longValue();
            if (jLongValue2 > 0 && jLongValue2 < 500) {
                return;
            }
        }
        hVar.f330497f.put(str, lValueOf2);
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "onProgressChanged", null);
        h.g(hVar, str, 2, (int) ((100 * j16) / j17), false);
        long j18 = aVarE.field_downloadId;
        os1.b bVarF = m0.f();
        if (bVarF != null) {
            bVarF.execSQL("FileDownloadInfo", "update FileDownloadInfo set downloadedSize = " + j16 + ",totalSize= " + j17 + " where downloadId = " + j18);
        }
        hVar.f91849a.f(aVarE.field_downloadId, str, j16, j17);
    }

    @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener
    public void OnDownloadSDKTaskStateChanged(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, String str, int i16, int i17, String str2, boolean z16, boolean z17) {
        TMAssistantDownloadTaskInfo downloadTaskState;
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "OnDownloadSDKTaskStateChanged State: " + i16 + " | ErrorCode: " + i17 + " | ErrorMsg: " + str2, null);
        os1.a aVarE = m0.e(str);
        if (aVarE == null) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "getDownloadInfoByURL failed", null);
            return;
        }
        Integer numValueOf = Integer.valueOf(i16);
        Long lValueOf = Long.valueOf(aVarE.field_downloadId);
        String str3 = aVarE.field_filePath;
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "State: %d, Id: %d, Path: %s, File Exists: %b, URL: %s", numValueOf, lValueOf, str3, Boolean.valueOf(w6.k(str3)), str);
        h hVar = this.f330486a;
        if (i16 != 1 && i16 != 2) {
            FileDownloadTaskInfo fileDownloadTaskInfoD = hVar.d(aVarE.field_downloadId);
            long jK1 = x8.k1((Long) hVar.f330502k.get(aVarE.field_downloadUrl), aVarE.field_startTime);
            long jK12 = x8.k1((Long) hVar.f330501j.get(aVarE.field_downloadUrl), aVarE.field_startSize);
            long jCurrentTimeMillis = System.currentTimeMillis() - jK1;
            float f16 = (((r12 - jK12) * 1000.0f) / jCurrentTimeMillis) / 1048576.0f;
            m.a(aVarE.field_downloadId, f16, (int) ((fileDownloadTaskInfoD.f91606m / fileDownloadTaskInfoD.f91607n) * 100.0f));
            hVar.f330501j.remove(aVarE.field_downloadUrl);
            hVar.f330502k.remove(aVarE.field_downloadUrl);
        }
        try {
            downloadTaskState = hVar.j().getDownloadTaskState(aVarE.field_downloadUrl);
        } catch (Exception unused) {
            downloadTaskState = null;
        }
        if (i16 == 2) {
            aVarE.field_status = 1;
            if (downloadTaskState != null) {
                aVarE.field_filePath = downloadTaskState.mSavePath;
            }
            m0.k(aVarE);
            return;
        }
        if (i16 == 3) {
            aVarE.field_finishTime = System.currentTimeMillis();
            aVarE.field_status = 2;
            m0.k(aVarE);
            hVar.h(str);
            hVar.f330499h.remove(Long.valueOf(aVarE.field_downloadId));
            hVar.f91849a.e(aVarE.field_downloadId);
            return;
        }
        if (i16 != 4) {
            if (i16 != 5) {
                return;
            }
            if (i17 == 601 || i17 == 602 || i17 == 603 || i17 == 605 || i17 == 606) {
                hVar.f330504m.c(240000L, 240000L);
            }
            if (w4.y(a3.f181960a) && aVarE.field_downloadInWifi) {
                aVarE.field_downloadInWifi = false;
                aVarE.field_reserveInWifi = false;
            }
            h.g(hVar, str, i16, 0, false);
            hVar.f330499h.remove(Long.valueOf(aVarE.field_downloadId));
            aVarE.field_finishTime = System.currentTimeMillis();
            aVarE.field_errCode = i17;
            aVarE.field_status = 4;
            m0.k(aVarE);
            hVar.f91849a.c(aVarE.field_downloadId, i17, z16);
            return;
        }
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "TMAssistant Download Succeed event received", null);
        aVarE.field_status = 6;
        aVarE.field_finishTime = System.currentTimeMillis();
        long j16 = aVarE.field_totalSize;
        aVarE.field_downloadedSize = j16;
        if (downloadTaskState != null) {
            aVarE.field_filePath = downloadTaskState.mSavePath;
        }
        m2.j("MicroMsg.FileDownloaderImplTMAssistant", "download succeed, downloadedSize = %d, startSize = %d", Long.valueOf(j16), Long.valueOf(aVarE.field_startSize));
        m0.k(aVarE);
        hVar.f91849a.b(aVarE.field_downloadId);
        if (z17) {
            GameWatchReportEvent gameWatchReportEvent = new GameWatchReportEvent();
            String str4 = aVarE.field_appId;
            ye yeVar = gameWatchReportEvent.f51717g;
            yeVar.f214640a = str4;
            yeVar.f214641b = 6;
            gameWatchReportEvent.e();
        }
        Intent intent = new Intent();
        intent.putExtra(FileDownloadService.f91596n, 1);
        intent.setClass(hVar.f330495d, FileDownloadService.class);
        intent.putExtra(FileDownloadService.f91595m, aVarE.field_downloadId);
        intent.putExtra(FileDownloadService.f91599q, z16);
        try {
            l.A(intent);
        } catch (Exception e16) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", e16.getMessage(), null);
        }
        hVar.h(str);
        hVar.f330499h.remove(Long.valueOf(aVarE.field_downloadId));
    }

    @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener
    public void OnDwonloadSDKServiceInvalid(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient) {
        m2.e("MicroMsg.FileDownloaderImplTMAssistant", "TMAssistant Service unavailable", null);
        h hVar = this.f330486a;
        Iterator it = hVar.f330499h.iterator();
        while (it.hasNext()) {
            os1.a aVarC = m0.c(((Long) it.next()).longValue());
            if (aVarC != null) {
                aVarC.field_finishTime = System.currentTimeMillis();
                aVarC.field_status = 4;
                aVarC.field_errCode = 101;
                m0.k(aVarC);
                hVar.f91849a.c(aVarC.field_downloadId, 101, false);
                h.g(hVar, aVarC.field_downloadUrl, 5, 0, false);
            }
        }
        hVar.f330499h.clear();
    }
}
