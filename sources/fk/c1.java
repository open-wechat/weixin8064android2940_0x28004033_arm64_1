package fk;

import com.eclipsesource.mmv8.V8Object;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f229954d;

    public c1(q0 q0Var) {
        this.f229954d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f229954d.e() != null) {
            try {
                V8Object globalObject = this.f229954d.e().getGlobalObject();
                V8Object object = globalObject.getObject("v8Console");
                if (object == null || object.isUndefined()) {
                    object = globalObject.getObject("console");
                }
                String str = this.f229954d.f230071a;
                Object[] objArr = new Object[1];
                objArr[0] = (object == null || object.isUndefined()) ? "fail" : "ok";
                com.tencent.mm.sdk.platformtools.m2.j(str, "initApi, save Inspector console %s", objArr);
                this.f229954d.f230078h = object;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.J2V8.V8ContextEngine", "get OriginConsole ex: %s", th6.getMessage());
            }
        }
        if (((a) this.f229954d.f230072b).f229937v.f51305p || q0.f230070k != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.J2V8.V8ContextEngine", "initApi, inject V8DirectApiConsole", null);
            LinkedList linkedList = this.f229954d.f230076f;
            c2 c2Var = new c2();
            c2Var.b(this.f229954d);
            linkedList.add(c2Var);
        }
        LinkedList linkedList2 = this.f229954d.f230076f;
        w2 w2Var = new w2();
        w2Var.b(this.f229954d);
        linkedList2.add(w2Var);
        q0 q0Var = this.f229954d;
        LinkedList linkedList3 = q0Var.f230076f;
        n2 n2Var = new n2();
        n2Var.b(q0Var);
        linkedList3.add(n2Var);
        q0 q0Var2 = this.f229954d;
        IJSRuntime$Config iJSRuntime$Config = ((a) q0Var2.f230072b).f229937v;
        if (q0Var2.f230073c.supportBufferStoreBindTo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.J2V8.V8ContextEngine", "[v8] [dl: ] [nativebuffer] use NativeBufferJNI", null);
            q0 q0Var3 = this.f229954d;
            q0Var3.f230073c.bufferStoreBindTo(((a) q0Var3.f230072b).f229916a.getIsolatePtr(), this.f229954d.e().getPtr());
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.J2V8.V8ContextEngine", "[v8] [dl: ] [nativebuffer] use V8DirectApi", null);
            q0 q0Var4 = this.f229954d;
            LinkedList linkedList4 = q0Var4.f230076f;
            v1 v1Var = new v1(q0Var4.f230073c);
            v1Var.b(q0Var4);
            linkedList4.add(v1Var);
        }
        q0 q0Var5 = this.f229954d;
        LinkedList linkedList5 = q0Var5.f230076f;
        h2 h2Var = new h2(q0Var5.f230074d, q0Var5.f230075e);
        h2Var.b(q0Var5);
        linkedList5.add(h2Var);
    }
}
