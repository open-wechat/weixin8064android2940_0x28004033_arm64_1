package rh5;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class b extends a {
    public static final int c(int i16, int... other) {
        o.g(other, "other");
        for (int i17 : other) {
            i16 = Math.min(i16, i17);
        }
        return i16;
    }
}
