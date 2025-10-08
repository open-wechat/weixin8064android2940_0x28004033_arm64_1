package jh0;

import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g implements h {
    @Override // jh0.h
    public void e(String str, String str2, Object... args) {
        o.g(args, "args");
        try {
            if (args.length > 0) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(format, *args)");
            }
            o.d(str2);
        } catch (Exception unused) {
        }
    }

    @Override // jh0.h
    public void i(String str, String str2, Object... args) {
        o.g(args, "args");
        try {
            if (args.length > 0) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(format, *args)");
            }
            o.d(str2);
        } catch (Exception unused) {
        }
    }
}
