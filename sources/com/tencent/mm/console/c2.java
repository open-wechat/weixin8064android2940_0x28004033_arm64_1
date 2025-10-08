package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public class c2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        String str = "<cmd><diagnostic><MemoryHook enable='" + o0.a(intent.getStringExtra("enable"), "0") + "' source='push' process='all' duration='" + o0.a(intent.getStringExtra("duration"), "1") + "' hook='" + o0.a(intent.getStringExtra("hook"), ".*com\\.tencent\\.mm.*\\.so$") + "' ignore='" + o0.a(intent.getStringExtra("ignore"), "") + "' stack='" + o0.a(intent.getStringExtra("stack"), "0") + "' min='" + o0.a(intent.getStringExtra("min"), "0") + "' max='" + o0.a(intent.getStringExtra("max"), "0") + "' force='" + o0.a(intent.getStringExtra("force"), "0") + "' sampling='" + o0.a(intent.getStringExtra("sampling"), "1") + "' extreme='" + o0.a(intent.getStringExtra("extreme"), "0") + "' mmap='" + o0.a(intent.getStringExtra("mmap"), "0") + "'/></diagnostic></cmd>";
        ke3.a.INSTANCE.c(str);
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, str, 0).show();
    }
}
