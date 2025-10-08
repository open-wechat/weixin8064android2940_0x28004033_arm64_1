package c4;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final long f19480a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f19481b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f19482c;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f19480a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f19481b = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f19482c = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception unused) {
            }
        }
    }
}
