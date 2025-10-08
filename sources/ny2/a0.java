package ny2;

import com.google.protobuf.b4;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.t9;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class a0 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f315328d;

    /* renamed from: e, reason: collision with root package name */
    public Object f315329e;

    /* renamed from: f, reason: collision with root package name */
    public Object f315330f;

    /* renamed from: g, reason: collision with root package name */
    public int f315331g;

    /* renamed from: h, reason: collision with root package name */
    public int f315332h;

    /* renamed from: i, reason: collision with root package name */
    public Object f315333i;

    /* renamed from: m, reason: collision with root package name */
    public Object f315334m;

    /* renamed from: n, reason: collision with root package name */
    public int f315335n;

    /* renamed from: o, reason: collision with root package name */
    public j f315336o;

    /* renamed from: p, reason: collision with root package name */
    public t9 f315337p;

    public a0(a aVar) {
        super(null);
        this.f315329e = "";
        this.f315330f = "";
        this.f315333i = "";
        this.f315334m = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        b0 b0VarBuildPartial = buildPartial();
        if (b0VarBuildPartial.isInitialized()) {
            return b0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) b0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public b0 buildPartial() {
        b0 b0Var = new b0(this, null);
        int i16 = this.f315328d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        b0Var.f315341e = this.f315329e;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        b0Var.f315342f = this.f315330f;
        if ((i16 & 4) != 0) {
            b0Var.f315343g = this.f315331g;
            i17 |= 4;
        }
        if ((i16 & 8) != 0) {
            b0Var.f315344h = this.f315332h;
            i17 |= 8;
        }
        if ((i16 & 16) != 0) {
            i17 |= 16;
        }
        b0Var.f315345i = this.f315333i;
        if ((i16 & 32) != 0) {
            i17 |= 32;
        }
        b0Var.f315346m = this.f315334m;
        if ((i16 & 64) != 0) {
            b0Var.f315347n = this.f315335n;
            i17 |= 64;
        }
        if ((i16 & 128) != 0) {
            t9 t9Var = this.f315337p;
            if (t9Var == null) {
                b0Var.f315348o = this.f315336o;
            } else {
                b0Var.f315348o = (j) t9Var.b();
            }
            i17 |= 128;
        }
        b0Var.f315340d = i17;
        onBuilt();
        return b0Var;
    }

    public Object clone() {
        return (a0) m81clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.a0 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.b0.f315339r     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.z r0 = (ny2.z) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.b0 r2 = (ny2.b0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.b0 r3 = (ny2.b0) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.e(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ny2.a0.d(com.google.protobuf.d0, com.google.protobuf.t4):ny2.a0");
    }

    public a0 e(b0 b0Var) {
        j jVar;
        j jVar2;
        if (b0Var == b0.f315338q) {
            return this;
        }
        if ((b0Var.f315340d & 1) != 0) {
            this.f315328d |= 1;
            this.f315329e = b0Var.f315341e;
            onChanged();
        }
        if ((b0Var.f315340d & 2) != 0) {
            this.f315328d |= 2;
            this.f315330f = b0Var.f315342f;
            onChanged();
        }
        if ((b0Var.f315340d & 4) != 0) {
            int i16 = b0Var.f315343g;
            this.f315328d |= 4;
            this.f315331g = i16;
            onChanged();
        }
        if ((b0Var.f315340d & 8) != 0) {
            int i17 = b0Var.f315344h;
            this.f315328d |= 8;
            this.f315332h = i17;
            onChanged();
        }
        if ((b0Var.f315340d & 16) != 0) {
            this.f315328d |= 16;
            this.f315333i = b0Var.f315345i;
            onChanged();
        }
        if ((b0Var.f315340d & 32) != 0) {
            this.f315328d |= 32;
            this.f315334m = b0Var.f315346m;
            onChanged();
        }
        if ((b0Var.f315340d & 64) != 0) {
            int i18 = b0Var.f315347n;
            this.f315328d |= 64;
            this.f315335n = i18;
            onChanged();
        }
        if ((b0Var.f315340d & 128) != 0) {
            j jVarH = b0Var.h();
            t9 t9Var = this.f315337p;
            if (t9Var == null) {
                if ((this.f315328d & 128) == 0 || (jVar = this.f315336o) == null || jVar == (jVar2 = j.f315388f)) {
                    this.f315336o = jVarH;
                } else {
                    i builder = jVar2.toBuilder();
                    builder.f(jVar);
                    builder.f(jVarH);
                    this.f315336o = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(jVarH);
            }
            this.f315328d |= 128;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return b0.f315338q;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315444m;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315445n;
        j6Var.c(b0.class, a0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        j jVar;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f315337p) == null) {
            if (t9Var == null) {
                jVar = this.f315336o;
                if (jVar == null) {
                    jVar = j.f315388f;
                }
            } else {
                jVar = (j) t9Var.e();
            }
            this.f315337p = new t9(jVar, getParentForChildren(), isClean());
            this.f315336o = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (a0) m82mergeUnknownFields(waVar);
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
        return b0.f315338q;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        b0 b0VarBuildPartial = buildPartial();
        if (b0VarBuildPartial.isInitialized()) {
            return b0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) b0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof b0) {
            e((b0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public a0(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315329e = "";
        this.f315330f = "";
        this.f315333i = "";
        this.f315334m = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof b0) {
            e((b0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
