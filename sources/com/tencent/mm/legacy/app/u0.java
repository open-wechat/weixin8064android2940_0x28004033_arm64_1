package com.tencent.mm.legacy.app;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes4.dex */
public class u0 implements Runnable {
    public u0(v0 v0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            long jK3 = r4.H("SnsMMKV").getLong("SnsMMKVCleanDbCount", -1L);
            if (jK3 < 0) {
                jK3 = l4.ic().k3();
                r4.H("SnsMMKV").y("SnsMMKVCleanDbCount", jK3);
            }
            m2.j("MicroMsg.WeChatSplashStartup", "cleanSnsTablesByTimeLimit snsDbCount:%s", Long.valueOf(jK3));
        } catch (Exception unused) {
        }
    }
}
