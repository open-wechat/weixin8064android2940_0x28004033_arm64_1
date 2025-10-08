package com.tencent.mm.plugin.backup.roambackup;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.ParcelFileDescriptor;
import android.util.SparseIntArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/MmAoaManager;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "com/tencent/mm/plugin/backup/roambackup/k", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MmAoaManager extends BroadcastReceiver {

    /* renamed from: a */
    public static final MmAoaManager f87130a;

    /* renamed from: b */
    public static final HashSet f87131b;

    /* renamed from: c */
    public static final UsbManager f87132c;

    /* renamed from: d */
    public static final SparseIntArray f87133d;

    /* renamed from: e */
    public static final ArrayList f87134e;

    /* renamed from: f */
    public static final oh5.g f87135f;

    static {
        MmAoaManager mmAoaManager = new MmAoaManager();
        f87130a = mmAoaManager;
        f87131b = ph5.p1.b("WeChatUSB");
        Object systemService = a3.f181960a.getSystemService("usb");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.usb.UsbManager");
        f87132c = (UsbManager) systemService;
        f87133d = new SparseIntArray();
        f87134e = new ArrayList();
        f87135f = oh5.h.a(l.f87224d);
        IntentFilter intentFilter = new IntentFilter("com.tencent.mm.aoa.action.USB_PERMISSION");
        intentFilter.addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
        a3.f181960a.registerReceiver(mmAoaManager, intentFilter, 4);
    }

    private MmAoaManager() {
    }

    public final oh5.l a() {
        m2.j("MicroMsg.MmAoaManager", "Try to find the target accessory to open", null);
        UsbManager usbManager = f87132c;
        UsbAccessory[] accessoryList = usbManager.getAccessoryList();
        if (accessoryList != null) {
            for (UsbAccessory usbAccessory : accessoryList) {
                m2.j("MicroMsg.MmAoaManager", "List UsbAccessory: " + usbAccessory, null);
                kotlin.jvm.internal.o.d(usbAccessory);
                if (f87130a.b(usbAccessory)) {
                    if (!usbManager.hasPermission(usbAccessory)) {
                        return new oh5.l(usbAccessory, Boolean.FALSE);
                    }
                    m2.j("MicroMsg.MmAoaManager", "A available accessory is found. " + usbAccessory, null);
                    return new oh5.l(usbAccessory, Boolean.TRUE);
                }
            }
        }
        return new oh5.l(null, Boolean.TRUE);
    }

    public final boolean b(UsbAccessory usbAccessory) {
        Object next;
        oh5.g gVar = f87135f;
        if (((List) ((oh5.n) gVar).getValue()) != null) {
            List list = (List) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.d(list);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                oh5.l lVar = (oh5.l) next;
                if (kotlin.jvm.internal.o.b(usbAccessory.getManufacturer(), lVar.f319907d) && kotlin.jvm.internal.o.b(usbAccessory.getModel(), lVar.f319908e)) {
                    break;
                }
            }
            if (next != null) {
                return true;
            }
        } else if (kotlin.jvm.internal.o.b(usbAccessory.getManufacturer(), "WeChat") && f87131b.contains(usbAccessory.getModel())) {
            return true;
        }
        return false;
    }

    public final synchronized void c(UsbAccessory usbAccessory) {
        m2.j("MicroMsg.MmAoaManager", "try to open an accessory = " + usbAccessory, null);
        if (!b(usbAccessory)) {
            m2.s("MicroMsg.MmAoaManager", "Try to open an unsupported accessory.", null);
            return;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenAccessory = f87132c.openAccessory(usbAccessory);
            if (parcelFileDescriptorOpenAccessory != null) {
                ((rd5.t0) rd5.t0.f344539d).h(new m(parcelFileDescriptorOpenAccessory.getFd(), parcelFileDescriptorOpenAccessory), "onAccessoryOpened");
            }
        } catch (RuntimeException e16) {
            m2.n("MicroMsg.MmAoaManager", e16, "Fail to open an accessory", new Object[0]);
        }
    }

    public final synchronized void d(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            boolean z16 = true;
            if (iHashCode != 499619855) {
                if (iHashCode != 1099555123) {
                    if (iHashCode == 1605365505 && action.equals("android.hardware.usb.action.USB_ACCESSORY_DETACHED")) {
                        m2.j("MicroMsg.MmAoaManager", "action: %s", "android.hardware.usb.action.USB_ACCESSORY_DETACHED");
                        ArrayList arrayList = f87134e;
                        synchronized (arrayList) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((k) it.next()).a(false);
                            }
                        }
                        SparseIntArray sparseIntArray = f87133d;
                        synchronized (sparseIntArray) {
                            sparseIntArray.clear();
                        }
                    } else {
                        m2.s("MicroMsg.MmAoaManager", "action:" + intent.getAction(), null);
                    }
                } else if (action.equals("android.hardware.usb.action.USB_ACCESSORY_ATTACHED")) {
                    m2.j("MicroMsg.MmAoaManager", "action: %s", "android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
                    UsbAccessory usbAccessory = (UsbAccessory) intent.getParcelableExtra("accessory");
                    if (usbAccessory != null) {
                        z16 = false;
                    }
                    if (z16) {
                        m2.e("MicroMsg.MmAoaManager", "Accessory is null.", null);
                        return;
                    }
                    if (!b(usbAccessory)) {
                        m2.s("MicroMsg.MmAoaManager", "Skip an unsupported accessory.", null);
                        return;
                    }
                    if (intent.getBooleanExtra("permission", false)) {
                        m2.j("MicroMsg.MmAoaManager", "Permission Granted", null);
                        c(usbAccessory);
                    } else {
                        UsbManager usbManager = f87132c;
                        if (usbManager.hasPermission(usbAccessory)) {
                            m2.j("MicroMsg.MmAoaManager", "Permission Granted", null);
                            c(usbAccessory);
                        } else {
                            m2.j("MicroMsg.MmAoaManager", "Try request permission", null);
                            Intent intent2 = new Intent("com.tencent.mm.aoa.action.USB_PERMISSION");
                            intent2.putExtra("accessory", usbAccessory);
                            usbManager.requestPermission(usbAccessory, PendingIntent.getBroadcast(context, 0, intent2, 67108864));
                        }
                    }
                } else {
                    m2.s("MicroMsg.MmAoaManager", "action:" + intent.getAction(), null);
                }
            } else if (action.equals("com.tencent.mm.aoa.action.USB_PERMISSION")) {
                m2.j("MicroMsg.MmAoaManager", "action: %s", "com.tencent.mm.aoa.action.USB_PERMISSION");
                UsbAccessory usbAccessory2 = (UsbAccessory) intent.getParcelableExtra("accessory");
                if (usbAccessory2 != null) {
                    z16 = false;
                }
                if (z16) {
                    m2.e("MicroMsg.MmAoaManager", "Accessory is null.", null);
                    return;
                }
                if (!b(usbAccessory2)) {
                    m2.s("MicroMsg.MmAoaManager", "Found a unsupported accessory.", null);
                } else if (intent.getBooleanExtra("permission", false)) {
                    m2.j("MicroMsg.MmAoaManager", "Permission Granted", null);
                    c(usbAccessory2);
                    SparseIntArray sparseIntArray2 = f87133d;
                    synchronized (sparseIntArray2) {
                        sparseIntArray2.clear();
                    }
                } else {
                    m2.j("MicroMsg.MmAoaManager", "Permission NOT Granted", null);
                }
            } else {
                m2.s("MicroMsg.MmAoaManager", "action:" + intent.getAction(), null);
            }
        } else {
            m2.s("MicroMsg.MmAoaManager", "action:" + intent.getAction(), null);
        }
    }

    public final void e(k listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j("MicroMsg.MmAoaManager", "registerAccessoryListener listener=" + listener.hashCode(), null);
        ArrayList arrayList = f87134e;
        synchronized (arrayList) {
            arrayList.add(listener);
        }
    }

    public final void f(UsbAccessory accessory) {
        int i16;
        kotlin.jvm.internal.o.g(accessory, "accessory");
        m2.j("MicroMsg.MmAoaManager", "Requesting USB permission", null);
        f87132c.requestPermission(accessory, PendingIntent.getBroadcast(a3.f181960a, 0, new Intent("com.tencent.mm.aoa.action.USB_PERMISSION"), 67108864));
        int iHashCode = accessory.hashCode();
        SparseIntArray sparseIntArray = f87133d;
        synchronized (sparseIntArray) {
            i16 = sparseIntArray.get(iHashCode) + 1;
            sparseIntArray.put(iHashCode, i16);
        }
        m2.j("MicroMsg.MmAoaManager", "Asked %s times = %s", accessory, Integer.valueOf(i16));
    }

    public final void g(k listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j("MicroMsg.MmAoaManager", "unregisterAccessoryListener listener=" + listener.hashCode(), null);
        ArrayList arrayList = f87134e;
        synchronized (arrayList) {
            arrayList.remove(listener);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        d(context, intent);
    }
}
