package xj5;

import dk5.s;
import java.util.List;
import kk5.c2;
import kk5.c3;
import kk5.l2;
import kk5.o0;
import kk5.r1;
import kk5.z0;
import kotlin.jvm.internal.o;
import lk5.l;
import mk5.i;
import mk5.m;
import ph5.p0;

/* loaded from: classes14.dex */
public final class a extends z0 implements nk5.d {

    /* renamed from: e */
    public final l2 f424344e;

    /* renamed from: f */
    public final b f424345f;

    /* renamed from: g */
    public final boolean f424346g;

    /* renamed from: h */
    public final r1 f424347h;

    public a(l2 typeProjection, b constructor, boolean z16, r1 attributes) {
        o.g(typeProjection, "typeProjection");
        o.g(constructor, "constructor");
        o.g(attributes, "attributes");
        this.f424344e = typeProjection;
        this.f424345f = constructor;
        this.f424346g = z16;
        this.f424347h = attributes;
    }

    @Override // kk5.z0, kk5.c3
    public c3 A0(boolean z16) {
        if (z16 == this.f424346g) {
            return this;
        }
        return new a(this.f424344e, this.f424345f, z16, this.f424347h);
    }

    @Override // kk5.c3
    /* renamed from: B0 */
    public c3 y0(l kotlinTypeRefiner) {
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        l2 l2VarC = this.f424344e.c(kotlinTypeRefiner);
        o.f(l2VarC, "refine(...)");
        return new a(l2VarC, this.f424345f, this.f424346g, this.f424347h);
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        if (z16 == this.f424346g) {
            return this;
        }
        return new a(this.f424344e, this.f424345f, z16, this.f424347h);
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        o.g(newAttributes, "newAttributes");
        return new a(this.f424344e, this.f424345f, this.f424346g, newAttributes);
    }

    @Override // kk5.o0
    public s U() {
        return m.a(i.f305706e, true, new String[0]);
    }

    @Override // kk5.z0
    public String toString() {
        StringBuilder sb6 = new StringBuilder("Captured(");
        sb6.append(this.f424344e);
        sb6.append(')');
        sb6.append(this.f424346g ? "?" : "");
        return sb6.toString();
    }

    @Override // kk5.o0
    public List u0() {
        return p0.f327427d;
    }

    @Override // kk5.o0
    public r1 v0() {
        return this.f424347h;
    }

    @Override // kk5.o0
    public c2 w0() {
        return this.f424345f;
    }

    @Override // kk5.o0
    public boolean x0() {
        return this.f424346g;
    }

    @Override // kk5.o0
    public o0 y0(l kotlinTypeRefiner) {
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        l2 l2VarC = this.f424344e.c(kotlinTypeRefiner);
        o.f(l2VarC, "refine(...)");
        return new a(l2VarC, this.f424345f, this.f424346g, this.f424347h);
    }
}
