package ky2;

import android.content.Intent;
import android.util.Log;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: classes11.dex */
public class p extends ye5.b {
    @Override // ye5.b, ye5.d
    public void a(File file, File file2, String str, int i16) {
        super.a(file, file2, str, i16);
        if (i16 == 1) {
            g0.INSTANCE.idkeyStat(338L, 130L, 1L, false);
            return;
        }
        if (i16 == 3) {
            g0.INSTANCE.idkeyStat(338L, 114L, 1L, false);
            return;
        }
        if (i16 == 5) {
            g0.INSTANCE.idkeyStat(338L, 115L, 1L, false);
        } else if (i16 == 6) {
            g0.INSTANCE.idkeyStat(338L, 132L, 1L, false);
        } else {
            if (i16 != 7) {
                return;
            }
            g0.INSTANCE.idkeyStat(338L, 136L, 1L, false);
        }
    }

    @Override // ye5.b, ye5.d
    public void b(File file, List list, Throwable th6) {
        super.b(file, list, th6);
        if (th6.getMessage().contains(ShareConstants.CHECK_DEX_OAT_EXIST_FAIL)) {
            g0.INSTANCE.idkeyStat(338L, 134L, 1L, false);
        } else if (th6.getMessage().contains(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL)) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(338L, 135L, 1L, false);
            g0Var.i("Tinker", "Tinker Exception:apply tinker occur dexOpt format exception " + x8.H(th6, true), null);
        } else {
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.idkeyStat(338L, 105L, 1L, false);
            g0Var2.i("Tinker", "Tinker Exception:apply tinker occur dexOpt exception " + x8.H(th6, true), null);
        }
        m8.a(com.tencent.mm.app.z.f51272c, 259, Log.getStackTraceString(th6));
    }

    @Override // ye5.b, ye5.d
    public void c(File file, SharePatchInfo sharePatchInfo, String str) {
        super.c(file, sharePatchInfo, str);
        g0.INSTANCE.idkeyStat(338L, 116L, 1L, false);
    }

    @Override // ye5.b, ye5.d
    public void d(File file, int i16) {
        super.d(file, i16);
        m2.j("Tinker.HotPatchReportHelper", "hp_report package check failed, error = %d", Integer.valueOf(i16));
        switch (i16) {
            case -8:
                g0.INSTANCE.x(338, 107, 131, false);
                break;
            case -7:
                g0.INSTANCE.x(338, 107, 113, false);
                break;
            case -6:
                g0.INSTANCE.x(338, 107, 112, false);
                break;
            case -5:
                g0.INSTANCE.x(338, 107, 111, false);
                break;
            case -4:
                g0.INSTANCE.x(338, 107, 110, false);
                break;
            case -3:
                g0.INSTANCE.x(338, 107, 109, false);
                break;
            case -2:
                g0.INSTANCE.x(338, 107, 129, false);
                break;
            case -1:
                g0.INSTANCE.x(338, 107, 108, false);
                break;
        }
    }

    @Override // ye5.b, ye5.d
    public void e(File file, String str, String str2) throws IOException {
        super.e(file, str, str2);
        g0.INSTANCE.idkeyStat(338L, 106L, 1L, false);
    }

    @Override // ye5.b, ye5.d
    public void f(File file, Throwable th6) {
        super.f(file, th6);
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(338L, 104L, 1L, false);
        g0Var.i("Tinker", "Tinker Exception:apply tinker occur unknown exception " + x8.H(th6, true), null);
    }

    @Override // ye5.b, ye5.d
    public void g(File file, boolean z16, long j16) {
        super.g(file, z16, j16);
        m2.j("Tinker.TinkerPatchReporter", "onPatchResult start", null);
        if (z16) {
            g0.INSTANCE.idkeyStat(338L, 3L, 1L, true);
        }
        if (z16) {
            g0.INSTANCE.idkeyStat(338L, 101L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(338L, 103L, 1L, false);
        }
        m2.j("Tinker.HotPatchReportHelper", "hp_report report apply cost = %d", Long.valueOf(j16));
        if (j16 < 0) {
            m2.e("Tinker.HotPatchReportHelper", "hp_report report apply cost failed, invalid cost", null);
        } else if (j16 <= 5000) {
            if (z16) {
                g0.INSTANCE.idkeyStat(338L, 117L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(338L, 122L, 1L, false);
            }
        } else if (j16 <= 10000) {
            if (z16) {
                g0.INSTANCE.idkeyStat(338L, 118L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(338L, 123L, 1L, false);
            }
        } else if (j16 <= 30000) {
            if (z16) {
                g0.INSTANCE.idkeyStat(338L, 119L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(338L, 124L, 1L, false);
            }
        } else if (j16 > 60000) {
            if (j16 >= 3600000) {
                g0.INSTANCE.idkeyStat(338L, 133L, 1L, false);
            }
            if (z16) {
                g0.INSTANCE.idkeyStat(338L, 121L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(338L, 126L, 1L, false);
            }
        } else if (z16) {
            g0.INSTANCE.idkeyStat(338L, 120L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(338L, 125L, 1L, false);
        }
        m2.c();
    }

    @Override // ye5.b, ye5.d
    public void h(Intent intent) throws Throwable {
        super.h(intent);
        KVCommCrossProcessReceiver.f148794c = 100L;
        m2.j("Tinker.HotPatchReportHelper", "hp_report try to apply patch service start", null);
        if (intent == null) {
            g0.INSTANCE.x(338, 6, 127, false);
        } else if (ShareIntentUtil.getStringExtra(intent, "patch_path_extra") == null) {
            g0.INSTANCE.x(338, 6, 128, false);
        } else {
            g0.INSTANCE.idkeyStat(338L, 6L, 1L, true);
        }
    }
}
