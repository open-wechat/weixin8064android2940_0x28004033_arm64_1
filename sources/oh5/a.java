package oh5;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a(Throwable th6, Throwable exception) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(th6, "<this>");
        kotlin.jvm.internal.o.g(exception, "exception");
        if (th6 != exception) {
            Integer num = yh5.a.f436995a;
            if (num == null || num.intValue() >= 19) {
                th6.addSuppressed(exception);
                return;
            }
            Method method = xh5.a.f423925a;
            if (method != null) {
                method.invoke(th6, exception);
            }
        }
    }

    public static final String b(Throwable th6) {
        kotlin.jvm.internal.o.g(th6, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th6.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
