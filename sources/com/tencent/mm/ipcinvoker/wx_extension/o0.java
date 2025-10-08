package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes6.dex */
public class o0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_IPC_EXT_MM_PROTOBUF_TRANSFER_MMKV_LARGE_FILE_CLEAR_CHECK_TIMESTAMP_LONG;
            long jT = r2VarD.t(y2Var, 0L) + p0.f64440d;
            boolean z16 = x8.f182599a;
            if (jT <= System.currentTimeMillis()) {
                try {
                    r4 r4Var = k0.f64436a;
                    boolean z17 = r4Var.T() >= 20971520;
                    m2.j("MicroMsg.PluginIPC", "do check MMProtoBuf mmkv file too large, needClear[%b]", Boolean.valueOf(z17));
                    if (z17) {
                        r4Var.d();
                    }
                    j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis()));
                } catch (Throwable th6) {
                    try {
                        m2.e("MicroMsg.PluginIPC", "do check MMProtoBuf mmkv file too large, exception = %s", th6);
                        j1.u().d().x(y2.USERINFO_IPC_EXT_MM_PROTOBUF_TRANSFER_MMKV_LARGE_FILE_CLEAR_CHECK_TIMESTAMP_LONG, Long.valueOf(System.currentTimeMillis()));
                    } catch (Throwable th7) {
                        j1.u().d().x(y2.USERINFO_IPC_EXT_MM_PROTOBUF_TRANSFER_MMKV_LARGE_FILE_CLEAR_CHECK_TIMESTAMP_LONG, Long.valueOf(System.currentTimeMillis()));
                        throw th7;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
