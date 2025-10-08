package com.tencent.mm.plugin.crashfix.jni;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class GLConsumerHook {
    public static native int hook();

    public static void report(long j16) {
        if (j16 == -1) {
            m2.j("MicroMsg.GLConsumerHook", "test succ", null);
        } else {
            if (j16 == 0) {
                m2.e("MicroMsg.GLConsumerHook", "null pointer", null);
                return;
            }
            m2.j("MicroMsg.GLConsumerHook", "pointer addr " + Long.toHexString(j16), null);
        }
    }
}
