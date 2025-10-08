package cm5;

import bm5.k;
import java.io.EOFException;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f25374a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(wk5.c.f393260a);
        o.f(bytes, "(this as java.lang.String).getBytes(charset)");
        f25374a = bytes;
    }

    public static final String a(k readUtf8Line, long j16) throws EOFException {
        o.g(readUtf8Line, "$this$readUtf8Line");
        if (j16 > 0) {
            long j17 = j16 - 1;
            if (readUtf8Line.c(j17) == ((byte) 13)) {
                String strU = readUtf8Line.u(j17, wk5.c.f393260a);
                readUtf8Line.skip(2L);
                return strU;
            }
        }
        String strU2 = readUtf8Line.u(j16, wk5.c.f393260a);
        readUtf8Line.skip(1L);
        return strU2;
    }
}
