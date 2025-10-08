package kh1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wechat.aff.affroam.s1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kh1.t;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;
import s.e;

/* loaded from: classes7.dex */
public final class t implements e {

    /* renamed from: d, reason: collision with root package name */
    public static final t f289494d = new t();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f289495e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final Set f289496f = Collections.synchronizedSet(new HashSet());

    /* renamed from: g, reason: collision with root package name */
    public static final BroadcastReceiver f289497g = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.backup.roambackup.udisk.UsbDevicesDiscover$mUsbReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            o.g(context, "context");
            o.g(intent, "intent");
            String action = intent.getAction();
            if (o.b("com.tencent.mm.roam_backup.USB_PERMISSION", action)) {
                e.a(t.f289495e.remove(Integer.valueOf(intent.getIntExtra("hashcode", 0))));
                intent.getBooleanExtra("permission", false);
            } else {
                if (o.b("android.hardware.usb.action.USB_DEVICE_ATTACHED", action)) {
                    UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra(TPReportKeys.Common.COMMON_DEVICE_NAME);
                    m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "USB device attached", null);
                    if (usbDevice != null) {
                        t.f289494d.a(1);
                        return;
                    }
                    return;
                }
                if (o.b("android.hardware.usb.action.USB_DEVICE_DETACHED", action)) {
                    UsbDevice usbDevice2 = (UsbDevice) intent.getParcelableExtra(TPReportKeys.Common.COMMON_DEVICE_NAME);
                    m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "USB device detached", null);
                    if (usbDevice2 != null) {
                        t.f289494d.a(1);
                    }
                }
            }
        }
    };

    /* renamed from: h, reason: collision with root package name */
    public static List f289498h = v.f289500a.b();

    @Override // kh1.e
    public void T4(List devices) {
        kotlin.jvm.internal.o.g(devices, "devices");
        if (devices.isEmpty()) {
            return;
        }
        List listA = v.f289500a.a();
        ArrayList<ih1.d> arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ih1.d dVar = (ih1.d) next;
            if (devices.isEmpty()) {
                z16 = false;
            } else {
                Iterator it5 = devices.iterator();
                while (it5.hasNext()) {
                    if (kotlin.jvm.internal.o.b(dVar.f270026f, ((ih1.d) it5.next()).f270026f)) {
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "onVolumeUnmounted, boundDevices = " + arrayList, null);
        if (!arrayList.isEmpty()) {
            for (ih1.d dVar2 : arrayList) {
                m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "onVolumeUnmounted, disconnectAsync = " + dVar2.f270021a, null);
                s1 s1VarC = com.tencent.mm.plugin.backup.roambackup.u.f87310a.c(dVar2.f270021a);
                if (s1VarC != null) {
                    s1VarC.b(o.f289484a);
                }
            }
        }
    }

    public final void a(int i16) {
        if (i16 > 7) {
            return;
        }
        m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "Try check storage volumes time: %s", Integer.valueOf(i16));
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        t0Var.w(new m(i16), i16 * 1000, "StorageVolumeChanges");
    }

    @Override // kh1.e
    public void a5(List devices) throws InterruptedException {
        boolean z16;
        kotlin.jvm.internal.o.g(devices, "devices");
        if (devices.isEmpty()) {
            return;
        }
        if (!j1.a()) {
            m2.e("MicroMsg.RoamBackup.UsbDevicesDiscover", "Account not ready. Ignore this event.", null);
            return;
        }
        WeakReference weakReference = CreatePackageUI.f87396v;
        WeakReference weakReference2 = CreatePackageUI.f87396v;
        CreatePackageUI createPackageUI = weakReference2 != null ? (CreatePackageUI) weakReference2.get() : null;
        if (createPackageUI != null && !createPackageUI.isFinishing() && !createPackageUI.isDestroyed()) {
            m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "Skip showing the bottom sheet because the user already in CreatePackageUI", null);
            return;
        }
        if (ah1.c.f3320b > 0) {
            m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "Skip showing the bottom sheet because backup activity is running", null);
            return;
        }
        List listA = v.f289500a.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            ih1.d dVar = (ih1.d) obj;
            if (devices.isEmpty()) {
                z16 = false;
            } else {
                Iterator it = devices.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(dVar.f270026f, ((ih1.d) it.next()).f270026f)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        new n(new f0(), arrayList, devices).run();
    }
}
