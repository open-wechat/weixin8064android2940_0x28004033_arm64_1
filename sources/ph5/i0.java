package ph5;

import java.util.List;

/* loaded from: classes8.dex */
public abstract class i0 extends h0 {
    public static final int E(List list, int i16) {
        if (i16 >= 0 && i16 <= c0.h(list)) {
            return c0.h(list) - i16;
        }
        throw new IndexOutOfBoundsException("Element index " + i16 + " must be in range [" + new ji5.k(0, c0.h(list)) + "].");
    }

    public static final int F(List list, int i16) {
        if (i16 >= 0 && i16 <= list.size()) {
            return list.size() - i16;
        }
        throw new IndexOutOfBoundsException("Position index " + i16 + " must be in range [" + new ji5.k(0, list.size()) + "].");
    }
}
