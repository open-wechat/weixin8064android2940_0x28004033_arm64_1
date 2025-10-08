package gx;

import android.content.Intent;
import android.database.Cursor;
import com.tencent.mm.plugin.downloader.model.FileDownloadService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f256704d;

    public i(j jVar) {
        this.f256704d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        this.f256704d.f256708a.getClass();
        os1.b bVarF = com.tencent.mm.plugin.downloader.model.m0.f();
        if (bVarF == null) {
            linkedList = null;
        } else {
            m2.j("MicroMsg.FileDownloadInfoStorage", "getDownloadInWifiPauseTasks, sql = select * from FileDownloadInfo where status=6", null);
            Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo where status=6", new String[0]);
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
            Intent intent = new Intent();
            intent.putExtra(FileDownloadService.f91596n, 1);
            intent.setClass(a3.f181960a, FileDownloadService.class);
            intent.putExtra(FileDownloadService.f91595m, aVar2.field_downloadId);
            try {
                oq4.l.A(intent);
            } catch (Exception e16) {
                m2.e("MicroMsg.DownloaderFeatureService", e16.getMessage(), null);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 25L, 1L, false);
        }
    }
}
