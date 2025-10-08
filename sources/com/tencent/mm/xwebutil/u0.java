package com.tencent.mm.xwebutil;

import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.z2;

/* loaded from: classes6.dex */
public class u0 implements Runnable {
    public u0(v0 v0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (AppDeepBackgroundOwner.INSTANCE.isBackground()) {
            m2.j("XWeb.MM.XWebUtil", "onEnterBackground, do force kill child process", null);
            z2.d();
        }
    }
}
