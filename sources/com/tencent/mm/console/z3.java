package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;
import x52.nl;

/* loaded from: classes3.dex */
public class z3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        String stringExtra = intent.getStringExtra("video_path");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u5f00\u542f \u76f4\u64ad\u672c\u5730\u63a8\u6d41: " + stringExtra, 1).show();
        com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class));
        v4Var.getClass();
        if (((Number) ((o32.g) ((oh5.n) nl.T3).getValue()).p()).intValue() == 1) {
            v4Var.f63097o = stringExtra;
        } else {
            v4Var.f63097o = null;
        }
    }
}
