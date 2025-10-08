package com.tencent.mm.sdcard_migrate;

import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes11.dex */
public class b implements a65.a {
    @Override // a65.a
    public Object call(Object obj) {
        ExtStorageMigrateMonitor$PendingOps extStorageMigrateMonitor$PendingOpsCreateFromParcel;
        byte[] bArrJ;
        Parcel parcelObtain;
        boolean[] zArr = g.f181865c;
        synchronized (zArr) {
            zArr[0] = true;
        }
        try {
            bArrJ = r4.H("mmkv_extstg_mon_pending_ops").j("mmkv_key_pendingops");
        } catch (Throwable th6) {
            Object[] objArr = new Object[0];
            a aVar = (a) g.f181867e;
            aVar.getClass();
            m2.n("MicroMsg.ExtStorageMigrateMonitor", th6, "[-] Fail to load from persist storage.", objArr);
            aVar.a(6, "MicroMsg.ExtStorageMigrateMonitor", th6, "[-] Fail to load from persist storage.", objArr);
        }
        if (bArrJ != null) {
            try {
                parcelObtain = Parcel.obtain();
            } catch (Throwable th7) {
                th = th7;
                parcelObtain = null;
            }
            try {
                parcelObtain.unmarshall(bArrJ, 0, bArrJ.length);
                parcelObtain.setDataPosition(0);
                extStorageMigrateMonitor$PendingOpsCreateFromParcel = ExtStorageMigrateMonitor$PendingOps.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            } catch (Throwable th8) {
                th = th8;
                if (parcelObtain != null) {
                    parcelObtain.recycle();
                }
                throw th;
            }
        } else {
            extStorageMigrateMonitor$PendingOpsCreateFromParcel = null;
        }
        if (extStorageMigrateMonitor$PendingOpsCreateFromParcel != null) {
            for (e eVar : extStorageMigrateMonitor$PendingOpsCreateFromParcel.f181855d) {
                ql3.f.INSTANCE.idkeyStat(eVar.f181857a, eVar.f181858b, eVar.f181859c, true);
            }
            for (f fVar : extStorageMigrateMonitor$PendingOpsCreateFromParcel.f181856e) {
                g.a(fVar.f181860a, fVar.f181861b, fVar.f181862c);
            }
            try {
                r4.H("mmkv_extstg_mon_pending_ops").R("mmkv_key_pendingops");
            } catch (Throwable th9) {
                Object[] objArr2 = new Object[0];
                a aVar2 = (a) g.f181867e;
                aVar2.getClass();
                m2.n("MicroMsg.ExtStorageMigrateMonitor", th9, "[-] Fail to clear persisted ops.", objArr2);
                aVar2.a(6, "MicroMsg.ExtStorageMigrateMonitor", th9, "[-] Fail to clear persisted ops.", objArr2);
            }
        }
        for (e eVar2 : g.f181866d.f181855d) {
            ql3.f.INSTANCE.idkeyStat(eVar2.f181857a, eVar2.f181858b, eVar2.f181859c, true);
        }
        ExtStorageMigrateMonitor$PendingOps extStorageMigrateMonitor$PendingOps = g.f181866d;
        extStorageMigrateMonitor$PendingOps.f181855d.clear();
        for (f fVar2 : extStorageMigrateMonitor$PendingOps.f181856e) {
            g.a(fVar2.f181860a, fVar2.f181861b, fVar2.f181862c);
        }
        g.f181866d.f181856e.clear();
        return null;
    }
}
