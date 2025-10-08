package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public class v1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
        } else {
            ke3.a.INSTANCE.c("<cmd><diagnostic><MemoryHook enable='1' source='push' process='all' duration='24' hook='.*com\\.tencent\\.mm.*\\.so$;.*libhwui\\.so$;.*libEGL\\.so$;.*libGLES.*\\.so$;.*libstagefright_foundation\\.so$;.*libstagefright\\.so$;.*libandroidfw\\.so$' stack='1' min='0' max='0' force='1' enableExpt='0' sampling='1' mmap='0'/></diagnostic></cmd>");
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Hook MM so", 0).show();
        }
    }
}
