package com.tencent.mm.plugin.wear.model;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class f0 extends q3 {
    public f0(g0 g0Var, String str) {
        super(str);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        gh4.d dVar = (gh4.d) message.obj;
        if (dVar != null) {
            try {
                dVar.run();
            } catch (Exception e16) {
                m2.n("MicroMsg.Wear.WearWorker", e16.getCause(), "run task %s occur exception", dVar.b());
            }
        }
    }
}
