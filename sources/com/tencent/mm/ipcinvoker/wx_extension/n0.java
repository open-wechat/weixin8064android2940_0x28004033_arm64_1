package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class n0 implements Runnable {
    public n0(p0 p0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = new String[]{"MicroMsg.XIPC.MMProtoBufTransfer"}[0];
        try {
            r6 r6Var = new r6(a3.f181960a.getFilesDir().getAbsolutePath() + "/mmkv/" + str);
            if (r6Var.m()) {
                r6Var.l();
                w6.h(r6Var.o() + ".crc");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.PluginIPC", "delete MMProtoBufTransfer dirty file[%s] e = %s", str, e16);
        }
    }
}
