package bm5;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import wk5.n0;

/* loaded from: classes14.dex */
public abstract class v {
    public static final l a(f0 buffer) {
        kotlin.jvm.internal.o.g(buffer, "$this$buffer");
        return new z(buffer);
    }

    public static final m b(h0 buffer) {
        kotlin.jvm.internal.o.g(buffer, "$this$buffer");
        return new b0(buffer);
    }

    public static final boolean c(AssertionError isAndroidGetsocknameError) {
        Logger logger = w.f17086a;
        kotlin.jvm.internal.o.g(isAndroidGetsocknameError, "$this$isAndroidGetsocknameError");
        if (isAndroidGetsocknameError.getCause() == null) {
            return false;
        }
        String message = isAndroidGetsocknameError.getMessage();
        return message != null ? n0.y(message, "getsockname failed", false) : false;
    }

    public static final f0 d(Socket sink) throws IOException {
        Logger logger = w.f17086a;
        kotlin.jvm.internal.o.g(sink, "$this$sink");
        g0 g0Var = new g0(sink);
        OutputStream outputStream = sink.getOutputStream();
        kotlin.jvm.internal.o.f(outputStream, "getOutputStream()");
        return new e(g0Var, new x(outputStream, g0Var));
    }

    public static final h0 e(File source) {
        Logger logger = w.f17086a;
        kotlin.jvm.internal.o.g(source, "$this$source");
        return f(new FileInputStream(source));
    }

    public static final h0 f(InputStream source) {
        Logger logger = w.f17086a;
        kotlin.jvm.internal.o.g(source, "$this$source");
        return new u(source, new j0());
    }

    public static final h0 g(Socket source) throws IOException {
        Logger logger = w.f17086a;
        kotlin.jvm.internal.o.g(source, "$this$source");
        g0 g0Var = new g0(source);
        InputStream inputStream = source.getInputStream();
        kotlin.jvm.internal.o.f(inputStream, "getInputStream()");
        return new f(g0Var, new u(inputStream, g0Var));
    }
}
