package com.tencent.mm.sdk.platformtools;

/* loaded from: classes.dex */
public abstract class d8 {
    public static final int a(String str) {
        boolean z16;
        if (str != null) {
            try {
                z16 = wk5.n0.K(str);
            } catch (NumberFormatException e16) {
                m2.e("MicroMsg.StringKt", "safeToInt fail %s", e16.getMessage());
                return 0;
            }
        }
        Integer numDecode = z16 ? 0 : Integer.decode(str);
        kotlin.jvm.internal.o.d(numDecode);
        return numDecode.intValue();
    }

    public static final long b(String str) {
        boolean z16;
        if (str != null) {
            try {
                z16 = wk5.n0.K(str);
            } catch (NumberFormatException e16) {
                m2.e("MicroMsg.StringKt", "safeToLong fail %s", e16.getMessage());
                return 0L;
            }
        }
        if (z16) {
            return 0L;
        }
        return Long.parseLong(str);
    }
}
