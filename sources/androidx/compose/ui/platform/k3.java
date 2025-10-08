package androidx.compose.ui.platform;

import java.util.Arrays;

/* loaded from: classes8.dex */
public abstract class k3 {
    public static final String a(Object obj, String str) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (str == null) {
            str = obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('@');
        String str2 = String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
        kotlin.jvm.internal.o.f(str2, "format(format, *args)");
        sb6.append(str2);
        return sb6.toString();
    }
}
