package com.tencent.mm.console;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.recovery.wx.service.WXRecoveryUploadService;

/* loaded from: classes3.dex */
public class j2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        String stringExtra = intent.getStringExtra("fetch_base_id");
        if (TextUtils.isEmpty(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "base id is empty, abort", null);
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "base id is empty, abort", 1).show();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#RECOVERY_FETCH_PATCH, baseId = " + stringExtra, null);
        g80.e eVar = (g80.e) bv4.n0.c(g80.e.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((f80.i) eVar).getClass();
        WXRecoveryUploadService.fetchTinkerPatch(context, stringExtra);
    }
}
