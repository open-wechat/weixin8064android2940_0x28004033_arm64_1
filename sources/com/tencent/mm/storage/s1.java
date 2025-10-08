package com.tencent.mm.storage;

/* loaded from: classes.dex */
public abstract class s1 {
    public static final int a(String str) {
        boolean z16;
        if (str != null) {
            try {
                z16 = wk5.n0.K(str);
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizTimeLineStorageLogicExKt", "safeToInt fail %s", e16.getMessage());
                return 0;
            }
        }
        Integer numDecode = z16 ? 0 : Integer.decode(str);
        kotlin.jvm.internal.o.d(numDecode);
        return numDecode.intValue();
    }
}
