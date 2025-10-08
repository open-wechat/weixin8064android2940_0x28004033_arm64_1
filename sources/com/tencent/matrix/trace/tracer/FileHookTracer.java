package com.tencent.matrix.trace.tracer;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import ie0.a;
import io1.g;
import io1.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ri.d;
import ri.g0;
import vl1.x;
import vs4.c;
import wk5.i0;
import wk5.n0;

/* loaded from: classes10.dex */
public class FileHookTracer extends g0 {

    /* renamed from: e */
    public static d f34415e = null;

    /* renamed from: f */
    public static String f34416f = "";

    /* renamed from: g */
    public static String[] f34417g = new String[0];

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("trace-canary");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/matrix/trace/tracer/FileHookTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/matrix/trace/tracer/FileHookTracer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native void nativeInitFileHook(String str, String[] strArr);

    private static void onFileWrite(String str, int i16, String str2, String str3) {
        d dVar = f34415e;
        if (dVar != null) {
            g gVar = (g) dVar;
            gVar.getClass();
            o.d(str);
            if (n0.y(str, "test_writable", false) || n0.y(str, "/.ref/", false) || n0.y(str, "/c2c_temp/", false) || i0.l(str, "\u2316", false) || c.f385908d || x.f384290l) {
                return;
            }
            Iterator it = m.f271587b.iterator();
            boolean z16 = false;
            while (it.hasNext()) {
                if (n0.y(str, (String) it.next(), false)) {
                    z16 = true;
                }
            }
            if (z16) {
                StringBuilder sb6 = new StringBuilder();
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                o.f(stackTrace, "getStackTrace(...)");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb6.append(stackTraceElement);
                    sb6.append(";");
                }
                r4 r4Var = gVar.f271515a;
                if (r4Var.contains(str)) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append((Object) sb6);
                o.d(str3);
                sb7.append(i0.r(str3, "\n", ";", false));
                r4Var.putString(str, sb7.toString());
                gVar.f271516b.putLong(str, fp.d.a());
                m2.j("MicroMsg.C2CWildFileCleaner", "path = " + str + ", flags = " + i16 + ", soName = " + str2, null);
            }
        }
    }

    @Override // ri.g0
    public synchronized void d() {
        super.d();
        Arrays.toString(f34417g);
        nativeInitFileHook(f34416f, f34417g);
    }

    @Override // ri.g0
    public void f() {
        super.f();
    }
}
