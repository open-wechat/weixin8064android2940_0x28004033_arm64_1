package f4;

import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class c {
    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int b(Object... objArr) {
        return Objects.hash(objArr);
    }
}
