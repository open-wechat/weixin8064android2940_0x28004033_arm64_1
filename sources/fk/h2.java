package fk;

import com.eclipsesource.mmv8.V8Object;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class h2 extends r1 {

    /* renamed from: b, reason: collision with root package name */
    public final t f230002b;

    /* renamed from: c, reason: collision with root package name */
    public final s f230003c;

    public h2(t tVar, s sVar) {
        super("WeixinArrayBuffer");
        this.f230002b = tVar;
        this.f230003c = sVar;
    }

    @Override // fk.r1
    public void a() {
        j0 j0Var = (j0) this.f230003c;
        j0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareBufferTracerManager", "untraceAll", null);
        ((HashMap) j0Var.f230014a).clear();
    }

    @Override // fk.r1
    public void c(q0 q0Var, V8Object v8Object) {
        v8Object.registerJavaMethod(new d2(this), "get");
        v8Object.registerJavaMethod(new e2(this, q0Var), "trace");
        v8Object.registerJavaMethod(new f2(this), "untrace");
        v8Object.registerJavaMethod(new g2(this), "getTraceBuffer");
    }
}
