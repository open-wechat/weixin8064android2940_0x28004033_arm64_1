package com.google.android.gms.internal.wearable;

import java.io.IOException;

/* loaded from: classes8.dex */
public final class zzm extends IOException {
    public zzm(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder(108);
        sb6.append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ");
        sb6.append(i16);
        sb6.append(" limit ");
        sb6.append(i17);
        sb6.append(").");
        super(sb6.toString());
    }
}
