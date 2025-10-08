package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes9.dex */
public class d4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        yy0.o1.f440471u = intent.getStringExtra("acc");
        yy0.o1.f440472v = intent.getStringExtra(StateEvent.ActionValue.STAGE_PASS);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "dkwt shell [%s %s]", yy0.o1.f440471u, yy0.o1.f440472v);
    }
}
