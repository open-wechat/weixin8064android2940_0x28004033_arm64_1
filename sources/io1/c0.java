package io1;

/* loaded from: classes10.dex */
public abstract class c0 {
    public static final int a(int i16, boolean z16) {
        if ((65536 & i16) == 0 && (!z16 || (1073741824 & i16) == 0)) {
            if ((i16 & 4096) != 0) {
                return 2;
            }
            int i17 = i16 & 4095;
            if (i17 != 1 && i17 != 12 && i17 != 13) {
                return 1;
            }
        }
        return 0;
    }
}
