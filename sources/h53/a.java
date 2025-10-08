package h53;

import java.util.Arrays;

/* loaded from: classes3.dex */
public interface a {
    default void a(String format, Object... args) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(args, "args");
        format.concat("");
        Arrays.copyOf(args, args.length);
    }
}
