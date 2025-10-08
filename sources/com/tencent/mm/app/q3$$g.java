package com.tencent.mm.app;

import android.os.Environment;
import android.os.StatFs;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final /* synthetic */ class q3$$g implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        f4 f4Var = new f4();
        try {
            f4Var.f50751a = Environment.getDataDirectory().getPath();
            StatFs statFs = new StatFs(f4Var.f50751a);
            f4Var.f50752b = statFs.getBlockSizeLong();
            f4Var.f50753c = statFs.getBlockCountLong();
            f4Var.f50754d = statFs.getAvailableBlocksLong();
        } catch (Throwable unused) {
        }
        try {
            f4Var.f50758h = vj0.b.f0();
            StatFs statFs2 = new StatFs(f4Var.f50758h);
            f4Var.f50759i = statFs2.getBlockSizeLong();
            f4Var.f50760j = statFs2.getBlockCountLong();
            f4Var.f50761k = statFs2.getAvailableBlocksLong();
        } catch (Throwable unused2) {
        }
        return f4Var;
    }
}
