package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.plugin.sight.base.SightVideoJNI;

/* loaded from: classes7.dex */
public class k5 implements Runnable {
    public k5(l5 l5Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        SightVideoJNI.registerALL();
    }
}
