package cg;

import com.google.protobuf.b4;
import com.google.protobuf.d0;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.m6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t4;
import com.google.protobuf.t6;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class c extends q5 implements e {

    /* renamed from: d, reason: collision with root package name */
    public int f23537d;

    /* renamed from: e, reason: collision with root package name */
    public int f23538e;

    /* renamed from: f, reason: collision with root package name */
    public Object f23539f;

    /* renamed from: g, reason: collision with root package name */
    public Object f23540g;

    /* renamed from: h, reason: collision with root package name */
    public double f23541h;

    /* renamed from: i, reason: collision with root package name */
    public double f23542i;

    /* renamed from: m, reason: collision with root package name */
    public long f23543m;

    /* renamed from: n, reason: collision with root package name */
    public t6 f23544n;

    public c(a aVar) {
        super(null);
        this.f23539f = "";
        this.f23540g = "";
        this.f23544n = l6.emptyIntList();
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        d dVarBuildPartial = buildPartial();
        if (dVarBuildPartial.isInitialized()) {
            return dVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) dVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d buildPartial() {
        d dVar = new d(this);
        dVar.taskId_ = this.f23538e;
        dVar.taskName_ = this.f23539f;
        dVar.taskTag_ = this.f23540g;
        dVar.startTime_ = this.f23541h;
        dVar.duration_ = this.f23542i;
        dVar.taskTraits_ = this.f23543m;
        int i16 = this.f23537d;
        if ((i16 & 1) != 0) {
            ((com.google.protobuf.h) this.f23544n).f26761d = false;
            this.f23537d = i16 & (-2);
        }
        dVar.subTaskId_ = this.f23544n;
        onBuilt();
        return dVar;
    }

    public Object clone() {
        return (c) m81clone();
    }

    public c d(d dVar) {
        if (dVar == d.getDefaultInstance()) {
            return this;
        }
        if (dVar.getTaskId() != 0) {
            this.f23538e = dVar.getTaskId();
            onChanged();
        }
        if (!dVar.getTaskName().isEmpty()) {
            this.f23539f = dVar.taskName_;
            onChanged();
        }
        if (!dVar.getTaskTag().isEmpty()) {
            this.f23540g = dVar.taskTag_;
            onChanged();
        }
        if (dVar.getStartTime() != 0.0d) {
            this.f23541h = dVar.getStartTime();
            onChanged();
        }
        if (dVar.getDuration() != 0.0d) {
            this.f23542i = dVar.getDuration();
            onChanged();
        }
        if (dVar.getTaskTraits() != 0) {
            this.f23543m = dVar.getTaskTraits();
            onChanged();
        }
        if (!dVar.subTaskId_.isEmpty()) {
            if (this.f23544n.isEmpty()) {
                this.f23544n = dVar.subTaskId_;
                this.f23537d &= -2;
            } else {
                if ((this.f23537d & 1) == 0) {
                    this.f23544n = l6.mutableCopy(this.f23544n);
                    this.f23537d |= 1;
                }
                ((m6) this.f23544n).addAll(dVar.subTaskId_);
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cg.c e(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = cg.d.access$1500()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            cg.d r3 = (cg.d) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            if (r3 == 0) goto L10
            r2.d(r3)
        L10:
            return r2
        L11:
            r3 = move-exception
            goto L1f
        L13:
            r3 = move-exception
            com.google.protobuf.o8 r4 = r3.f27355d     // Catch: java.lang.Throwable -> L11
            cg.d r4 = (cg.d) r4     // Catch: java.lang.Throwable -> L11
            java.io.IOException r3 = r3.j()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r0 = r4
        L1f:
            if (r0 == 0) goto L24
            r2.d(r0)
        L24:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cg.c.e(com.google.protobuf.d0, com.google.protobuf.t4):cg.c");
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return d.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return i.f23551a;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = i.f23552b;
        j6Var.c(d.class, c.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (c) m82mergeUnknownFields(waVar);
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
        return d.getDefaultInstance();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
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
        d dVarBuildPartial = buildPartial();
        if (dVarBuildPartial.isInitialized()) {
            return dVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) dVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof d) {
            d((d) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public c(r5 r5Var, a aVar) {
        super(r5Var);
        this.f23539f = "";
        this.f23540g = "";
        this.f23544n = l6.emptyIntList();
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof d) {
            d((d) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
