package fk;

import com.eclipsesource.mmv8.InSandboxByteBuffer;
import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class d2 implements JavaCallback {

    /* renamed from: a */
    public final /* synthetic */ h2 f229962a;

    public d2(h2 h2Var) {
        this.f229962a = h2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 1 || v8Array.getType(0) != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBuffer", "get invalid parameters", null);
            return null;
        }
        int integer = v8Array.getInteger(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8DirectApiSharedBuffer", "get, id:%d", Integer.valueOf(integer));
        HashMap map = (HashMap) ((n0) this.f229962a.f230002b).f230051b;
        if (!map.containsKey(Integer.valueOf(integer))) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SharedV8ArrayBufferMgr", "get: id %d not exist", Integer.valueOf(integer));
            return null;
        }
        m0 m0Var = (m0) map.get(Integer.valueOf(integer));
        if (m0Var.f230043d == null) {
            InSandboxByteBuffer inSandboxByteBuffer = m0Var.f230041b;
            if (!inSandboxByteBuffer.isReleased()) {
                m0Var.f230043d = m0Var.f230040a.e().newSharedV8ArrayBuffer(inSandboxByteBuffer);
            }
        }
        return m0Var.f230043d;
    }
}
