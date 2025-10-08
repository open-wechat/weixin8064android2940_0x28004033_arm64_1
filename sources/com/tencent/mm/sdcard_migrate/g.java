package com.tencent.mm.sdcard_migrate;

import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.f5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a */
    public static final String f181863a = z.f51272c;

    /* renamed from: b */
    public static final f5 f181864b = new f5("ExtStorageMigrateMonitor", TimeUnit.DAYS.toMillis(1), true, true);

    /* renamed from: c */
    public static final boolean[] f181865c = {false};

    /* renamed from: d */
    public static final ExtStorageMigrateMonitor$PendingOps f181866d = new ExtStorageMigrateMonitor$PendingOps(null);

    /* renamed from: e */
    public static final c f181867e = new a();

    public static void a(int i16, String str, String str2) {
        if (i16 == 4) {
            m2.j(str, str2, null);
        } else if (i16 == 5) {
            m2.s(str, str2, null);
        } else {
            if (i16 != 6) {
                return;
            }
            m2.e(str, str2, null);
        }
    }

    public static void b(long j16, long j17, long j18) {
        if (f181864b.b("idkey_" + j16 + "_" + j17)) {
            boolean[] zArr = f181865c;
            synchronized (zArr) {
                if (zArr[0]) {
                    ql3.f.INSTANCE.idkeyStat(j16, j17, j18, true);
                } else {
                    ExtStorageMigrateMonitor$PendingOps extStorageMigrateMonitor$PendingOps = f181866d;
                    extStorageMigrateMonitor$PendingOps.getClass();
                    extStorageMigrateMonitor$PendingOps.f181855d.add(new e(j16, j17, j18));
                }
            }
        }
    }
}
