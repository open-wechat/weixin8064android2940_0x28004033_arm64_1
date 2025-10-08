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
public final class x extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f315483d;

    /* renamed from: e, reason: collision with root package name */
    public Object f315484e;

    /* renamed from: f, reason: collision with root package name */
    public List f315485f;

    /* renamed from: g, reason: collision with root package name */
    public p9 f315486g;

    public x(a aVar) {
        super(null);
        this.f315484e = "";
        this.f315485f = Collections.emptyList();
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
        y yVarBuildPartial = buildPartial();
        if (yVarBuildPartial.isInitialized()) {
            return yVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) yVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public y buildPartial() {
        y yVar = new y(this, null);
        int i16 = (this.f315483d & 1) == 0 ? 0 : 1;
        yVar.f315490e = this.f315484e;
        p9 p9Var = this.f315486g;
        if (p9Var == null) {
            if ((this.f315483d & 2) != 0) {
                this.f315485f = Collections.unmodifiableList(this.f315485f);
                this.f315483d &= -3;
            }
            yVar.f315491f = this.f315485f;
        } else {
            yVar.f315491f = p9Var.g();
        }
        yVar.f315489d = i16;
        onBuilt();
        return yVar;
    }

    public Object clone() {
        return (x) m81clone();
    }

    public final p9 d() {
        if (this.f315486g == null) {
            this.f315486g = new p9(this.f315485f, (this.f315483d & 2) != 0, getParentForChildren(), isClean());
            this.f315485f = null;
        }
        return this.f315486g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.x e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.y.f315488i     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.w r0 = (ny2.w) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.y r2 = (ny2.y) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.y r3 = (ny2.y) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: ny2.x.e(com.google.protobuf.d0, com.google.protobuf.t4):ny2.x");
    }

    public x f(y yVar) {
        if (yVar == y.f315487h) {
            return this;
        }
        if ((yVar.f315489d & 1) != 0) {
            this.f315483d |= 1;
            this.f315484e = yVar.f315490e;
            onChanged();
        }
        if (this.f315486g == null) {
            if (!yVar.f315491f.isEmpty()) {
                if (this.f315485f.isEmpty()) {
                    this.f315485f = yVar.f315491f;
                    this.f315483d &= -3;
                } else {
                    if ((this.f315483d & 2) == 0) {
                        this.f315485f = new ArrayList(this.f315485f);
                        this.f315483d |= 2;
                    }
                    this.f315485f.addAll(yVar.f315491f);
                }
                onChanged();
            }
        } else if (!yVar.f315491f.isEmpty()) {
            if (this.f315486g.p()) {
                this.f315486g.f27025a = null;
                this.f315486g = null;
                this.f315485f = yVar.f315491f;
                this.f315483d &= -3;
                this.f315486g = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f315486g.b(yVar.f315491f);
            }
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return y.f315487h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315456y;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315457z;
        j6Var.c(y.class, x.class);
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
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (x) m82mergeUnknownFields(waVar);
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
        return y.f315487h;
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
        y yVarBuildPartial = buildPartial();
        if (yVarBuildPartial.isInitialized()) {
            return yVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) yVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof y) {
            f((y) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public x(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315484e = "";
        this.f315485f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof y) {
            f((y) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
