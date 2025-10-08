package lk5;

import java.util.List;
import kk5.c2;
import kk5.c3;
import kk5.r1;
import kk5.z0;
import ph5.p0;

/* loaded from: classes14.dex */
public final class n extends z0 implements nk5.d {

    /* renamed from: e */
    public final nk5.b f298621e;

    /* renamed from: f */
    public final s f298622f;

    /* renamed from: g */
    public final c3 f298623g;

    /* renamed from: h */
    public final r1 f298624h;

    /* renamed from: i */
    public final boolean f298625i;

    /* renamed from: m */
    public final boolean f298626m;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(nk5.b bVar, s sVar, c3 c3Var, r1 r1Var, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 8) != 0) {
            r1.f291205e.getClass();
            r1Var = r1.f291206f;
        }
        this(bVar, sVar, c3Var, r1Var, (i16 & 16) != 0 ? false : z16, (i16 & 32) != 0 ? false : z17);
    }

    @Override // kk5.z0, kk5.c3
    public c3 A0(boolean z16) {
        return new n(this.f298621e, this.f298622f, this.f298623g, this.f298624h, z16, false, 32, null);
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        return new n(this.f298621e, this.f298622f, this.f298623g, this.f298624h, z16, false, 32, null);
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return new n(this.f298621e, this.f298622f, this.f298623g, newAttributes, this.f298625i, this.f298626m);
    }

    @Override // kk5.o0
    /* renamed from: F0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public n y0(l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        nk5.b bVar = this.f298621e;
        s sVarB = this.f298622f.b(kotlinTypeRefiner);
        c3 c3Var = this.f298623g;
        return new n(bVar, sVarB, c3Var != null ? c3Var.z0() : null, this.f298624h, this.f298625i, false, 32, null);
    }

    @Override // kk5.o0
    public dk5.s U() {
        return mk5.m.a(mk5.i.f305706e, true, new String[0]);
    }

    @Override // kk5.o0
    public List u0() {
        return p0.f327427d;
    }

    @Override // kk5.o0
    public r1 v0() {
        return this.f298624h;
    }

    @Override // kk5.o0
    public c2 w0() {
        return this.f298622f;
    }

    @Override // kk5.o0
    public boolean x0() {
        return this.f298625i;
    }

    public n(nk5.b captureStatus, s constructor, c3 c3Var, r1 attributes, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(captureStatus, "captureStatus");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        kotlin.jvm.internal.o.g(attributes, "attributes");
        this.f298621e = captureStatus;
        this.f298622f = constructor;
        this.f298623g = c3Var;
        this.f298624h = attributes;
        this.f298625i = z16;
        this.f298626m = z17;
    }
}
