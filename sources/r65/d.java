package r65;

import android.os.Handler;
import android.os.Looper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class d {
    public static final String a(Throwable th6) throws IOException {
        if (th6 == null) {
            return "";
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(byteArrayOutputStream);
            th6.printStackTrace(printStream);
            String string = byteArrayOutputStream.toString();
            printStream.close();
            byteArrayOutputStream.close();
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final void b(final di5.a block) {
        o.g(block, "block");
        if (o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            block.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable(block) { // from class: r65.c

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f342890d;

                {
                    o.g(block, "function");
                    this.f342890d = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f342890d.invoke();
                }
            });
        }
    }
}
