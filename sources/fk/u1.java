package fk;

import com.eclipsesource.mmv8.JavaVoidCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8ArrayBuffer;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class u1 implements JavaVoidCallback {

    /* renamed from: a */
    public final /* synthetic */ v1 f230120a;

    public u1(v1 v1Var) {
        this.f230120a = v1Var;
    }

    @Override // com.eclipsesource.mmv8.JavaVoidCallback
    public void invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 2 || v8Array.getType(0) != 1 || v8Array.getType(1) != 10) {
            com.tencent.mm.sdk.platformtools.m2.s("V8DirectApiBuffer", "setNativeBuffer invalid parameters", null);
            return;
        }
        v8Array.getInteger(0);
        V8ArrayBuffer v8ArrayBuffer = (V8ArrayBuffer) v8Array.get(1);
        if (v8ArrayBuffer == null) {
            com.tencent.mm.sdk.platformtools.m2.s("V8DirectApiBuffer", "setNativeBuffer buffer null", null);
        } else {
            this.f230120a.f230149b.setBuffer(v8Array.getInteger(0), v8ArrayBuffer.getBackingStore());
            v8ArrayBuffer.release();
        }
    }
}
