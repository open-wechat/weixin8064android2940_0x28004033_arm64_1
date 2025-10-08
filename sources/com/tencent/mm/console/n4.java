package com.tencent.mm.console;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class n4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "extras is null", null);
        } else {
            extras.putInt(oa.b.SOURCE, 4);
            gg5.e1.b(extras, null);
        }
    }
}
