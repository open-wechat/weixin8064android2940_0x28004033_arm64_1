package pa1;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.appstorage.w1;
import com.tencent.mm.plugin.appbrand.jsapi.file.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class g extends na1.e {
    @Override // na1.a
    public int a() {
        return 12;
    }

    @Override // na1.e
    public String b(lf0.g gVar, na1.d dVar) {
        t1 fileSystem;
        w1 storageSpaceStatistics;
        String strOptString = gVar.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "");
        if (!x8.K0(strOptString) && (fileSystem = dVar.f309527b.getFileSystem()) != null && (storageSpaceStatistics = fileSystem.getStorageSpaceStatistics()) != null) {
            String appId = dVar.f309527b.getAppId();
            r6 r6Var = new r6(strOptString);
            h3 h3Var = (h3) storageSpaceStatistics;
            kotlin.jvm.internal.o.g(appId, "appId");
            String strA = h3Var.a(strOptString);
            String strI = h3Var.i(strA, h3Var.d(strA, strOptString));
            long jA = com.tencent.mm.plugin.appbrand.jsapi.file.g.a(appId, strI, r6Var);
            Map map = h3Var.f76299c;
            if (map.containsKey(strI)) {
                map.put(strI, Long.valueOf(jA));
            }
            HashMap map2 = new HashMap();
            map2.put("size", Long.valueOf(jA));
            m2.j("[mountTest]MarkFileSizeDirtySync", "calculateDirSize result = " + jA, null);
            return dVar.c(map2);
        }
        return dVar.b(1);
    }
}
