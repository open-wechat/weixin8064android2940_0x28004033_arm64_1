package fk;

import com.eclipsesource.mmv8.MultiContextNodeJS;
import com.eclipsesource.mmv8.V8Context;

/* loaded from: classes8.dex */
public class d0 implements i1 {

    /* renamed from: a */
    public final /* synthetic */ e0 f229960a;

    public d0(e0 e0Var) {
        this.f229960a = e0Var;
    }

    @Override // fk.i1
    public V8Context a() {
        e0 e0Var = this.f229960a;
        MultiContextNodeJS multiContextNodeJS = e0Var.A;
        if (multiContextNodeJS == null) {
            throw new IllegalStateException("getMainContext mNodeJS not ready!");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NodeJSRuntime", "getMainContext %s", Integer.valueOf(multiContextNodeJS.getMainContext().hashCode()));
        return e0Var.A.getMainContext();
    }
}
