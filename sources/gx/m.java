package gx;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@cv4.b
/* loaded from: classes9.dex */
public class m extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.downloader.model.b0[] f256714d = {null};

    public final void aa(os1.a aVar) {
        aVar.field_downloadType = 3;
        com.tencent.mm.plugin.downloader.model.m0.k(aVar);
        com.tencent.mm.plugin.downloader.model.r0 r0VarI = com.tencent.mm.plugin.downloader.model.r0.i();
        long j16 = aVar.field_downloadId;
        r0VarI.getClass();
        m2.j("MicroMsg.FileDownloadManager", "resumeDownloadTask, id = " + j16, null);
        m2.j("MicroMsg.FileDownloadManager", "gamelog.restart,resumeDownloadTaskWhenProcessRestart id = " + j16, null);
        if (!r0VarI.m(j16)) {
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC == null || aVarC.field_downloaderType != 3) {
                ps1.h hVarL = r0VarI.l();
                hVarL.getClass();
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "resumeDownloadTaskWhenProcessRestart, id = " + j16, null);
                hVarL.k(j16, false);
            } else {
                com.tencent.mm.plugin.downloader.model.b0 b0VarG = r0VarI.g();
                b0VarG.getClass();
                m2.j("MicroMsg.FileCDNDownloader", "resumeDownloadTaskWhenProcessRestart, id = " + j16, null);
                b0VarG.i(j16, false);
            }
        }
        ns1.c cVar = new ns1.c();
        cVar.a(aVar);
        ns1.b.c(24, cVar);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        if (com.tencent.mm.plugin.downloader.event.c.f91546d == null) {
            com.tencent.mm.plugin.downloader.event.c.f91546d = new com.tencent.mm.plugin.downloader.event.c();
        }
        if (com.tencent.mm.plugin.downloader.event.c.f91547e == null) {
            com.tencent.mm.plugin.downloader.event.c.f91547e = new com.tencent.mm.plugin.downloader.event.a(null);
        }
        com.tencent.mm.plugin.downloader.model.r0.i().a(com.tencent.mm.plugin.downloader.event.c.f91546d);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        a3.f181960a.registerReceiver(com.tencent.mm.plugin.downloader.event.c.f91547e, intentFilter);
        com.tencent.mm.plugin.downloader.event.c.f91550h.alive();
        vu2.c.b().a("md5_check", new j(this));
        vu2.c.b().a("download_resume", new l(this));
        if (ms1.f.f306507a == null) {
            ms1.f.f306507a = new ms1.e(null);
        }
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter2.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            a3.f181960a.registerReceiver(ms1.f.f306507a, intentFilter2);
        } catch (Exception e16) {
            m2.e("MicroMsg.Downloader.NetWorkManager", e16.getMessage(), null);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.DownloaderFeatureService", "onAccountRelease", null);
        BroadcastReceiver broadcastReceiver = ms1.f.f306507a;
        if (broadcastReceiver != null) {
            try {
                a3.f181960a.unregisterReceiver(broadcastReceiver);
            } catch (Exception e16) {
                m2.e("MicroMsg.Downloader.NetWorkManager", e16.getMessage(), null);
            }
        }
        ms1.f.f306507a = null;
        com.tencent.mm.plugin.downloader.event.c cVar = com.tencent.mm.plugin.downloader.event.c.f91546d;
        com.tencent.mm.plugin.downloader.model.r0.i().s(com.tencent.mm.plugin.downloader.event.c.f91546d);
        a3.f181960a.unregisterReceiver(com.tencent.mm.plugin.downloader.event.c.f91547e);
        com.tencent.mm.plugin.downloader.event.c.f91546d = null;
        com.tencent.mm.plugin.downloader.event.c.f91547e = null;
        ((CopyOnWriteArraySet) com.tencent.mm.plugin.downloader.event.c.f91548f).clear();
        com.tencent.mm.plugin.downloader.event.c.f91550h.dead();
        ((ConcurrentHashMap) com.tencent.mm.plugin.downloader.api.f.f91544b).clear();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        new hs1.a(com.tencent.mm.plugin.downloader.model.b0.f91619j).startWatching();
    }
}
