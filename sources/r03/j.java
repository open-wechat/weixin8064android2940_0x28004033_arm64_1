package r03;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f341300a = new j();

    public final String a(String str, String find) {
        kotlin.jvm.internal.o.g(find, "find");
        if (str == null) {
            return null;
        }
        if (kotlin.jvm.internal.o.b(str, find)) {
            return str;
        }
        String str2 = String.format("%s(%s)", Arrays.copyOf(new Object[]{str, find}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }
}
