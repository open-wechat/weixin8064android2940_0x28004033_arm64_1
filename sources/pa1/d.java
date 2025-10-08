package pa1;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.appstorage.w1;
import com.tencent.mm.plugin.appbrand.jsapi.file.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class d extends na1.e {
    @Override // na1.a
    public int a() {
        return 11;
    }

    @Override // na1.e
    public String b(lf0.g gVar, na1.d dVar) {
        w1 storageSpaceStatistics;
        m2.j("GetFileSysFolderSizeSync", "[execute] reqArgs:" + gVar, null);
        String strOptString = gVar.optString("dirPath", "");
        String strOptString2 = gVar.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "");
        HashMap map = new HashMap();
        t1 fileSystem = dVar.f309527b.getFileSystem();
        if (fileSystem == null || (storageSpaceStatistics = fileSystem.getStorageSpaceStatistics()) == null) {
            map.put("size", -1);
            return dVar.b(1);
        }
        map.put("size", Long.valueOf(((h3) storageSpaceStatistics).c(strOptString, strOptString2)));
        return dVar.c(map);
    }
}
