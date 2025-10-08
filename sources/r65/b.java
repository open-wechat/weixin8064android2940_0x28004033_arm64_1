package r65;

import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static a f342889a;

    public static final void a(String str, String str2, Object... obj) {
        o.g(obj, "obj");
        if (f342889a != null) {
            if (!(obj.length == 0)) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                o.f(String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "format(...)");
            }
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
        }
    }

    public static final void b(String str, String str2, Object... obj) {
        o.g(obj, "obj");
        if (f342889a != null) {
            if (!(obj.length == 0)) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(...)");
            }
            if (str2 == null) {
                str2 = "";
            }
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
            m2.e("MicroMsg.TAVKit:" + str, str2, null);
        }
    }

    public static final void c(String str, String str2, Object... obj) {
        o.g(obj, "obj");
        if (f342889a != null) {
            if (!(obj.length == 0)) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(...)");
            }
            if (str2 == null) {
                str2 = "";
            }
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
            m2.j("MicroMsg.TAVKit:" + str, str2, null);
        }
    }

    public static final void d(String str, Throwable th6, String str2, Object... obj) {
        o.g(obj, "obj");
        if (f342889a != null) {
            if (!(obj.length == 0)) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(...)");
            }
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2 + "  " + Log.getStackTraceString(th6);
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
            m2.e("MicroMsg.TAVKit:" + str, str3, null);
        }
    }

    public static final void e(String str, String str2, Object... obj) {
        o.g(obj, "obj");
        if (f342889a != null) {
            if (!(obj.length == 0)) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(...)");
            }
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2 + "  " + new e();
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
            m2.j("MicroMsg.TAVKit:" + str, str3, null);
        }
    }

    public static final void f(String str, String str2, Object... obj) {
        o.g(obj, "obj");
        if (f342889a != null) {
            if (!(obj.length == 0)) {
                o.d(str2);
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                str2 = String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                o.f(str2, "format(...)");
            }
            if (str2 == null) {
                str2 = "";
            }
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
            m2.s("MicroMsg.TAVKit", str2, null);
        }
    }
}
