package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.HotPatchApplyEvent;
import dl.ph;

/* loaded from: classes6.dex */
public class c5 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        HotPatchApplyEvent hotPatchApplyEvent = new HotPatchApplyEvent();
        String string = intent.getExtras().getString(ConstantsKinda.INTENT_LITEAPP_PATH, "/data/local/tmp/test.apk");
        ph phVar = hotPatchApplyEvent.f51786g;
        phVar.f213839e = string;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "hotpatch test [%s]", phVar.f213839e);
        hotPatchApplyEvent.e();
    }
}
