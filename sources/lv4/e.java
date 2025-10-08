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
public final class e extends q5 implements r8 {

    /* renamed from: d */
    public int f300902d;

    /* renamed from: e */
    public y f300903e;

    /* renamed from: f */
    public List f300904f;

    /* renamed from: g */
    public p9 f300905g;

    /* renamed from: h */
    public boolean f300906h;

    /* renamed from: i */
    public y f300907i;

    public e(r5 r5Var, d dVar) {
        super(r5Var);
        this.f300904f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        f fVarBuildPartial = buildPartial();
        if (fVarBuildPartial.isInitialized()) {
            return fVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) fVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public f buildPartial() {
        f fVar = new f(this, null);
        int i16 = this.f300902d;
        fVar.f300924d = this.f300903e;
        p9 p9Var = this.f300905g;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f300904f = Collections.unmodifiableList(this.f300904f);
                this.f300902d &= -2;
            }
            fVar.f300925e = this.f300904f;
        } else {
            fVar.f300925e = p9Var.g();
        }
        fVar.f300926f = this.f300906h;
        fVar.f300927g = this.f300907i;
        onBuilt();
        return fVar;
    }

    public Object clone() {
        return (e) m97clone();
    }

    public final p9 d() {
        if (this.f300905g == null) {
            this.f300905g = new p9(this.f300904f, (this.f300902d & 1) != 0, getParentForChildren(), isClean());
            this.f300904f = null;
        }
        return this.f300905g;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lv4.e e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = lv4.f.f300923m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.d r0 = (lv4.d) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.f r2 = (lv4.f) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            lv4.f r3 = (lv4.f) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.f(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: lv4.e.e(com.google.protobuf.d0, com.google.protobuf.t4):lv4.e");
    }

    public e f(f fVar) {
        if (fVar == f.f300922i) {
            return this;
        }
        if (fVar.f300924d != null) {
            y yVarI = fVar.i();
            y yVar = this.f300903e;
            if (yVar != null) {
                x xVarG = y.g(yVar);
                xVarG.e(yVarI);
                this.f300903e = xVarG.buildPartial();
            } else {
                this.f300903e = yVarI;
            }
            onChanged();
        }
        if (this.f300905g == null) {
            if (!fVar.f300925e.isEmpty()) {
                if (this.f300904f.isEmpty()) {
                    this.f300904f = fVar.f300925e;
                    this.f300902d &= -2;
                } else {
                    if ((this.f300902d & 1) == 0) {
                        this.f300904f = new ArrayList(this.f300904f);
                        this.f300902d |= 1;
                    }
                    this.f300904f.addAll(fVar.f300925e);
                }
                onChanged();
            }
        } else if (!fVar.f300925e.isEmpty()) {
            if (this.f300905g.p()) {
                this.f300905g.f27025a = null;
                this.f300905g = null;
                this.f300904f = fVar.f300925e;
                this.f300902d &= -2;
                this.f300905g = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f300905g.b(fVar.f300925e);
            }
        }
        boolean z16 = fVar.f300926f;
        if (z16) {
            this.f300906h = z16;
            onChanged();
        }
        if (fVar.f300927g != null) {
            y yVarJ = fVar.j();
            y yVar2 = this.f300907i;
            if (yVar2 != null) {
                x xVarG2 = y.g(yVar2);
                xVarG2.e(yVarJ);
                this.f300907i = xVarG2.buildPartial();
            } else {
                this.f300907i = yVarJ;
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f.f300922i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return r0.f301057o;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301058p;
        j6Var.c(f.class, e.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m98mergeUnknownFields(wa waVar) {
        return (e) m98mergeUnknownFields(waVar);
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
        return f.f300922i;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        f fVarBuildPartial = buildPartial();
        if (fVarBuildPartial.isInitialized()) {
            return fVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) fVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    public e(d dVar) {
        super(null);
        this.f300904f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof f) {
            f((f) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof f) {
            f((f) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
