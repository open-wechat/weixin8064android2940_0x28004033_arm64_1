package kh1;

import android.content.Context;
import android.os.Build;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import wk5.i0;

/* loaded from: classes7.dex */
public final class v {

    /* renamed from: a */
    public static final v f289500a = new v();

    /* renamed from: b */
    public static final oh5.g f289501b = oh5.h.a(u.f289499d);

    public final List a() {
        Collection collectionValues = c().values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        List listT0 = n0.T0(collectionValues);
        hh1.l lVar = hh1.l.f261626a;
        return listT0;
    }

    public final List b() {
        File directory;
        Context context = a3.f181960a;
        String str = z.f182616a;
        Object systemService = context.getSystemService("storage");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService).getStorageVolumes();
        kotlin.jvm.internal.o.f(storageVolumes, "getStorageVolumes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = storageVolumes.iterator();
        while (true) {
            ih1.d dVar = null;
            if (!it.hasNext()) {
                hh1.l lVar = hh1.l.f261626a;
                m2.j("MicroMsg.UsbVolumeHelper", "getAllStorageVolumeFromSystem, result.size=" + arrayList.size(), null);
                return arrayList;
            }
            StorageVolume storageVolume = (StorageVolume) it.next();
            if (kotlin.jvm.internal.o.b(storageVolume.getState(), "mounted")) {
                a aVar = a.f289460a;
                if (Build.VERSION.SDK_INT >= 30) {
                    directory = storageVolume.getDirectory();
                } else {
                    Field field = a.f289461b;
                    Object obj = field != null ? field.get(storageVolume) : null;
                    directory = obj instanceof File ? (File) obj : null;
                }
                String absolutePath = directory != null ? directory.getAbsolutePath() : null;
                if (absolutePath == null) {
                    absolutePath = "";
                }
                String str2 = absolutePath;
                storageVolume.isPrimary();
                if (!storageVolume.isPrimary() && storageVolume.isRemovable()) {
                    String uuid = storageVolume.getUuid();
                    if (!(uuid == null || uuid.length() == 0)) {
                        ih1.g gVar = ih1.g.f270036h;
                        String description = storageVolume.getDescription(context);
                        kotlin.jvm.internal.o.f(description, "getDescription(...)");
                        String uuid2 = storageVolume.getUuid();
                        kotlin.jvm.internal.o.d(uuid2);
                        dVar = new ih1.d("usb-default-device-id", gVar, description, "", str2, uuid2, "");
                    }
                }
            } else {
                m2.j("MicroMsg.UsbVolumeHelper", "Skip volume that state is " + storageVolume.getState() + ", uuid=" + storageVolume.getUuid() + ", " + storageVolume.getDescription(context), null);
            }
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
    }

    public final ConcurrentHashMap c() {
        return (ConcurrentHashMap) ((oh5.n) f289501b).getValue();
    }

    public final String d(String path, i fileOps) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(fileOps, "fileOps");
        oh5.l lVarJ = j(path, fileOps);
        return lVarJ != null ? (String) lVarJ.f319907d : i0.l(path, "/", false) ? path.concat("ChatBackup") : path.concat("/ChatBackup");
    }

    public final ih1.d e(String deviceId) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        hh1.l lVar = hh1.l.f261626a;
        return (ih1.d) c().get(deviceId);
    }

    public final boolean f(ih1.d device) {
        kotlin.jvm.internal.o.g(device, "device");
        return kotlin.jvm.internal.o.b(device.f270021a, "usb-default-device-id");
    }

    public final void g(ih1.d deviceInfo) {
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        if (c().putIfAbsent(deviceInfo.f270021a, deviceInfo) == null) {
            r4.E("roam_backup_device_info", hh1.q.f261632a.c(), 1).A(deviceInfo.f270021a, deviceInfo.c());
        }
    }

    public final boolean h(ih1.d device, i fileOps) {
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(fileOps, "fileOps");
        hh1.l lVar = hh1.l.f261626a;
        f(device);
        b bVar = c.f289462c;
        c cVarC = bVar.c(device.f270025e, fileOps);
        if (cVarC != null) {
            String str = cVarC.f289463a;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            device.f270021a = str;
            m2.s("MicroMsg.UsbVolumeHelper", "Select a exist directory, device=" + device, null);
            return i(device);
        }
        String str2 = device.f270021a;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        device.f270021a = string;
        boolean zD = bVar.d(device, fileOps);
        if (!zD) {
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            device.f270021a = str2;
        }
        m2.j("MicroMsg.UsbVolumeHelper", "write device=" + device + " to meta file, isSuccess=" + zD, null);
        return zD && i(device);
    }

    public final boolean i(ih1.d dVar) {
        if (!r4.E("roam_backup_device_info", hh1.q.f261632a.c(), 1).A(dVar.f270021a, dVar.c())) {
            return false;
        }
        c().put(dVar.f270021a, dVar);
        return true;
    }

    public final oh5.l j(String str, i iVar) {
        m2.j("MicroMsg.UsbVolumeHelper", "try read deviceId from meta file, path=" + str, null);
        String strB = a.f289460a.b(str, "ChatBackup");
        b bVar = c.f289462c;
        c cVarC = bVar.c(strB, iVar);
        if (cVarC != null) {
            m2.j("MicroMsg.UsbVolumeHelper", "deviceId from meta file is " + cVarC + ", baseDirWithDefaultDir=" + strB, null);
            return new oh5.l(strB, cVarC);
        }
        c cVarC2 = bVar.c(str, iVar);
        if (cVarC2 != null) {
            m2.j("MicroMsg.UsbVolumeHelper", "deviceId from meta file is " + cVarC2 + ", backupBaseDirectory=" + str, null);
            return new oh5.l(str, cVarC2);
        }
        m2.s("MicroMsg.UsbVolumeHelper", "Fail to read deviceId from " + strB + " and " + str, null);
        return null;
    }

    public final boolean k(ih1.d device, i fileOps) {
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(fileOps, "fileOps");
        ih1.d dVarE = e(device.f270021a);
        m2.s("MicroMsg.UsbVolumeHelper", "Device from mmkv is " + dVarE, null);
        boolean z16 = false;
        if (dVarE == null || !kotlin.jvm.internal.o.b(dVarE.f270026f, device.f270026f) || !i0.x(dVarE.f270025e, device.f270025e, false, 2, null)) {
            return false;
        }
        String str = device.f270025e;
        device.d(dVarE.f270025e);
        if (c.f289462c.d(device, fileOps) && i(device)) {
            z16 = true;
        }
        if (!z16) {
            m2.e("MicroMsg.UsbVolumeHelper", "Fail to regenerate meta file, device=" + device, null);
            device.d(str);
        }
        return z16;
    }
}
