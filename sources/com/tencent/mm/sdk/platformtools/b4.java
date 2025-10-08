package com.tencent.mm.sdk.platformtools;

/* loaded from: classes6.dex */
public abstract class b4 {
    public static final boolean a(long j16, int i16) {
        return b(j16, i16 * 1000);
    }

    public static final boolean b(long j16, long j17) {
        return System.currentTimeMillis() - j16 > j17;
    }
}
