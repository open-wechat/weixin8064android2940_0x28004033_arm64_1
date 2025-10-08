package com.tencent.mm.legacy.app;

import com.tencent.mm.app.b5;
import com.tencent.mm.app.x4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class q0 extends sg0.x {
    public q0(WeChatSplashStartup weChatSplashStartup) {
    }

    @Override // sg0.t
    public void b() {
        synchronized (b5.f50666b) {
            List list = b5.f50665a;
            synchronized (list) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((x4) it.next()).a();
                }
            }
            b5.f50666b[0] = true;
        }
    }
}
