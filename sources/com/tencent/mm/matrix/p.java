package com.tencent.mm.matrix;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import vn.w0;

/* loaded from: classes6.dex */
public class p implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        String str = Build.BRAND;
        boolean z16 = false;
        if ((!str.toLowerCase().contains("lenovo") || !w0.m().toLowerCase().contains("tb")) && !str.toLowerCase().contains("royole")) {
            z16 = true;
        }
        m2.j("MatrixDelegate", "cameraCacheDevice = " + z16, null);
        if (z16) {
            return;
        }
        r4.G().C("clicfg_camera_util_use_cache_new", z16);
        r4.G().C("clicfg_voip_camera_info_use_cache_new", z16);
    }
}
