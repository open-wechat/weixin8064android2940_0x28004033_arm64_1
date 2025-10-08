package ho1;

import android.os.Environment;
import android.os.StatFs;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes10.dex */
public abstract class l0 {

    /* renamed from: a */
    public static boolean f263694a;

    /* renamed from: b */
    public static long[] f263695b = new long[3];

    /* renamed from: c */
    public static boolean f263696c;

    public static final long a(int i16, long j16) {
        if (i16 == 3) {
            return j16 / 4;
        }
        if (i16 != 23) {
            return 0L;
        }
        return j16 / 16;
    }

    public static final String b(long j16) {
        if (j16 >= 1000000000) {
            String str = String.format("%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf((j16 * 1.0d) / 1000000000)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            return str;
        }
        if (j16 >= 1000000) {
            String str2 = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf((j16 * 1.0d) / 1000000)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            return str2;
        }
        if (j16 < 1000) {
            return j16 > 0 ? "< 1 KB" : "0 KB";
        }
        String str3 = String.format("%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf((j16 * 1.0d) / 1000)}, 1));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        return str3;
    }

    public static final long c(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        com.tencent.mm.vfs.x1 x1VarN = w6.n(rg0.j1.u().h() + '/' + name + ".db");
        if (x1VarN != null) {
            return x1VarN.f199920d;
        }
        return 0L;
    }

    public static final long[] d() {
        boolean zIsExternalStorageEmulated;
        String strY;
        File externalCacheDir = a3.f181960a.getExternalCacheDir();
        if (externalCacheDir != null) {
            try {
                zIsExternalStorageEmulated = Environment.isExternalStorageEmulated(externalCacheDir);
            } catch (Exception unused) {
                zIsExternalStorageEmulated = false;
            }
            strY = zIsExternalStorageEmulated ? vj0.b.Y() : vj0.b.f0();
        } else {
            strY = vj0.b.Y();
        }
        try {
            StatFs statFs = new StatFs(strY);
            return new long[]{statFs.getAvailableBytes(), statFs.getTotalBytes()};
        } catch (Exception unused2) {
            return new long[]{1, 1};
        }
    }

    public static final boolean e(long j16, long j17) {
        if (f263694a) {
            return true;
        }
        if (kotlin.jvm.internal.o.b(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_clean_module_files_enabled", "0"), "0")) {
            return false;
        }
        boolean z16 = j17 - r4.G().getLong("last_clean_module_files", 0L) > 259200000;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanUtil", "shouldCleanModuleFiles: expired: " + z16 + ", size: " + j16, null);
        return z16 && j16 > 350000000;
    }

    public static final void f(int i16, CancellationSignal cancellationSignal) throws InterruptedException {
        long[] jArr = f263695b;
        if (!vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        if (jArr[i16] > 0) {
            for (long j16 = 0; j16 < jArr[i16]; j16 += 200) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused) {
                }
                boolean z16 = false;
                if (cancellationSignal != null && cancellationSignal.isCanceled()) {
                    z16 = true;
                }
                if (z16) {
                    return;
                }
            }
        }
    }

    public static /* synthetic */ void g(int i16, CancellationSignal cancellationSignal, int i17, Object obj) throws InterruptedException {
        if ((i17 & 2) != 0) {
            cancellationSignal = null;
        }
        f(i16, cancellationSignal);
    }
}
