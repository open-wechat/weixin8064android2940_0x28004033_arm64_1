package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.vfs.r6;

/* loaded from: classes9.dex */
public class i1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            o0.c(new r6(intent.getStringExtra(ConstantsKinda.INTENT_LITEAPP_PATH)), 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "DU Done", null);
        }
    }
}
