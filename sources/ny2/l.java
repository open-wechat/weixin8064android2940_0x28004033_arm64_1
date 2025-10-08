package ny2;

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
public final class l extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f315401d;

    /* renamed from: e, reason: collision with root package name */
    public Object f315402e;

    /* renamed from: f, reason: collision with root package name */
    public Object f315403f;

    /* renamed from: g, reason: collision with root package name */
    public List f315404g;

    /* renamed from: h, reason: collision with root package name */
    public p9 f315405h;

    /* renamed from: i, reason: collision with root package name */
    public List f315406i;

    /* renamed from: m, reason: collision with root package name */
    public p9 f315407m;

    public l(a aVar) {
        super(null);
        this.f315402e = "";
        this.f315403f = "";
        this.f315404g = Collections.emptyList();
        this.f315406i = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            e();
            f();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        m mVarBuildPartial = buildPartial();
        if (mVarBuildPartial.isInitialized()) {
            return mVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) mVarBuildPartial);
    }

    public u c() {
        return (u) f().d(v.f315477h);
    }

    public Object clone() {
        return (l) m81clone();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public m buildPartial() {
        m mVar = new m(this, null);
        int i16 = this.f315401d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        mVar.f315411e = this.f315402e;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        mVar.f315412f = this.f315403f;
        p9 p9Var = this.f315405h;
        if (p9Var == null) {
            if ((this.f315401d & 4) != 0) {
                this.f315404g = Collections.unmodifiableList(this.f315404g);
                this.f315401d &= -5;
            }
            mVar.f315413g = this.f315404g;
        } else {
            mVar.f315413g = p9Var.g();
        }
        p9 p9Var2 = this.f315407m;
        if (p9Var2 == null) {
            if ((this.f315401d & 8) != 0) {
                this.f315406i = Collections.unmodifiableList(this.f315406i);
                this.f315401d &= -9;
            }
            mVar.f315414h = this.f315406i;
        } else {
            mVar.f315414h = p9Var2.g();
        }
        mVar.f315410d = i17;
        onBuilt();
        return mVar;
    }

    public final p9 e() {
        if (this.f315405h == null) {
            this.f315405h = new p9(this.f315404g, (this.f315401d & 4) != 0, getParentForChildren(), isClean());
            this.f315404g = null;
        }
        return this.f315405h;
    }

    public final p9 f() {
        if (this.f315407m == null) {
            this.f315407m = new p9(this.f315406i, (this.f315401d & 8) != 0, getParentForChildren(), isClean());
            this.f315406i = null;
        }
        return this.f315407m;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.l g(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.m.f315409n     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.k r0 = (ny2.k) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.m r2 = (ny2.m) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.h(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.m r3 = (ny2.m) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: ny2.l.g(com.google.protobuf.d0, com.google.protobuf.t4):ny2.l");
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return m.f315408m;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315440i;
    }

    public l h(m mVar) {
        if (mVar == m.f315408m) {
            return this;
        }
        if ((mVar.f315410d & 1) != 0) {
            this.f315401d |= 1;
            this.f315402e = mVar.f315411e;
            onChanged();
        }
        if ((mVar.f315410d & 2) != 0) {
            this.f315401d |= 2;
            this.f315403f = mVar.f315412f;
            onChanged();
        }
        if (this.f315405h == null) {
            if (!mVar.f315413g.isEmpty()) {
                if (this.f315404g.isEmpty()) {
                    this.f315404g = mVar.f315413g;
                    this.f315401d &= -5;
                } else {
                    if ((this.f315401d & 4) == 0) {
                        this.f315404g = new ArrayList(this.f315404g);
                        this.f315401d |= 4;
                    }
                    this.f315404g.addAll(mVar.f315413g);
                }
                onChanged();
            }
        } else if (!mVar.f315413g.isEmpty()) {
            if (this.f315405h.p()) {
                this.f315405h.f27025a = null;
                this.f315405h = null;
                this.f315404g = mVar.f315413g;
                this.f315401d &= -5;
                this.f315405h = l6.alwaysUseFieldBuilders ? e() : null;
            } else {
                this.f315405h.b(mVar.f315413g);
            }
        }
        if (this.f315407m == null) {
            if (!mVar.f315414h.isEmpty()) {
                if (this.f315406i.isEmpty()) {
                    this.f315406i = mVar.f315414h;
                    this.f315401d &= -9;
                } else {
                    if ((this.f315401d & 8) == 0) {
                        this.f315406i = new ArrayList(this.f315406i);
                        this.f315401d |= 8;
                    }
                    this.f315406i.addAll(mVar.f315414h);
                }
                onChanged();
            }
        } else if (!mVar.f315414h.isEmpty()) {
            if (this.f315407m.p()) {
                this.f315407m.f27025a = null;
                this.f315407m = null;
                this.f315406i = mVar.f315414h;
                this.f315401d &= -9;
                this.f315407m = l6.alwaysUseFieldBuilders ? f() : null;
            } else {
                this.f315407m.b(mVar.f315414h);
            }
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315441j;
        j6Var.c(m.class, l.class);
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
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (l) m82mergeUnknownFields(waVar);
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
        return m.f315408m;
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
        m mVarBuildPartial = buildPartial();
        if (mVarBuildPartial.isInitialized()) {
            return mVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) mVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        g(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof m) {
            h((m) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof m) {
            h((m) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public l(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315402e = "";
        this.f315403f = "";
        this.f315404g = Collections.emptyList();
        this.f315406i = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            e();
            f();
        }
    }
}
