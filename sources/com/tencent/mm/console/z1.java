package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes3.dex */
public class z1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (vs4.c.a() || v9.f182560b) {
            ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).fa();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
        }
    }
}
