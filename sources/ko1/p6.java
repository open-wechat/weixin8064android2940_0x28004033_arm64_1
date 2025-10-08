package ko1;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes9.dex */
public final class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StorageDisableAlertUI f292373d;

    public p6(StorageDisableAlertUI storageDisableAlertUI) {
        this.f292373d = storageDisableAlertUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException, TimeoutException {
        long jLongValue;
        StorageDisableAlertUI storageDisableAlertUI = this.f292373d;
        int i16 = StorageDisableAlertUI.f90400i;
        storageDisableAlertUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StorageDisableAlertUI", "computeAndShowDialog", null);
        if (Build.VERSION.SDK_INT >= 26) {
            FutureTask futureTask = new FutureTask(o6.f292359d);
            ((rd5.t0) rd5.t0.f344539d).p(futureTask);
            try {
                Object obj = futureTask.get(5L, TimeUnit.SECONDS);
                kotlin.jvm.internal.o.d(obj);
                jLongValue = ((Number) obj).longValue();
            } catch (TimeoutException unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StorageDisableAlertUI", "getWechatTotalSize timeout, read from mmkv", null);
                jLongValue = com.tencent.mm.sdk.platformtools.r4.G().getLong("extreme_storage_wechat_total_webview", -1L);
            }
        } else {
            jLongValue = com.tencent.mm.sdk.platformtools.r4.G().getLong("extreme_storage_wechat_total_webview", -1L);
        }
        if (jLongValue != -1) {
            eo.q0 q0Var = eo.q0.f222342a;
            double totalBytes = new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes();
            if (totalBytes > 0.0d) {
                storageDisableAlertUI.f90401e = (jLongValue / totalBytes) * 100;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StorageDisableAlertUI", "wechatTotalSize = " + jLongValue + ", wechatRatio = " + storageDisableAlertUI.f90401e, null);
        storageDisableAlertUI.runOnUiThread(new n6(storageDisableAlertUI));
    }
}
