package gc;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class a implements tf5.b {
    @Override // tf5.b
    public void d(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            rc.c.a(str, format, new Object[0]);
        } else {
            rc.c.a(str, String.format(format, Arrays.copyOf(objects, objects.length)), new Object[0]);
        }
    }

    @Override // tf5.b
    public void e(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            rc.c.b(str, format, new Object[0]);
        } else {
            rc.c.b(str, String.format(format, Arrays.copyOf(objects, objects.length)), new Object[0]);
        }
    }

    @Override // tf5.b
    public void i(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            rc.c.c(str, format, new Object[0]);
        } else {
            rc.c.c(str, String.format(format, Arrays.copyOf(objects, objects.length)), new Object[0]);
        }
    }

    @Override // tf5.b
    public void v(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            rc.c.d(str, format, new Object[0]);
        } else {
            rc.c.d(str, String.format(format, Arrays.copyOf(objects, objects.length)), new Object[0]);
        }
    }

    @Override // tf5.b
    public void w(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            rc.c.e(str, format, new Object[0]);
        } else {
            rc.c.e(str, String.format(format, Arrays.copyOf(objects, objects.length)), new Object[0]);
        }
    }
}
