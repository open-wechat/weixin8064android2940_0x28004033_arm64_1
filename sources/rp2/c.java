package rp2;

import com.tencent.mm.modelbase.i;
import iq1.m;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import ma5.g;
import th5.n;
import uh5.f;

/* loaded from: classes2.dex */
public abstract class c extends i implements m {

    /* renamed from: m, reason: collision with root package name */
    public c65.b f347690m;

    public c(c65.b bVar) {
        this.f347690m = bVar;
    }

    @Override // iq1.m
    public Object a(Continuation continuation) {
        n nVar = new n(f.b(continuation));
        g gVarJ = j();
        c65.b bVar = this.f347690m;
        if (bVar != null) {
            gVarJ.m(bVar);
        }
        this.f347690m = null;
        gVarJ.K(new b(nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // iq1.m
    public void b() {
        e();
        this.f347690m = null;
    }

    @Override // iq1.m
    public void c(Object obj) {
        com.tencent.mm.modelbase.f value = (com.tencent.mm.modelbase.f) obj;
        o.g(value, "value");
    }
}
