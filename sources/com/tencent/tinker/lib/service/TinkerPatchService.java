package com.tencent.tinker.lib.service;

import af5.b;
import android.app.IntentService;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import xe5.a;
import ye5.d;

/* loaded from: classes9.dex */
public class TinkerPatchService extends IntentService {

    /* renamed from: d */
    public static a f202157d;

    /* renamed from: e */
    public static Class f202158e;

    /* renamed from: f */
    public static final AtomicBoolean f202159f = new AtomicBoolean(false);

    public static class InnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
            try {
                a aVar = TinkerPatchService.f202157d;
                startForeground(ShareConstants.TINKER_PATCH_SERVICE_NOTIFICATION, new Notification());
            } catch (Throwable th6) {
                ShareTinkerLog.e("Tinker.TinkerPatchService", "InnerService set service for push exception:%s.", th6);
            }
            stopSelf();
        }

        @Override // android.app.Service
        public void onDestroy() {
            stopForeground(true);
            super.onDestroy();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i16, int i17) {
            super.onStartCommand(intent, i16, i17);
            return 2;
        }
    }

    public TinkerPatchService() {
        super("TinkerPatchService");
        setIntentRedelivery(true);
    }

    public static void a(Context context) {
        File file = new File(SharePatchFileUtil.getPatchDirectory(context), "patch_service_status/running_" + Process.myPid());
        if (file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile.exists()) {
            File[] fileArrListFiles = parentFile.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    file2.delete();
                }
            }
        } else {
            parentFile.mkdirs();
        }
        try {
            if (!file.createNewFile()) {
                throw new IllegalStateException();
            }
        } catch (Throwable th6) {
            ShareTinkerLog.printErrStackTrace("Tinker.TinkerPatchService", th6, "Fail to create running marker file.", new Object[0]);
        }
    }

    public static void b(Context context) {
        File file = new File(SharePatchFileUtil.getPatchDirectory(context), "patch_service_status/running_" + Process.myPid());
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        Throwable th6;
        boolean zA;
        a aVar;
        if (Build.VERSION.SDK_INT >= 26) {
            ShareTinkerLog.i("Tinker.TinkerPatchService", "for system version >= Android O, we just ignore increasingPriority job to avoid crash or toasts.", new Object[0]);
        } else if ("ZUK".equals(Build.MANUFACTURER)) {
            ShareTinkerLog.i("Tinker.TinkerPatchService", "for ZUK device, we just ignore increasingPriority job to avoid crash.", new Object[0]);
        } else {
            ShareTinkerLog.i("Tinker.TinkerPatchService", "try to increase patch process priority", new Object[0]);
            try {
                startForeground(ShareConstants.TINKER_PATCH_SERVICE_NOTIFICATION, new Notification());
                startService(new Intent(this, (Class<?>) InnerService.class));
            } catch (Throwable th7) {
                ShareTinkerLog.i("Tinker.TinkerPatchService", "try to increase patch process priority error:" + th7, new Object[0]);
            }
        }
        AtomicBoolean atomicBoolean = f202159f;
        if (!atomicBoolean.compareAndSet(false, true)) {
            ShareTinkerLog.w("Tinker.TinkerPatchService", "TinkerPatchService doApplyPatch is running by another runner.", new Object[0]);
            return;
        }
        try {
            a(this);
            d dVar = b.c(this).f2947e;
            dVar.h(intent);
            if (intent == null) {
                ShareTinkerLog.e("Tinker.TinkerPatchService", "TinkerPatchService received a null intent, ignoring.", new Object[0]);
            } else {
                String stringExtra = ShareIntentUtil.getStringExtra(intent, "patch_path_extra");
                if (stringExtra == null) {
                    ShareTinkerLog.e("Tinker.TinkerPatchService", "TinkerPatchService can't get the path extra, ignoring.", new Object[0]);
                } else {
                    File file = new File(stringExtra);
                    boolean booleanExtra = ShareIntentUtil.getBooleanExtra(intent, "patch_use_emergency_mode", false);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    ze5.a aVar2 = new ze5.a();
                    try {
                        aVar = f202157d;
                    } catch (Throwable th8) {
                        th6 = th8;
                        dVar.f(file, th6);
                        zA = false;
                    }
                    if (aVar == null) {
                        throw new TinkerRuntimeException("upgradePatchProcessor is null.");
                    }
                    zA = aVar.a(this, stringExtra, booleanExtra, aVar2);
                    th6 = null;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    dVar.g(file, zA, jElapsedRealtime2);
                    aVar2.f444460d = zA;
                    aVar2.f444461e = stringExtra;
                    aVar2.f444462f = booleanExtra;
                    aVar2.f444463g = jElapsedRealtime2;
                    aVar2.f444466m = th6;
                    b(this);
                    atomicBoolean.set(false);
                    AbstractResultService.b(this, aVar2, ShareIntentUtil.getStringExtra(intent, "patch_result_class"));
                }
            }
        } finally {
            b(this);
        }
    }
}
