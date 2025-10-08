package ko1;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.storage.StorageManager;
import java.io.IOException;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final class o6 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public static final o6 f292359d = new o6();

    @Override // java.util.concurrent.Callable
    public Object call() throws PackageManager.NameNotFoundException, IOException {
        StorageStats storageStatsQueryStatsForPackage = ((StorageStatsManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(StorageStatsManager.class)).queryStatsForPackage(StorageManager.UUID_DEFAULT, com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageName(), Process.myUserHandle());
        kotlin.jvm.internal.o.f(storageStatsQueryStatsForPackage, "queryStatsForPackage(...)");
        return Long.valueOf(storageStatsQueryStatsForPackage.getDataBytes());
    }
}
