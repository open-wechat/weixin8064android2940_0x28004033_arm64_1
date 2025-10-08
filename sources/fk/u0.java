package fk;

import com.eclipsesource.mmv8.V8Context;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f230119d;

    public u0(q0 q0Var) {
        this.f230119d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.J2V8.V8ContextEngine", "destroy", null);
        q0 q0Var = this.f230119d;
        Iterator it = q0Var.f230076f.iterator();
        while (it.hasNext()) {
            ((r1) it.next()).a();
        }
        q0Var.f230076f.clear();
        V8Context v8ContextE = q0Var.e();
        if (v8ContextE != null) {
            try {
                v8ContextE.release();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.J2V8.V8ContextEngine", "destroy :%s", e16);
            }
        }
    }
}
