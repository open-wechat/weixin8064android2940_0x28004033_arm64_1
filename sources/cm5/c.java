package cm5;

import bm5.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class c {
    public static final int a(e0 segment, int i16) {
        int i17;
        o.g(segment, "$this$segment");
        int i18 = i16 + 1;
        int length = segment.f17041i.length;
        int[] binarySearch = segment.f17042m;
        o.g(binarySearch, "$this$binarySearch");
        int i19 = length - 1;
        int i26 = 0;
        while (true) {
            if (i26 <= i19) {
                i17 = (i26 + i19) >>> 1;
                int i27 = binarySearch[i17];
                if (i27 >= i18) {
                    if (i27 <= i18) {
                        break;
                    }
                    i19 = i17 - 1;
                } else {
                    i26 = i17 + 1;
                }
            } else {
                i17 = (-i26) - 1;
                break;
            }
        }
        return i17 >= 0 ? i17 : ~i17;
    }
}
