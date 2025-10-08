package rf;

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
public final class w extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f344845d;

    /* renamed from: e, reason: collision with root package name */
    public h0 f344846e;

    /* renamed from: f, reason: collision with root package name */
    public List f344847f;

    /* renamed from: g, reason: collision with root package name */
    public p9 f344848g;

    /* renamed from: h, reason: collision with root package name */
    public j f344849h;

    /* renamed from: i, reason: collision with root package name */
    public b1 f344850i;

    /* renamed from: m, reason: collision with root package name */
    public List f344851m;

    /* renamed from: n, reason: collision with root package name */
    public p9 f344852n;

    /* renamed from: o, reason: collision with root package name */
    public List f344853o;

    /* renamed from: p, reason: collision with root package name */
    public p9 f344854p;

    public w(b bVar) {
        super(null);
        this.f344847f = Collections.emptyList();
        this.f344851m = Collections.emptyList();
        this.f344853o = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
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
        x xVarBuildPartial = buildPartial();
        if (xVarBuildPartial.isInitialized()) {
            return xVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) xVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public x buildPartial() {
        x xVar = new x(this);
        xVar.coordinatingDesc_ = this.f344846e;
        p9 p9Var = this.f344848g;
        if (p9Var == null) {
            if ((this.f344845d & 1) != 0) {
                this.f344847f = Collections.unmodifiableList(this.f344847f);
                this.f344845d &= -2;
            }
            xVar.mainClips_ = this.f344847f;
        } else {
            xVar.mainClips_ = p9Var.g();
        }
        xVar.bgmClip_ = this.f344849h;
        xVar.lyricOverlayDesc_ = this.f344850i;
        p9 p9Var2 = this.f344852n;
        if (p9Var2 == null) {
            if ((this.f344845d & 2) != 0) {
                this.f344851m = Collections.unmodifiableList(this.f344851m);
                this.f344845d &= -3;
            }
            xVar.stickerOverlayDescs_ = this.f344851m;
        } else {
            xVar.stickerOverlayDescs_ = p9Var2.g();
        }
        p9 p9Var3 = this.f344854p;
        if (p9Var3 == null) {
            if ((this.f344845d & 4) != 0) {
                this.f344853o = Collections.unmodifiableList(this.f344853o);
                this.f344845d &= -5;
            }
            xVar.textOverlayDescs_ = this.f344853o;
        } else {
            xVar.textOverlayDescs_ = p9Var3.g();
        }
        onBuilt();
        return xVar;
    }

    public Object clone() {
        return (w) m65clone();
    }

    public final p9 d() {
        if (this.f344848g == null) {
            this.f344848g = new p9(this.f344847f, (this.f344845d & 1) != 0, getParentForChildren(), isClean());
            this.f344847f = null;
        }
        return this.f344848g;
    }

    public final p9 e() {
        if (this.f344852n == null) {
            this.f344852n = new p9(this.f344851m, (this.f344845d & 2) != 0, getParentForChildren(), isClean());
            this.f344851m = null;
        }
        return this.f344852n;
    }

    public final p9 f() {
        if (this.f344854p == null) {
            this.f344854p = new p9(this.f344853o, (this.f344845d & 4) != 0, getParentForChildren(), isClean());
            this.f344853o = null;
        }
        return this.f344854p;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.w g(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.x.access$27600()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.x r3 = (rf.x) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            if (r3 == 0) goto L10
            r2.h(r3)
        L10:
            return r2
        L11:
            r3 = move-exception
            goto L1f
        L13:
            r3 = move-exception
            com.google.protobuf.o8 r4 = r3.f27355d     // Catch: java.lang.Throwable -> L11
            rf.x r4 = (rf.x) r4     // Catch: java.lang.Throwable -> L11
            java.io.IOException r3 = r3.j()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r0 = r4
        L1f:
            if (r0 == 0) goto L24
            r2.h(r0)
        L24:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rf.w.g(com.google.protobuf.d0, com.google.protobuf.t4):rf.w");
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return x.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.O;
    }

    public w h(x xVar) {
        if (xVar == x.getDefaultInstance()) {
            return this;
        }
        if (xVar.hasCoordinatingDesc()) {
            h0 coordinatingDesc = xVar.getCoordinatingDesc();
            h0 h0Var = this.f344846e;
            if (h0Var != null) {
                g0 g0VarNewBuilder = h0.newBuilder(h0Var);
                g0VarNewBuilder.e(coordinatingDesc);
                this.f344846e = g0VarNewBuilder.buildPartial();
            } else {
                this.f344846e = coordinatingDesc;
            }
            onChanged();
        }
        if (this.f344848g == null) {
            if (!xVar.mainClips_.isEmpty()) {
                if (this.f344847f.isEmpty()) {
                    this.f344847f = xVar.mainClips_;
                    this.f344845d &= -2;
                } else {
                    if ((this.f344845d & 1) == 0) {
                        this.f344847f = new ArrayList(this.f344847f);
                        this.f344845d |= 1;
                    }
                    this.f344847f.addAll(xVar.mainClips_);
                }
                onChanged();
            }
        } else if (!xVar.mainClips_.isEmpty()) {
            if (this.f344848g.p()) {
                this.f344848g.f27025a = null;
                this.f344848g = null;
                this.f344847f = xVar.mainClips_;
                this.f344845d &= -2;
                this.f344848g = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f344848g.b(xVar.mainClips_);
            }
        }
        if (xVar.hasBgmClip()) {
            j bgmClip = xVar.getBgmClip();
            j jVar = this.f344849h;
            if (jVar != null) {
                i iVarNewBuilder = j.newBuilder(jVar);
                iVarNewBuilder.e(bgmClip);
                this.f344849h = iVarNewBuilder.buildPartial();
            } else {
                this.f344849h = bgmClip;
            }
            onChanged();
        }
        if (xVar.hasLyricOverlayDesc()) {
            b1 lyricOverlayDesc = xVar.getLyricOverlayDesc();
            b1 b1Var = this.f344850i;
            if (b1Var != null) {
                a1 a1VarNewBuilder = b1.newBuilder(b1Var);
                a1VarNewBuilder.f(lyricOverlayDesc);
                this.f344850i = a1VarNewBuilder.buildPartial();
            } else {
                this.f344850i = lyricOverlayDesc;
            }
            onChanged();
        }
        if (this.f344852n == null) {
            if (!xVar.stickerOverlayDescs_.isEmpty()) {
                if (this.f344851m.isEmpty()) {
                    this.f344851m = xVar.stickerOverlayDescs_;
                    this.f344845d &= -3;
                } else {
                    if ((this.f344845d & 2) == 0) {
                        this.f344851m = new ArrayList(this.f344851m);
                        this.f344845d |= 2;
                    }
                    this.f344851m.addAll(xVar.stickerOverlayDescs_);
                }
                onChanged();
            }
        } else if (!xVar.stickerOverlayDescs_.isEmpty()) {
            if (this.f344852n.p()) {
                this.f344852n.f27025a = null;
                this.f344852n = null;
                this.f344851m = xVar.stickerOverlayDescs_;
                this.f344845d &= -3;
                this.f344852n = l6.alwaysUseFieldBuilders ? e() : null;
            } else {
                this.f344852n.b(xVar.stickerOverlayDescs_);
            }
        }
        if (this.f344854p == null) {
            if (!xVar.textOverlayDescs_.isEmpty()) {
                if (this.f344853o.isEmpty()) {
                    this.f344853o = xVar.textOverlayDescs_;
                    this.f344845d &= -5;
                } else {
                    if ((this.f344845d & 4) == 0) {
                        this.f344853o = new ArrayList(this.f344853o);
                        this.f344845d |= 4;
                    }
                    this.f344853o.addAll(xVar.textOverlayDescs_);
                }
                onChanged();
            }
        } else if (!xVar.textOverlayDescs_.isEmpty()) {
            if (this.f344854p.p()) {
                this.f344854p.f27025a = null;
                this.f344854p = null;
                this.f344853o = xVar.textOverlayDescs_;
                this.f344845d &= -5;
                this.f344854p = l6.alwaysUseFieldBuilders ? f() : null;
            } else {
                this.f344854p.b(xVar.textOverlayDescs_);
            }
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.P;
        j6Var.c(x.class, w.class);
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
        return (w) m66mergeUnknownFields(waVar);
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
        return x.getDefaultInstance();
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
        x xVarBuildPartial = buildPartial();
        if (xVarBuildPartial.isInitialized()) {
            return xVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) xVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        g(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof x) {
            h((x) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof x) {
            h((x) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public w(r5 r5Var, b bVar) {
        super(r5Var);
        this.f344847f = Collections.emptyList();
        this.f344851m = Collections.emptyList();
        this.f344853o = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
            e();
            f();
        }
    }
}
