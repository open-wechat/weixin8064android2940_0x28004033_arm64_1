package ms1;

import android.database.Cursor;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.q;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b implements Runnable {
    public b(c cVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        m mVarJ;
        if (w4.y(a3.f181960a)) {
            HashMap map = q.f91753a;
            m2.j("MicroMsg.DownloadRetry", "gamelog.download, checkRetryFailTask , prepare check", null);
            HashSet hashSet = q.f91754b;
            hashSet.clear();
            os1.b bVarF = m0.f();
            if (bVarF == null) {
                linkedList = null;
            } else {
                m2.j("MicroMsg.FileDownloadInfoStorage", "getDownloadInWifiPauseTasks, sql = select * from FileDownloadInfo where status=4", null);
                Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo where status=4", new String[0]);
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
            if (x8.L0(linkedList)) {
                return;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                os1.a aVar2 = (os1.a) it.next();
                if (m0.g(aVar2.field_downloadUrl)) {
                    m2.j("MicroMsg.DownloadRetry", "hasDuplicatedTask", null);
                    m0.j(aVar2.field_downloadUrl);
                    g0.INSTANCE.idkeyStat(710L, 26L, 1L, false);
                } else if (aVar2.field_downloaderType == 3 && w6.k(aVar2.field_filePath)) {
                    int i16 = aVar2.field_errCode;
                    if (!(i16 == 802 || i16 == 806 || i16 == 805) && (mVarJ = w.j(aVar2.field_appId, false)) != null && mVarJ.k()) {
                        if (System.currentTimeMillis() - aVar2.field_downloadId <= 259200000) {
                            aVar2.field_downloadType = 3;
                            m0.k(aVar2);
                            ns1.c cVar = new ns1.c();
                            cVar.a(aVar2);
                            ns1.b.c(24, cVar);
                            r0.i().x(aVar2);
                            m2.j("MicroMsg.DownloadRetry", "gamelog.download, checkRetryFailTask , retry downloadId = %d", Long.valueOf(aVar2.field_downloadId));
                            hashSet.add(Long.valueOf(aVar2.field_downloadId));
                            q.f91753a.put(Long.valueOf(aVar2.field_downloadId), 1);
                        }
                    }
                }
            }
        }
    }
}
