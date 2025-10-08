package dh;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.tencent.matrix.hook.junwind.JUnwindJni;
import com.tencent.matrix.hook.junwind.PthreadHackJni;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class s {
    public String a(int i16) {
        if (i16 == Process.myTid()) {
            return b();
        }
        if (i16 == Process.myPid()) {
            Looper mainLooper = Looper.getMainLooper();
            kotlin.jvm.internal.o.f(mainLooper, "Looper.getMainLooper()");
            Thread thread = mainLooper.getThread();
            kotlin.jvm.internal.o.f(thread, "Looper.getMainLooper().thread");
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace == null) {
                return "";
            }
            ArrayList arrayList = new ArrayList(stackTrace.length);
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                kotlin.jvm.internal.o.f(className, "className");
                if (!wk5.n0.y(className, "com.tencent.matrix", false) && !wk5.n0.y(className, "java.lang.reflect", false) && !wk5.n0.y(className, "$Proxy2", false) && !wk5.n0.y(className, "android.os", false)) {
                    arrayList.add(stackTraceElement);
                }
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StackTraceElement stackTraceElement2 = (StackTraceElement) it.next();
                sb6.append(sb6.length() == 0 ? "" : "\n");
                sb6.append("at ");
                sb6.append(stackTraceElement2);
            }
            if (sb6.length() == 0) {
                return "";
            }
            return "Matrix\n" + ((Object) sb6);
        }
        if (PthreadHackJni.d() && JUnwindJni.e(false, 1, null)) {
            return JUnwindJni.f(i16, null, false, null, 14, null);
        }
        for (Thread thread2 : Thread.getAllStackTraces().keySet()) {
            if ((thread2 instanceof HandlerThread) && ((HandlerThread) thread2).getThreadId() == i16) {
                kotlin.jvm.internal.o.g(thread2, "thread");
                StackTraceElement[] stackTrace2 = thread2.getStackTrace();
                if (stackTrace2 == null) {
                    return "";
                }
                ArrayList arrayList2 = new ArrayList(stackTrace2.length);
                for (StackTraceElement stackTraceElement3 : stackTrace2) {
                    String className2 = stackTraceElement3.getClassName();
                    kotlin.jvm.internal.o.f(className2, "className");
                    if (!wk5.n0.y(className2, "com.tencent.matrix", false) && !wk5.n0.y(className2, "java.lang.reflect", false) && !wk5.n0.y(className2, "$Proxy2", false) && !wk5.n0.y(className2, "android.os", false)) {
                        arrayList2.add(stackTraceElement3);
                    }
                }
                StringBuilder sb7 = new StringBuilder();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    StackTraceElement stackTraceElement4 = (StackTraceElement) it5.next();
                    sb7.append(sb7.length() == 0 ? "" : "\n");
                    sb7.append("at ");
                    sb7.append(stackTraceElement4);
                }
                if (sb7.length() == 0) {
                    return "";
                }
                return "Matrix\n" + ((Object) sb7);
            }
        }
        return "";
    }

    public String b() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            kotlin.jvm.internal.o.f(className, "className");
            if (!wk5.n0.y(className, "com.tencent.matrix", false) && !wk5.n0.y(className, "java.lang.reflect", false) && !wk5.n0.y(className, "$Proxy2", false) && !wk5.n0.y(className, "android.os", false)) {
                arrayList.add(stackTraceElement);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StackTraceElement stackTraceElement2 = (StackTraceElement) it.next();
            sb6.append(sb6.length() == 0 ? "" : "\n");
            sb6.append("at ");
            sb6.append(stackTraceElement2);
        }
        if (sb6.length() == 0) {
            return "";
        }
        return "Matrix\n" + ((Object) sb6);
    }

    public boolean c(String str) {
        kotlin.jvm.internal.o.d(str);
        return (str.length() > 0) || wk5.i0.w(str, "Matrix", false) || wk5.i0.w(str, "JUnwind", false) || wk5.i0.w(str, "HOTTEST_PATH", false) || wk5.i0.w(str, "RUNNING", false);
    }
}
