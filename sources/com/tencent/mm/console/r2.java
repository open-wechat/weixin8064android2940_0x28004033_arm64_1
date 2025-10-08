package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes7.dex */
public class r2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (vs4.c.a() || v9.f182560b) {
            RoamForegroundService.f87297f.a();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
        }
    }
}
