package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8ArrayBuffer;
import com.eclipsesource.mmv8.V8Object;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes8.dex */
public class e2 implements JavaCallback {

    /* renamed from: a */
    public final /* synthetic */ q0 f229970a;

    /* renamed from: b */
    public final /* synthetic */ h2 f229971b;

    public e2(h2 h2Var, q0 q0Var) {
        this.f229971b = h2Var;
        this.f229970a = q0Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        i0 i0Var;
        if (v8Array.length() < 2 || v8Array.getType(0) != 10 || v8Array.getType(1) != 4) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBuffer", "get invalid parameters", null);
            return null;
        }
        V8ArrayBuffer v8ArrayBuffer = (V8ArrayBuffer) v8Array.get(0);
        String mode = v8Array.getString(1);
        s sVar = this.f229971b.f230003c;
        i0.f230006d.getClass();
        kotlin.jvm.internal.o.g(mode, "mode");
        Locale locale = Locale.ROOT;
        String lowerCase = mode.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (kotlin.jvm.internal.o.b(lowerCase, "r")) {
            i0Var = i0.f230007e;
        } else {
            String lowerCase2 = mode.toLowerCase(locale);
            kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
            i0Var = kotlin.jvm.internal.o.b(lowerCase2, "rw") ? i0.f230008f : null;
        }
        j0 j0Var = (j0) sVar;
        j0Var.getClass();
        q0 v86 = this.f229970a;
        kotlin.jvm.internal.o.g(v86, "v8");
        kotlin.jvm.internal.o.g(v8ArrayBuffer, "v8ArrayBuffer");
        int iIncrementAndGet = j0Var.f230015b.incrementAndGet();
        ((HashMap) j0Var.f230014a).put(Integer.valueOf(iIncrementAndGet), new k0(v86, v8ArrayBuffer, i0Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareBufferTracerManager", "trace[" + iIncrementAndGet + ']', null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8DirectApiSharedBuffer", "trace, traceId:%d", Integer.valueOf(iIncrementAndGet));
        return Integer.valueOf(iIncrementAndGet);
    }
}
