package com.tencent.mm.legacy.app;

import com.tencent.mm.repairer.config.global.RepairerConfigUseNewDeviceChangeDetect;
import com.tencent.mm.sdk.platformtools.a3;
import java.io.File;

/* loaded from: classes8.dex */
public class h0 extends sg0.x {
    public h0(WeChatSplashStartup weChatSplashStartup) {
    }

    @Override // sg0.t
    public void b() {
        if (a3.q()) {
            synchronized (vn.w0.f384966p) {
                int iC = qy1.d.g().c(new RepairerConfigUseNewDeviceChangeDetect());
                if (iC != 0) {
                    try {
                        if (iC != 1) {
                            File file = vn.w0.f384965o;
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                        } else {
                            File file2 = vn.w0.f384965o;
                            if (file2.exists()) {
                                file2.delete();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
