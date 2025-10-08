package eo;

import android.os.Environment;
import android.os.StatFs;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalStorageAvailableBytes;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import java.util.Map;
import ph5.c1;

/* loaded from: classes9.dex */
public final class n0 {

    /* renamed from: a */
    public static final n0 f222326a = new n0();

    /* renamed from: b */
    public static final long f222327b;

    /* renamed from: c */
    public static final Map f222328c;

    /* renamed from: d */
    public static final oh5.o f222329d;

    static {
        long totalBytes = new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes();
        f222327b = totalBytes;
        m2.j("MicroMsg.StorageAlertUtil", "init, totalSize = " + totalBytes, null);
        f222328c = c1.j(new oh5.l(l0.f222315d, new oh5.o(524288000L, 524288000L, Long.valueOf(DownloadHelper.SAVE_LENGTH))), new oh5.l(l0.f222316e, new oh5.o(524288000L, 524288000L, 209715200L)), new oh5.l(l0.f222317f, new oh5.o(1073741824L, 1073741824L, 524288000L)));
        f222329d = new oh5.o(10737418240L, 5368709120L, 524288000L);
    }

    public final m0 a() {
        long jIntValue;
        Integer numG;
        if (vs4.c.a()) {
            try {
                numG = wk5.h0.g(v55.c1.f378898a.k(new RepairerConfigGlobalStorageAvailableBytes()));
                m2.j("MicroMsg.StorageAlertUtil", "getAvailableSizeFromRepairer, availableBytes = " + numG, null);
            } catch (Throwable unused) {
            }
            jIntValue = numG == null ? -1L : numG.intValue() * 1024 * 1024;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            jIntValue = new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes();
        }
        m2.j("MicroMsg.StorageAlertUtil", "getStorageStatus, availableSize = " + jIntValue, null);
        if (jIntValue < 0) {
            return m0.f222320d;
        }
        long j16 = 1024;
        long j17 = ((f222327b / j16) / j16) / j16;
        oh5.o oVar = (oh5.o) f222328c.get(j17 <= 64 ? l0.f222315d : j17 <= 128 ? l0.f222316e : l0.f222317f);
        if (oVar == null) {
            oVar = f222329d;
        }
        m2.j("MicroMsg.StorageAlertUtil", "getStorageStatus, threshold = " + oVar, null);
        return jIntValue < ((Number) oVar.f319917f).longValue() ? m0.f222322f : jIntValue < ((Number) oVar.f319915d).longValue() ? m0.f222321e : m0.f222320d;
    }
}
