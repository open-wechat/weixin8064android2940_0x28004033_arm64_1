package cg;

import com.google.protobuf.b4;
import com.google.protobuf.d0;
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
public final class g extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f23545d;

    /* renamed from: e, reason: collision with root package name */
    public Object f23546e;

    /* renamed from: f, reason: collision with root package name */
    public Object f23547f;

    /* renamed from: g, reason: collision with root package name */
    public int f23548g;

    /* renamed from: h, reason: collision with root package name */
    public List f23549h;

    /* renamed from: i, reason: collision with root package name */
    public p9 f23550i;

    public g(a aVar) {
        super(null);
        this.f23546e = "";
        this.f23547f = "";
        this.f23549h = Collections.emptyList();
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
        h hVarBuildPartial = buildPartial();
        if (hVarBuildPartial.isInitialized()) {
            return hVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) hVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public h buildPartial() {
        h hVar = new h(this);
        hVar.traceId_ = this.f23546e;
        hVar.traceName_ = this.f23547f;
        hVar.rootTaskId_ = this.f23548g;
        p9 p9Var = this.f23550i;
        if (p9Var == null) {
            if ((this.f23545d & 1) != 0) {
                this.f23549h = Collections.unmodifiableList(this.f23549h);
                this.f23545d &= -2;
            }
            hVar.taskTimeTrace_ = this.f23549h;
        } else {
            hVar.taskTimeTrace_ = p9Var.g();
        }
        onBuilt();
        return hVar;
    }

    public Object clone() {
        return (g) m81clone();
    }

    public final p9 d() {
        if (this.f23550i == null) {
            this.f23550i = new p9(this.f23549h, (this.f23545d & 1) != 0, getParentForChildren(), isClean());
            this.f23549h = null;
        }
        return this.f23550i;
    }

    public g e(h hVar) {
        if (hVar == h.getDefaultInstance()) {
            return this;
        }
        if (!hVar.getTraceId().isEmpty()) {
            this.f23546e = hVar.traceId_;
            onChanged();
        }
        if (!hVar.getTraceName().isEmpty()) {
            this.f23547f = hVar.traceName_;
            onChanged();
        }
        if (hVar.getRootTaskId() != 0) {
            this.f23548g = hVar.getRootTaskId();
            onChanged();
        }
        if (this.f23550i == null) {
            if (!hVar.taskTimeTrace_.isEmpty()) {
                if (this.f23549h.isEmpty()) {
                    this.f23549h = hVar.taskTimeTrace_;
                    this.f23545d &= -2;
                } else {
                    if ((this.f23545d & 1) == 0) {
                        this.f23549h = new ArrayList(this.f23549h);
                        this.f23545d |= 1;
                    }
                    this.f23549h.addAll(hVar.taskTimeTrace_);
                }
                onChanged();
            }
        } else if (!hVar.taskTimeTrace_.isEmpty()) {
            if (this.f23550i.p()) {
                this.f23550i.f27025a = null;
                this.f23550i = null;
                this.f23549h = hVar.taskTimeTrace_;
                this.f23545d &= -2;
                this.f23550i = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f23550i.b(hVar.taskTimeTrace_);
            }
        }
        onChanged();
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cg.g f(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = cg.h.access$3400()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            cg.h r3 = (cg.h) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            if (r3 == 0) goto L10
            r2.e(r3)
        L10:
            return r2
        L11:
            r3 = move-exception
            goto L1f
        L13:
            r3 = move-exception
            com.google.protobuf.o8 r4 = r3.f27355d     // Catch: java.lang.Throwable -> L11
            cg.h r4 = (cg.h) r4     // Catch: java.lang.Throwable -> L11
            java.io.IOException r3 = r3.j()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r0 = r4
        L1f:
            if (r0 == 0) goto L24
            r2.e(r0)
        L24:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cg.g.f(com.google.protobuf.d0, com.google.protobuf.t4):cg.g");
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return h.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return i.f23553c;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = i.f23554d;
        j6Var.c(h.class, g.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (g) m82mergeUnknownFields(waVar);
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
        return h.getDefaultInstance();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        h hVarBuildPartial = buildPartial();
        if (hVarBuildPartial.isInitialized()) {
            return hVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) hVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof h) {
            e((h) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public g(r5 r5Var, a aVar) {
        super(r5Var);
        this.f23546e = "";
        this.f23547f = "";
        this.f23549h = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof h) {
            e((h) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
