package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class e3 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f26671d;

    /* renamed from: e, reason: collision with root package name */
    public List f26672e;

    /* renamed from: f, reason: collision with root package name */
    public p9 f26673f;

    public e3(o0 o0Var) {
        super(null);
        this.f26672e = Collections.emptyList();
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
        i3 i3VarBuildPartial = buildPartial();
        if (i3VarBuildPartial.isInitialized()) {
            return i3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) i3VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public i3 buildPartial() {
        i3 i3Var = new i3(this, null);
        int i16 = this.f26671d;
        p9 p9Var = this.f26673f;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f26672e = Collections.unmodifiableList(this.f26672e);
                this.f26671d &= -2;
            }
            i3Var.f26805d = this.f26672e;
        } else {
            i3Var.f26805d = p9Var.g();
        }
        onBuilt();
        return i3Var;
    }

    public Object clone() {
        return (e3) m81clone();
    }

    public final p9 d() {
        if (this.f26673f == null) {
            this.f26673f = new p9(this.f26672e, (this.f26671d & 1) != 0, getParentForChildren(), isClean());
            this.f26672e = null;
        }
        return this.f26673f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.e3 e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.i3.f26804g     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.d3 r0 = (com.google.protobuf.d3) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.i3 r2 = (com.google.protobuf.i3) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.i3 r3 = (com.google.protobuf.i3) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e3.e(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.e3");
    }

    public e3 f(i3 i3Var) {
        if (i3Var == i3.f26803f) {
            return this;
        }
        if (this.f26673f == null) {
            if (!i3Var.f26805d.isEmpty()) {
                if (this.f26672e.isEmpty()) {
                    this.f26672e = i3Var.f26805d;
                    this.f26671d &= -2;
                } else {
                    if ((this.f26671d & 1) == 0) {
                        this.f26672e = new ArrayList(this.f26672e);
                        this.f26671d |= 1;
                    }
                    this.f26672e.addAll(i3Var.f26805d);
                }
                onChanged();
            }
        } else if (!i3Var.f26805d.isEmpty()) {
            if (this.f26673f.p()) {
                this.f26673f.f27025a = null;
                this.f26673f = null;
                this.f26672e = i3Var.f26805d;
                this.f26671d &= -2;
                this.f26673f = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f26673f.b(i3Var.f26805d);
            }
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return i3.f26803f;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.S;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.T;
        j6Var.c(i3.class, e3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m82mergeUnknownFields(wa waVar) {
        return (e3) m82mergeUnknownFields(waVar);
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
        return i3.f26803f;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        i3 i3VarBuildPartial = buildPartial();
        if (i3VarBuildPartial.isInitialized()) {
            return i3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) i3VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    public e3(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26672e = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof i3) {
            f((i3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof i3) {
            f((i3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
