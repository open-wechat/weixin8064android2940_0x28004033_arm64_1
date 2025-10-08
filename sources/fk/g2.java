package fk;

import com.eclipsesource.mmv8.InSandboxByteBuffer;
import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8ArrayBuffer;
import com.eclipsesource.mmv8.V8Context;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class g2 implements JavaCallback {

    /* renamed from: a */
    public final /* synthetic */ h2 f229994a;

    public g2(h2 h2Var) {
        this.f229994a = h2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 1 || v8Array.getType(0) != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBuffer", "get invalid parameters", null);
            return null;
        }
        k0 k0VarA = ((j0) this.f229994a.f230003c).a(v8Array.getInteger(0));
        if (k0VarA == null) {
            return null;
        }
        if (k0VarA.f230019a == null) {
            V8Context v8ContextE = k0VarA.f230022d.e();
            InSandboxByteBuffer inSandboxByteBuffer = k0VarA.f230020b;
            kotlin.jvm.internal.o.d(inSandboxByteBuffer);
            k0VarA.f230019a = v8ContextE.newSharedV8ArrayBuffer(inSandboxByteBuffer);
        }
        V8ArrayBuffer v8ArrayBuffer = k0VarA.f230019a;
        kotlin.jvm.internal.o.d(v8ArrayBuffer);
        return v8ArrayBuffer;
    }
}
