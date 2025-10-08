package com.tencent.mm.plugin.exdevice.service;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Process;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.service.MMService;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kv1.b;
import kv1.c;
import yv1.a2;
import yv1.z;

/* loaded from: classes10.dex */
public class ExDeviceService extends MMService {

    /* renamed from: i, reason: collision with root package name */
    public z f93598i = null;

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.exdevice.ExDeviceService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        m2.j("MicroMsg.exdevice.ExDeviceService", "ExDeviceService onBind", null);
        if (this.f93598i == null) {
            this.f93598i = new a2();
        }
        c.c(b.INVOKE_ONCE);
        return this.f93598i;
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        m2.j("MicroMsg.exdevice.ExDeviceService", "ExDeviceService onCreate", null);
        super.d();
    }

    @Override // com.tencent.mm.service.MMService
    public void e() throws PackageManager.NameNotFoundException {
        boolean z16;
        m2.j("MicroMsg.exdevice.ExDeviceService", "ExDeviceService onDestroy", null);
        Java2CExDevice.closeBluetoothAccessoryLibV2();
        super.e();
        PackageManager packageManager = a3.f181960a.getPackageManager();
        try {
            z16 = true;
            packageManager.getPackageInfo("com.google.android.wearable.app.cn", 1);
            packageManager.getPackageInfo("com.google.android.wearable.app", 1);
        } catch (PackageManager.NameNotFoundException unused) {
            z16 = false;
        }
        m2.j("MicroMsg.exdevice.ExDeviceService", "isInstallWearApp %b", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        m2.j("MicroMsg.exdevice.ExDeviceService", "kill exdevice process now", null);
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/service/ExDeviceService", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        a.f(obj, "com/tencent/mm/plugin/exdevice/service/ExDeviceService", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
