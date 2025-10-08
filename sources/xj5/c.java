package xj5;

import java.util.Collection;
import java.util.List;
import kk5.d3;
import kk5.l2;
import kk5.o0;
import kotlin.jvm.internal.o;
import lk5.s;
import ph5.b0;
import ph5.p0;
import ti5.j;

/* loaded from: classes14.dex */
public final class c implements b {

    /* renamed from: a */
    public final l2 f424348a;

    /* renamed from: b */
    public s f424349b;

    public c(l2 projection) {
        o.g(projection, "projection");
        this.f424348a = projection;
        projection.b();
        d3 d3Var = d3.f291134f;
    }

    @Override // kk5.c2
    public Collection a() {
        l2 l2Var = this.f424348a;
        o0 type = l2Var.b() == d3.f291136h ? l2Var.getType() : h().p();
        o.d(type);
        return b0.c(type);
    }

    @Override // kk5.c2
    public List getParameters() {
        return p0.f327427d;
    }

    @Override // xj5.b
    public l2 getProjection() {
        return this.f424348a;
    }

    @Override // kk5.c2
    public qi5.o h() {
        qi5.o oVarH = this.f424348a.getType().w0().h();
        o.f(oVarH, "getBuiltIns(...)");
        return oVarH;
    }

    @Override // kk5.c2
    public /* bridge */ /* synthetic */ j i() {
        return null;
    }

    @Override // kk5.c2
    public boolean j() {
        return false;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + this.f424348a + ')';
    }
}
