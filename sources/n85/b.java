package n85;

import android.util.Log;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements a {
    @Override // n85.a
    public void a(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
    }

    @Override // n85.a
    public void d(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
    }

    @Override // n85.a
    public void e(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
    }

    @Override // n85.a
    public void i(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
    }

    @Override // n85.a
    public void printErrStackTrace(String tag, Throwable tr5, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(tr5, "tr");
        o.g(obj, "obj");
        Log.getStackTraceString(tr5);
    }

    @Override // n85.a
    public void w(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
    }
}
