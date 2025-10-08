package eo;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Environment;
import android.os.StatFs;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalStorageAvailableBytes;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import ht4.b1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import ph5.c1;

/* loaded from: classes9.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f222342a = new q0();

    /* renamed from: b, reason: collision with root package name */
    public static final long f222343b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f222344c;

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.o f222345d;

    static {
        long totalBytes = new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes();
        f222343b = totalBytes;
        m2.j("MicroMsg.StorageDisableAlert", "init, totalSize = " + totalBytes, null);
        f222344c = c1.j(new oh5.l(o0.f222330d, new oh5.o(524288000L, Long.valueOf(DownloadHelper.SAVE_LENGTH), "100 MB")), new oh5.l(o0.f222331e, new oh5.o(524288000L, 157286400L, "150 MB")), new oh5.l(o0.f222332f, new oh5.o(1073741824L, 314572800L, "300 MB")), new oh5.l(o0.f222333g, new oh5.o(3221225472L, 524288000L, "500 MB")), new oh5.l(o0.f222334h, new oh5.o(3221225472L, 524288000L, "500 MB")), new oh5.l(o0.f222335i, new oh5.o(3221225472L, 1073741824L, "1 GB")));
        f222345d = new oh5.o(3221225472L, 1073741824L, "1 GB");
    }

    public final long a() {
        if (!vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes();
        }
        try {
            Integer numG = wk5.h0.g(v55.c1.f378898a.k(new RepairerConfigGlobalStorageAvailableBytes()));
            m2.j("MicroMsg.StorageDisableAlert", "getAvailableSizeFromRepairer, availableBytes = " + numG, null);
            if (numG == null) {
                return -1L;
            }
            return numG.intValue() * 1024 * 1024;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public final p0 b(long j16) {
        oh5.o oVarC = c();
        m2.j("MicroMsg.StorageDisableAlert", "getStorageStatusByAvailableSize, availableSize = " + j16 + ", threshold = " + oVarC, null);
        return j16 > ((Number) oVarC.f319915d).longValue() ? p0.f222337d : j16 > ((Number) oVarC.f319916e).longValue() ? p0.f222338e : p0.f222339f;
    }

    public final oh5.o c() {
        long j16 = 1024;
        long j17 = ((f222343b / j16) / j16) / j16;
        oh5.o oVar = (oh5.o) f222344c.get(j17 <= 8 ? o0.f222330d : j17 <= 16 ? o0.f222331e : j17 <= 32 ? o0.f222332f : j17 <= 64 ? o0.f222333g : j17 <= 128 ? o0.f222334h : o0.f222335i);
        return oVar == null ? f222345d : oVar;
    }

    public final boolean d() {
        p0 p0Var;
        long jA = a();
        m2.j("MicroMsg.StorageDisableAlert", "getStorageStatus, availableSize = " + jA, null);
        if (jA < 0) {
            p0Var = p0.f222337d;
        } else {
            oh5.o oVarC = c();
            m2.j("MicroMsg.StorageDisableAlert", "getStorageStatus, threshold = " + oVarC, null);
            p0Var = jA > ((Number) oVarC.f319915d).longValue() ? p0.f222337d : jA > ((Number) oVarC.f319916e).longValue() ? p0.f222338e : p0.f222339f;
        }
        return p0Var == p0.f222339f;
    }

    public final void e(Activity activity) {
        StringBuilder sb6 = new StringBuilder("showStorageDisableAlert, dialogShowing = ");
        boolean z16 = b1.f264818a;
        sb6.append(b1.f264821d);
        m2.j("MicroMsg.StorageDisableAlert", sb6.toString(), null);
        if (activity == null) {
            m2.j("MicroMsg.StorageDisableAlert", "activity is null, return", null);
            return;
        }
        if (b1.f264821d) {
            return;
        }
        if (b1.f264822e.contains(x8.m0(a3.f181960a))) {
            m2.j("MicroMsg.StorageDisableAlert", "whiteList Activity return", null);
            ql3.f.INSTANCE.c(25984, Integer.valueOf(x41.g.CTRL_INDEX), "", "", "");
            return;
        }
        if (b1.f264823f) {
            m2.j("MicroMsg.StorageDisableAlert", "in pay scene return", null);
            ql3.f.INSTANCE.c(25984, 511, "", "", "");
            return;
        }
        b1.f264818a = true;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(a3.f181960a.getPackageName(), "com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI"));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/compatible/util/StorageDisableAlert", "showStorageDisableAlert", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/compatible/util/StorageDisableAlert", "showStorageDisableAlert", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.overridePendingTransition(0, 0);
    }
}
