package e92;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class b implements e {

    /* renamed from: d */
    public d f219880d;

    /* renamed from: e */
    public boolean f219881e;

    /* renamed from: f */
    public p82.e f219882f;

    /* renamed from: g */
    public q2 f219883g;

    public b() {
        m2.j("CoroutineScopeDrawerLoop", "create hashCode: " + hashCode(), null);
    }

    @Override // e92.e
    public void a() {
        this.f219881e = false;
        q2 q2Var = this.f219883g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }

    @Override // e92.e
    public void b(d callback) {
        o.g(callback, "callback");
        this.f219880d = callback;
    }

    @Override // e92.e
    public void c(p82.e eVar) {
        this.f219882f = eVar;
    }

    @Override // e92.e
    public void d() {
        x0 x0VarA;
        this.f219881e = true;
        q2 q2Var = this.f219883g;
        q2 q2VarD = null;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        p82.e eVar = this.f219882f;
        if (eVar != null && (x0VarA = eVar.a()) != null) {
            q2VarD = l.d(x0VarA, null, null, new a(this, null), 3, null);
        }
        this.f219883g = q2VarD;
    }
}
