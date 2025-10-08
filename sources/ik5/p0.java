package ik5;

import java.util.List;
import kk5.d3;
import kk5.r2;
import kk5.v2;
import kk5.z0;
import kk5.z2;
import nj5.o1;
import ti5.i2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class p0 extends wi5.l implements a0 {

    /* renamed from: o, reason: collision with root package name */
    public final o1 f270750o;

    /* renamed from: p, reason: collision with root package name */
    public final pj5.g f270751p;

    /* renamed from: q, reason: collision with root package name */
    public final pj5.k f270752q;

    /* renamed from: r, reason: collision with root package name */
    public final pj5.m f270753r;

    /* renamed from: s, reason: collision with root package name */
    public final z f270754s;

    /* renamed from: t, reason: collision with root package name */
    public z0 f270755t;

    /* renamed from: u, reason: collision with root package name */
    public z0 f270756u;

    /* renamed from: v, reason: collision with root package name */
    public List f270757v;

    /* renamed from: w, reason: collision with root package name */
    public z0 f270758w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(jk5.c0 storageManager, ti5.m containingDeclaration, ui5.k annotations, sj5.g name, ti5.g0 visibility, o1 proto, pj5.g nameResolver, pj5.k typeTable, pj5.m versionRequirementTable, z zVar) {
        super(storageManager, containingDeclaration, annotations, name, x1.f364928a, visibility);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(visibility, "visibility");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        this.f270750o = proto;
        this.f270751p = nameResolver;
        this.f270752q = typeTable;
        this.f270753r = versionRequirementTable;
        this.f270754s = zVar;
    }

    @Override // ik5.a0
    public pj5.g W() {
        return this.f270751p;
    }

    @Override // ik5.a0
    public z X() {
        return this.f270754s;
    }

    @Override // ti5.a2
    public ti5.n d(v2 substitutor) {
        kotlin.jvm.internal.o.g(substitutor, "substitutor");
        if (substitutor.h()) {
            return this;
        }
        jk5.c0 c0Var = this.f392374h;
        ti5.m mVarE = e();
        kotlin.jvm.internal.o.f(mVarE, "getContainingDeclaration(...)");
        ui5.k annotations = getAnnotations();
        kotlin.jvm.internal.o.f(annotations, "<get-annotations>(...)");
        sj5.g name = getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        p0 p0Var = new p0(c0Var, mVarE, annotations, name, this.f392375i, this.f270750o, this.f270751p, this.f270752q, this.f270753r, this.f270754s);
        List listL = l();
        z0 z0VarV0 = v0();
        d3 d3Var = d3.f291134f;
        kk5.o0 o0VarI = substitutor.i(z0VarV0, d3Var);
        kotlin.jvm.internal.o.f(o0VarI, "safeSubstitute(...)");
        z0 z0VarA = r2.a(o0VarI);
        kk5.o0 o0VarI2 = substitutor.i(u0(), d3Var);
        kotlin.jvm.internal.o.f(o0VarI2, "safeSubstitute(...)");
        p0Var.w0(listL, z0VarA, r2.a(o0VarI2));
        return p0Var;
    }

    @Override // ti5.j
    public z0 k() {
        z0 z0Var = this.f270758w;
        if (z0Var != null) {
            return z0Var;
        }
        kotlin.jvm.internal.o.o("defaultTypeImpl");
        throw null;
    }

    public ti5.g s0() {
        if (kk5.s0.a(u0())) {
            return null;
        }
        ti5.j jVarI = u0().w0().i();
        if (jVarI instanceof ti5.g) {
            return (ti5.g) jVarI;
        }
        return null;
    }

    @Override // ik5.a0
    public pj5.k u() {
        return this.f270752q;
    }

    public z0 u0() {
        z0 z0Var = this.f270756u;
        if (z0Var != null) {
            return z0Var;
        }
        kotlin.jvm.internal.o.o("expandedType");
        throw null;
    }

    public z0 v0() {
        z0 z0Var = this.f270755t;
        if (z0Var != null) {
            return z0Var;
        }
        kotlin.jvm.internal.o.o("underlyingType");
        throw null;
    }

    public final void w0(List declaredTypeParameters, z0 underlyingType, z0 expandedType) {
        dk5.s sVarB;
        kotlin.jvm.internal.o.g(declaredTypeParameters, "declaredTypeParameters");
        kotlin.jvm.internal.o.g(underlyingType, "underlyingType");
        kotlin.jvm.internal.o.g(expandedType, "expandedType");
        this.f392376m = declaredTypeParameters;
        this.f270755t = underlyingType;
        this.f270756u = expandedType;
        this.f270757v = i2.b(this);
        ti5.g gVarS0 = s0();
        if (gVarS0 == null || (sVarB = gVarS0.B()) == null) {
            sVarB = dk5.r.f212256b;
        }
        this.f270758w = z2.n(this, sVarB, new wi5.h(this));
    }
}
