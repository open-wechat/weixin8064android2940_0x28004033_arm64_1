package gy2;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import com.tencent.mm.plugin.hp.mmdiff.MergeHdiffApkService;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.lib.service.TinkerPatchForeService;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import hj1.n;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f257042a;

    /* renamed from: b, reason: collision with root package name */
    public ServiceConnection f257043b;

    public h(Context context) {
        this.f257042a = context;
    }

    public int a(String str, n nVar, boolean z16) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int i16;
        Context context = this.f257042a;
        if (a0.c()) {
            m2.e("MicroMsg.MMdiffPatchListener", "[-] In GP version, skip onPachReceived logic.", null);
            return 0;
        }
        try {
            this.f257043b = new g(this);
            context.bindService(new Intent(context, (Class<?>) TinkerPatchForeService.class), this.f257043b, 1);
        } catch (Throwable unused) {
        }
        if (z16) {
            AtomicBoolean atomicBoolean = MergeHdiffApkService.f133932d;
            ShareTinkerLog.i("Tinker.MergeHdiffApkService.HdiffApk", "preLoadPatchProcess...", new Object[0]);
            Intent intent = new Intent(context, (Class<?>) MergeHdiffApkService.class);
            intent.putExtra("is_preload_patch_process", true);
            try {
                context.startService(intent);
            } catch (Throwable th6) {
                ShareTinkerLog.e("Tinker.MergeHdiffApkService.HdiffApk", "run patch service fail, exception:" + th6, new Object[0]);
            }
        } else {
            TinkerSyncResponse tinkerSyncResponse = (TinkerSyncResponse) nVar;
            AtomicBoolean atomicBoolean2 = MergeHdiffApkService.f133932d;
            ShareTinkerLog.i("Tinker.MergeHdiffApkService.HdiffApk", "run patch service...", new Object[0]);
            try {
                String strA = bf5.a.a(context);
                if (strA != null && (activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)) != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() != 0) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i16 = 0;
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.processName.equals(strA)) {
                            i16 = next.pid;
                            break;
                        }
                    }
                    if (i16 != 0) {
                        new File(SharePatchFileUtil.getPatchDirectory(context), "mmdiff_patch_service_status/running_" + i16).exists();
                    }
                }
            } catch (Throwable unused2) {
            }
            int i17 = uk.b.f373543a;
            Bundle bundle = new Bundle();
            Intent intent2 = new Intent(context, (Class<?>) MergeHdiffApkService.class);
            bundle.putString("patch_path_extra", str);
            bundle.putParcelable("patch_syncresponse_extra", tinkerSyncResponse);
            intent2.putExtra("result_bundle_extra", bundle);
            try {
                context.startService(intent2);
            } catch (Throwable th7) {
                ShareTinkerLog.e("Tinker.MergeHdiffApkService.HdiffApk", "run patch service fail, exception:" + th7, new Object[0]);
            }
        }
        return 0;
    }
}
