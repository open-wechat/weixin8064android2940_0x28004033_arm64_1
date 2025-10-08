package lv4;

import com.google.protobuf.b4;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.p9;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class h extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f300931d;

    /* renamed from: e, reason: collision with root package name */
    public List f300932e;

    /* renamed from: f, reason: collision with root package name */
    public p9 f300933f;

    /* renamed from: g, reason: collision with root package name */
    public long f300934g;

    /* renamed from: h, reason: collision with root package name */
    public long f300935h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f300936i;

    /* renamed from: m, reason: collision with root package name */
    public f f300937m;

    /* renamed from: n, reason: collision with root package name */
    public List f300938n;

    /* renamed from: o, reason: collision with root package name */
    public p9 f300939o;

    /* renamed from: p, reason: collision with root package name */
    public u0 f300940p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f300941q;

    /* renamed from: r, reason: collision with root package name */
    public List f300942r;

    /* renamed from: s, reason: collision with root package name */
    public p9 f300943s;

    /* renamed from: t, reason: collision with root package name */
    public y f300944t;

    /* renamed from: u, reason: collision with root package name */
    public y f300945u;

    public h(g gVar) {
        super(null);
        this.f300932e = Collections.emptyList();
        this.f300938n = Collections.emptyList();
        this.f300942r = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            f();
            d();
            e();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        i iVarBuildPartial = buildPartial();
        if (iVarBuildPartial.isInitialized()) {
            return iVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) iVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public i buildPartial() {
        i iVar = new i(this, null);
        int i16 = this.f300931d;
        p9 p9Var = this.f300933f;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f300932e = Collections.unmodifiableList(this.f300932e);
                this.f300931d &= -2;
            }
            iVar.f300953d = this.f300932e;
        } else {
            iVar.f300953d = p9Var.g();
        }
        iVar.f300954e = this.f300934g;
        iVar.f300955f = this.f300935h;
        iVar.f300956g = this.f300936i;
        iVar.f300957h = this.f300937m;
        p9 p9Var2 = this.f300939o;
        if (p9Var2 == null) {
            if ((this.f300931d & 2) != 0) {
                this.f300938n = Collections.unmodifiableList(this.f300938n);
                this.f300931d &= -3;
            }
            iVar.f300958i = this.f300938n;
        } else {
            iVar.f300958i = p9Var2.g();
        }
        iVar.f300959m = this.f300940p;
        iVar.f300960n = this.f300941q;
        p9 p9Var3 = this.f300943s;
        if (p9Var3 == null) {
            if ((this.f300931d & 4) != 0) {
                this.f300942r = Collections.unmodifiableList(this.f300942r);
                this.f300931d &= -5;
            }
            iVar.f300961o = this.f300942r;
        } else {
            iVar.f300961o = p9Var3.g();
        }
        iVar.f300962p = this.f300944t;
        iVar.f300963q = this.f300945u;
        onBuilt();
        return iVar;
    }

    public Object clone() {
        return (h) m65clone();
    }

    public final p9 d() {
        if (this.f300939o == null) {
            this.f300939o = new p9(this.f300938n, (this.f300931d & 2) != 0, getParentForChildren(), isClean());
            this.f300938n = null;
        }
        return this.f300939o;
    }

    public final p9 e() {
        if (this.f300943s == null) {
            this.f300943s = new p9(this.f300942r, (this.f300931d & 4) != 0, getParentForChildren(), isClean());
            this.f300942r = null;
        }
        return this.f300943s;
    }

    public final p9 f() {
        if (this.f300933f == null) {
            this.f300933f = new p9(this.f300932e, (this.f300931d & 1) != 0, getParentForChildren(), isClean());
            this.f300932e = null;
        }
        return this.f300933f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lv4.h g(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = lv4.i.f300952t     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.g r0 = (lv4.g) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.i r2 = (lv4.i) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.h(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            lv4.i r3 = (lv4.i) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.h(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: lv4.h.g(com.google.protobuf.d0, com.google.protobuf.t4):lv4.h");
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return i.f300951s;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return r0.f301065w;
    }

    public h h(i iVar) {
        if (iVar == i.f300951s) {
            return this;
        }
        if (this.f300933f == null) {
            if (!iVar.f300953d.isEmpty()) {
                if (this.f300932e.isEmpty()) {
                    this.f300932e = iVar.f300953d;
                    this.f300931d &= -2;
                } else {
                    if ((this.f300931d & 1) == 0) {
                        this.f300932e = new ArrayList(this.f300932e);
                        this.f300931d |= 1;
                    }
                    this.f300932e.addAll(iVar.f300953d);
                }
                onChanged();
            }
        } else if (!iVar.f300953d.isEmpty()) {
            if (this.f300933f.p()) {
                this.f300933f.f27025a = null;
                this.f300933f = null;
                this.f300932e = iVar.f300953d;
                this.f300931d &= -2;
                this.f300933f = l6.alwaysUseFieldBuilders ? f() : null;
            } else {
                this.f300933f.b(iVar.f300953d);
            }
        }
        long j16 = iVar.f300954e;
        if (j16 != 0) {
            this.f300934g = j16;
            onChanged();
        }
        long j17 = iVar.f300955f;
        if (j17 != 0) {
            this.f300935h = j17;
            onChanged();
        }
        boolean z16 = iVar.f300956g;
        if (z16) {
            this.f300936i = z16;
            onChanged();
        }
        if (iVar.f300957h != null) {
            f fVarK = iVar.k();
            f fVar = this.f300937m;
            if (fVar != null) {
                e builder = f.f300922i.toBuilder();
                builder.f(fVar);
                builder.f(fVarK);
                this.f300937m = builder.buildPartial();
            } else {
                this.f300937m = fVarK;
            }
            onChanged();
        }
        if (this.f300939o == null) {
            if (!iVar.f300958i.isEmpty()) {
                if (this.f300938n.isEmpty()) {
                    this.f300938n = iVar.f300958i;
                    this.f300931d &= -3;
                } else {
                    if ((this.f300931d & 2) == 0) {
                        this.f300938n = new ArrayList(this.f300938n);
                        this.f300931d |= 2;
                    }
                    this.f300938n.addAll(iVar.f300958i);
                }
                onChanged();
            }
        } else if (!iVar.f300958i.isEmpty()) {
            if (this.f300939o.p()) {
                this.f300939o.f27025a = null;
                this.f300939o = null;
                this.f300938n = iVar.f300958i;
                this.f300931d &= -3;
                this.f300939o = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f300939o.b(iVar.f300958i);
            }
        }
        if (iVar.f300959m != null) {
            u0 u0VarM = iVar.m();
            u0 u0Var = this.f300940p;
            if (u0Var != null) {
                t0 builder2 = u0.f301090i.toBuilder();
                builder2.e(u0Var);
                builder2.e(u0VarM);
                this.f300940p = builder2.buildPartial();
            } else {
                this.f300940p = u0VarM;
            }
            onChanged();
        }
        boolean z17 = iVar.f300960n;
        if (z17) {
            this.f300941q = z17;
            onChanged();
        }
        if (this.f300943s == null) {
            if (!iVar.f300961o.isEmpty()) {
                if (this.f300942r.isEmpty()) {
                    this.f300942r = iVar.f300961o;
                    this.f300931d &= -5;
                } else {
                    if ((this.f300931d & 4) == 0) {
                        this.f300942r = new ArrayList(this.f300942r);
                        this.f300931d |= 4;
                    }
                    this.f300942r.addAll(iVar.f300961o);
                }
                onChanged();
            }
        } else if (!iVar.f300961o.isEmpty()) {
            if (this.f300943s.p()) {
                this.f300943s.f27025a = null;
                this.f300943s = null;
                this.f300942r = iVar.f300961o;
                this.f300931d &= -5;
                this.f300943s = l6.alwaysUseFieldBuilders ? e() : null;
            } else {
                this.f300943s.b(iVar.f300961o);
            }
        }
        if (iVar.f300962p != null) {
            y yVarJ = iVar.j();
            y yVar = this.f300944t;
            if (yVar != null) {
                x xVarG = y.g(yVar);
                xVarG.e(yVarJ);
                this.f300944t = xVarG.buildPartial();
            } else {
                this.f300944t = yVarJ;
            }
            onChanged();
        }
        if (iVar.f300963q != null) {
            y yVarL = iVar.l();
            y yVar2 = this.f300945u;
            if (yVar2 != null) {
                x xVarG2 = y.g(yVar2);
                xVarG2.e(yVarL);
                this.f300945u = xVarG2.buildPartial();
            } else {
                this.f300945u = yVarL;
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301066x;
        j6Var.c(i.class, h.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        g(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m66mergeUnknownFields(wa waVar) {
        return (h) m66mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return i.f300951s;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        g(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        g(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        i iVarBuildPartial = buildPartial();
        if (iVarBuildPartial.isInitialized()) {
            return iVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) iVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        g(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof i) {
            h((i) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof i) {
            h((i) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public h(r5 r5Var, g gVar) {
        super(r5Var);
        this.f300932e = Collections.emptyList();
        this.f300938n = Collections.emptyList();
        this.f300942r = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            f();
            d();
            e();
        }
    }
}
