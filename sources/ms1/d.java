package ms1;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.downloader.model.b0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.Iterator;
import java.util.LinkedList;
import ps1.h;
import rg0.j1;
import rg0.m;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f306506d;

    public d(e eVar, Context context) {
        this.f306506d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        LinkedList linkedList2;
        if (!j1.a() || m.s()) {
            m2.e("MicroMsg.Downloader.NetWorkManager", "acc has not ready", null);
            return;
        }
        int i16 = w4.i(a3.f181960a);
        if (i16 == f.f306508b) {
            return;
        }
        f.f306508b = i16;
        m2.j("MicroMsg.Downloader.NetWorkManager", "onNetStateChange, netState = " + i16, null);
        if (!w4.s(this.f306506d)) {
            m2.s("MicroMsg.Downloader.NetWorkManager", "network is not connected", null);
            return;
        }
        if (!(i16 == 0)) {
            os1.b bVarF = m0.f();
            if (bVarF == null) {
                linkedList = null;
            } else {
                m2.j("MicroMsg.FileDownloadInfoStorage", "getDownloadInWifiRunningTasks, sql = select * from FileDownloadInfo where status=1 and downloadInWifi=1", null);
                Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo where status=1 and downloadInWifi=1", new String[0]);
                linkedList = new LinkedList();
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        os1.a aVar = new os1.a();
                        aVar.convertFrom(cursorRawQuery);
                        linkedList.add(aVar);
                    }
                    cursorRawQuery.close();
                }
            }
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    os1.a aVar2 = (os1.a) it.next();
                    m2.j("MicroMsg.Downloader.NetWorkManager", "pauseTask, appId: " + aVar2.field_appId, null);
                    r0.i().d(aVar2.field_downloadId);
                }
                return;
            }
            return;
        }
        os1.b bVarF2 = m0.f();
        if (bVarF2 == null) {
            linkedList2 = null;
        } else {
            m2.j("MicroMsg.FileDownloadInfoStorage", "getDownloadInWifiPauseTasks, sql = select * from FileDownloadInfo where status<>1 and status<>3 and downloadInWifi=1", null);
            Cursor cursorRawQuery2 = bVarF2.rawQuery("select * from FileDownloadInfo where status<>1 and status<>3 and downloadInWifi=1", new String[0]);
            linkedList2 = new LinkedList();
            if (cursorRawQuery2 != null) {
                while (cursorRawQuery2.moveToNext()) {
                    os1.a aVar3 = new os1.a();
                    aVar3.convertFrom(cursorRawQuery2);
                    linkedList2.add(aVar3);
                }
                cursorRawQuery2.close();
            }
        }
        if (linkedList2 != null) {
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                os1.a aVar4 = (os1.a) it5.next();
                m2.j("MicroMsg.Downloader.NetWorkManager", "resumeTask, appId = %s, state = %d", aVar4.field_appId, Integer.valueOf(aVar4.field_status));
                if (m0.g(aVar4.field_downloadUrl)) {
                    m2.j("MicroMsg.Downloader.NetWorkManager", "hasDuplicatedTask", null);
                    m0.j(aVar4.field_downloadUrl);
                    g0.INSTANCE.idkeyStat(710L, 26L, 1L, false);
                } else {
                    int i17 = aVar4.field_status;
                    if (i17 == 2) {
                        r0 r0VarI = r0.i();
                        long j16 = aVar4.field_downloadId;
                        r0VarI.getClass();
                        os1.a aVarC = m0.c(j16);
                        if (aVarC == null || aVarC.field_downloaderType != 3) {
                            h hVarL = r0VarI.l();
                            hVarL.getClass();
                            os1.a aVarC2 = m0.c(j16);
                            if (aVarC2 != null) {
                                aVarC2.field_downloadType = 2;
                                m0.k(aVarC2);
                            }
                            ns1.b.e(j16, 14);
                            hVarL.k(j16, true);
                        } else {
                            b0 b0VarG = r0VarI.g();
                            b0VarG.getClass();
                            os1.a aVarC3 = m0.c(j16);
                            if (aVarC3 != null) {
                                aVarC3.field_downloadType = 2;
                                m0.k(aVarC3);
                            }
                            ns1.b.e(j16, 14);
                            b0VarG.i(j16, true);
                        }
                    } else if (i17 == 0 && aVar4.field_reserveInWifi) {
                        r0 r0VarI2 = r0.i();
                        r0VarI2.getClass();
                        if (aVar4.field_downloaderType == 3) {
                            r0VarI2.g().e(aVar4);
                        } else {
                            r0VarI2.h().e(aVar4);
                        }
                    }
                }
            }
        }
        vu2.c.b().a("failed_download_resume", new c(this));
    }
}
