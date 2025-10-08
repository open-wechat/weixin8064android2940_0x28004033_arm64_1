package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class f2 implements JavaCallback {

    /* renamed from: a */
    public final /* synthetic */ h2 f229982a;

    public f2(h2 h2Var) {
        this.f229982a = h2Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 1 || v8Array.getType(0) != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBuffer", "get invalid parameters", null);
            return null;
        }
        int integer = v8Array.getInteger(0);
        ((j0) this.f229982a.f230003c).b(integer);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8DirectApiSharedBuffer", "untrace, bufferId:%d", Integer.valueOf(integer));
        return null;
    }
}
