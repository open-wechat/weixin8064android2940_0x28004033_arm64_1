package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;

/* loaded from: classes9.dex */
public final /* synthetic */ class o0$$e implements d5 {
    @Override // com.tencent.mm.console.d5
    public final void a(Intent intent) {
        if (vs4.c.a()) {
            String stringExtra = intent.getStringExtra("lib_path");
            String str = SharePatchFileUtil.getPatchDirectory(com.tencent.mm.app.z.f51270a.getApplication()).getAbsolutePath() + "/debug_lib";
            if (stringExtra == null || stringExtra.isEmpty()) {
                return;
            }
            w6.c(stringExtra, str + "/" + stringExtra.substring(stringExtra.lastIndexOf("/") + 1));
        }
    }
}
