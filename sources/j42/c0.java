package j42;

import java.util.List;

/* loaded from: classes3.dex */
public abstract class c0 {
    public static Number a(List list, int i16, Number number, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            number = 0;
        }
        kotlin.jvm.internal.o.g(number, "default");
        if (list == null || i16 < 0) {
            return number;
        }
        try {
            return i16 >= list.size() ? number : (Number) list.get(i16);
        } catch (Exception e16) {
            c.a(e16, "safeGet");
            return number;
        }
    }
}
