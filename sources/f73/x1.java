package f73;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.storage.StorageManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;

/* loaded from: classes11.dex */
public class x1 implements Runnable {
    public x1(g2 g2Var) {
    }

    @Override // java.lang.Runnable
    public void run() throws PackageManager.NameNotFoundException, IOException {
        try {
            m2.j("MicroMsg.SubCoreBaseMonitor", "queryStatsForPackage", null);
            StorageStats storageStatsQueryStatsForPackage = ((StorageStatsManager) a3.f181960a.getSystemService(StorageStatsManager.class)).queryStatsForPackage(StorageManager.UUID_DEFAULT, a3.f181960a.getPackageName(), Process.myUserHandle());
            r4.G().y("SystemGetAppBytes", storageStatsQueryStatsForPackage.getAppBytes());
            r4.G().y("SystemGetDataBytes", storageStatsQueryStatsForPackage.getDataBytes());
            r4.G().y("SystemGetCacheBytes", storageStatsQueryStatsForPackage.getCacheBytes());
            m2.j("MicroMsg.SubCoreBaseMonitor", "ss.getAppBytes() = " + storageStatsQueryStatsForPackage.getAppBytes() + ", ss.getDataBytes() = " + storageStatsQueryStatsForPackage.getDataBytes() + ", ss.getCacheBytes() = " + storageStatsQueryStatsForPackage.getCacheBytes(), null);
        } catch (Exception e16) {
            m2.n("MicroMsg.SubCoreBaseMonitor", e16, "Cannot get storage stats from system.", new Object[0]);
        }
    }
}
