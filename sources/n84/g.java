package n84;

import b94.m1;
import b94.n1;
import b94.p1;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.WeakPtr;
import z74.b0;

/* loaded from: classes9.dex */
public final class g extends i84.e {

    /* renamed from: k, reason: collision with root package name */
    public final g74.a f309410k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WeakPtr weakPtr, g84.c config) {
        super(weakPtr);
        kotlin.jvm.internal.o.g(config, "config");
        this.f309410k = g74.a.f236590g;
    }

    @Override // i84.e, android.support.v4.media.session.o
    public void c() {
        b0 b0VarG0;
        BaseObjectDef baseObjectDefJ0;
        WeakPtr weakPtr = this.f268334f;
        n1 n1Var = weakPtr != null ? (n1) weakPtr.lock() : null;
        m1 m1VarJ0 = n1Var != null ? ((p1) n1Var).j0() : null;
        if (!(m1VarJ0 instanceof m84.r) || (b0VarG0 = ((m84.r) m1VarJ0).g0()) == null || (baseObjectDefJ0 = b0VarG0.j0()) == null) {
            return;
        }
        ((do5.n) baseObjectDefJ0).o0();
    }

    @Override // i84.e, android.support.v4.media.session.o
    public void d() {
        b0 b0VarG0;
        BaseObjectDef baseObjectDefJ0;
        WeakPtr weakPtr = this.f268334f;
        n1 n1Var = weakPtr != null ? (n1) weakPtr.lock() : null;
        m1 m1VarJ0 = n1Var != null ? ((p1) n1Var).j0() : null;
        if (!(m1VarJ0 instanceof m84.r) || (b0VarG0 = ((m84.r) m1VarJ0).g0()) == null || (baseObjectDefJ0 = b0VarG0.j0()) == null) {
            return;
        }
        ((do5.n) baseObjectDefJ0).Z0();
    }

    @Override // android.support.v4.media.session.o
    public void f(long j16) {
    }

    @Override // android.support.v4.media.session.o
    public void g() {
    }

    @Override // android.support.v4.media.session.o
    public void h() {
    }

    @Override // i84.e
    public g74.a l() {
        return this.f309410k;
    }
}
