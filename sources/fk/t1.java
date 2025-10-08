package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class t1 implements JavaCallback {

    /* renamed from: a */
    public final /* synthetic */ q0 f230114a;

    /* renamed from: b */
    public final /* synthetic */ v1 f230115b;

    public t1(v1 v1Var, q0 q0Var) {
        this.f230115b = v1Var;
        this.f230114a = q0Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 1 || v8Array.getType(0) != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("V8DirectApiBuffer", "getNativeBuffer invalid parameters", null);
            return null;
        }
        v8Array.getInteger(0);
        ByteBuffer buffer = this.f230115b.f230149b.getBuffer(v8Array.getInteger(0), false);
        if (buffer != null) {
            return this.f230114a.e().newV8ArrayBuffer(buffer);
        }
        com.tencent.mm.sdk.platformtools.m2.s("V8DirectApiBuffer", "getNativeBuffer bb null", null);
        return null;
    }
}
