package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class b2 extends q5 implements r8 {

    /* renamed from: d */
    public int f26500d;

    /* renamed from: e */
    public Object f26501e;

    /* renamed from: f */
    public Object f26502f;

    /* renamed from: g */
    public g7 f26503g;

    /* renamed from: h */
    public t6 f26504h;

    /* renamed from: i */
    public t6 f26505i;

    /* renamed from: m */
    public List f26506m;

    /* renamed from: n */
    public p9 f26507n;

    /* renamed from: o */
    public List f26508o;

    /* renamed from: p */
    public p9 f26509p;

    /* renamed from: q */
    public List f26510q;

    /* renamed from: r */
    public p9 f26511r;

    /* renamed from: s */
    public List f26512s;

    /* renamed from: t */
    public p9 f26513t;

    /* renamed from: u */
    public g2 f26514u;

    /* renamed from: v */
    public t9 f26515v;

    /* renamed from: w */
    public i3 f26516w;

    /* renamed from: x */
    public t9 f26517x;

    /* renamed from: y */
    public Object f26518y;

    public b2(o0 o0Var) {
        super(null);
        this.f26501e = "";
        this.f26502f = "";
        this.f26503g = f7.f26702f;
        this.f26504h = l6.emptyIntList();
        this.f26505i = l6.emptyIntList();
        this.f26506m = Collections.emptyList();
        this.f26508o = Collections.emptyList();
        this.f26510q = Collections.emptyList();
        this.f26512s = Collections.emptyList();
        this.f26518y = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        c2 c2VarBuildPartial = buildPartial();
        if (c2VarBuildPartial.isInitialized()) {
            return c2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) c2VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public c2 buildPartial() {
        c2 c2Var = new c2(this, null);
        int i16 = this.f26500d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        c2Var.f26570e = this.f26501e;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        c2Var.f26571f = this.f26502f;
        if ((this.f26500d & 4) != 0) {
            this.f26503g = this.f26503g.b();
            this.f26500d &= -5;
        }
        c2Var.f26572g = this.f26503g;
        int i18 = this.f26500d;
        if ((i18 & 8) != 0) {
            ((h) this.f26504h).f26761d = false;
            this.f26500d = i18 & (-9);
        }
        c2Var.f26573h = this.f26504h;
        int i19 = this.f26500d;
        if ((i19 & 16) != 0) {
            ((h) this.f26505i).f26761d = false;
            this.f26500d = i19 & (-17);
        }
        c2Var.f26574i = this.f26505i;
        p9 p9Var = this.f26507n;
        if (p9Var == null) {
            if ((this.f26500d & 32) != 0) {
                this.f26506m = Collections.unmodifiableList(this.f26506m);
                this.f26500d &= -33;
            }
            c2Var.f26575m = this.f26506m;
        } else {
            c2Var.f26575m = p9Var.g();
        }
        p9 p9Var2 = this.f26509p;
        if (p9Var2 == null) {
            if ((this.f26500d & 64) != 0) {
                this.f26508o = Collections.unmodifiableList(this.f26508o);
                this.f26500d &= -65;
            }
            c2Var.f26576n = this.f26508o;
        } else {
            c2Var.f26576n = p9Var2.g();
        }
        p9 p9Var3 = this.f26511r;
        if (p9Var3 == null) {
            if ((this.f26500d & 128) != 0) {
                this.f26510q = Collections.unmodifiableList(this.f26510q);
                this.f26500d &= -129;
            }
            c2Var.f26577o = this.f26510q;
        } else {
            c2Var.f26577o = p9Var3.g();
        }
        p9 p9Var4 = this.f26513t;
        if (p9Var4 == null) {
            if ((this.f26500d & 256) != 0) {
                this.f26512s = Collections.unmodifiableList(this.f26512s);
                this.f26500d &= -257;
            }
            c2Var.f26578p = this.f26512s;
        } else {
            c2Var.f26578p = p9Var4.g();
        }
        if ((i16 & 512) != 0) {
            t9 t9Var = this.f26515v;
            if (t9Var == null) {
                c2Var.f26579q = this.f26514u;
            } else {
                c2Var.f26579q = (g2) t9Var.b();
            }
            i17 |= 4;
        }
        if ((i16 & 1024) != 0) {
            t9 t9Var2 = this.f26517x;
            if (t9Var2 == null) {
                c2Var.f26580r = this.f26516w;
            } else {
                c2Var.f26580r = (i3) t9Var2.b();
            }
            i17 |= 8;
        }
        if ((i16 & 2048) != 0) {
            i17 |= 16;
        }
        c2Var.f26581s = this.f26518y;
        c2Var.f26569d = i17;
        onBuilt();
        return c2Var;
    }

    public Object clone() {
        return (b2) m97clone();
    }

    public final p9 d() {
        if (this.f26509p == null) {
            this.f26509p = new p9(this.f26508o, (this.f26500d & 64) != 0, getParentForChildren(), isClean());
            this.f26508o = null;
        }
        return this.f26509p;
    }

    public final p9 e() {
        if (this.f26513t == null) {
            this.f26513t = new p9(this.f26512s, (this.f26500d & 256) != 0, getParentForChildren(), isClean());
            this.f26512s = null;
        }
        return this.f26513t;
    }

    public final p9 f() {
        if (this.f26507n == null) {
            this.f26507n = new p9(this.f26506m, (this.f26500d & 32) != 0, getParentForChildren(), isClean());
            this.f26506m = null;
        }
        return this.f26507n;
    }

    public final p9 g() {
        if (this.f26511r == null) {
            this.f26511r = new p9(this.f26510q, (this.f26500d & 128) != 0, getParentForChildren(), isClean());
            this.f26510q = null;
        }
        return this.f26511r;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return c2.f26567u;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f26998a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.b2 h(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.c2.f26568v     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.a2 r0 = (com.google.protobuf.a2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.c2 r2 = (com.google.protobuf.c2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.i(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.c2 r3 = (com.google.protobuf.c2) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.i(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.b2.h(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.b2");
    }

    public b2 i(c2 c2Var) {
        i3 i3Var;
        i3 i3Var2;
        g2 g2Var;
        g2 g2Var2;
        if (c2Var == c2.f26567u) {
            return this;
        }
        if ((c2Var.f26569d & 1) != 0) {
            this.f26500d |= 1;
            this.f26501e = c2Var.f26570e;
            onChanged();
        }
        if ((c2Var.f26569d & 2) != 0) {
            this.f26500d |= 2;
            this.f26502f = c2Var.f26571f;
            onChanged();
        }
        if (!c2Var.f26572g.isEmpty()) {
            if (this.f26503g.isEmpty()) {
                this.f26503g = c2Var.f26572g;
                this.f26500d &= -5;
            } else {
                if ((this.f26500d & 4) == 0) {
                    this.f26503g = new f7(this.f26503g);
                    this.f26500d |= 4;
                }
                this.f26503g.addAll(c2Var.f26572g);
            }
            onChanged();
        }
        if (!c2Var.f26573h.isEmpty()) {
            if (this.f26504h.isEmpty()) {
                this.f26504h = c2Var.f26573h;
                this.f26500d &= -9;
            } else {
                if ((this.f26500d & 8) == 0) {
                    this.f26504h = l6.mutableCopy(this.f26504h);
                    this.f26500d |= 8;
                }
                ((m6) this.f26504h).addAll(c2Var.f26573h);
            }
            onChanged();
        }
        if (!c2Var.f26574i.isEmpty()) {
            if (this.f26505i.isEmpty()) {
                this.f26505i = c2Var.f26574i;
                this.f26500d &= -17;
            } else {
                if ((this.f26500d & 16) == 0) {
                    this.f26505i = l6.mutableCopy(this.f26505i);
                    this.f26500d |= 16;
                }
                ((m6) this.f26505i).addAll(c2Var.f26574i);
            }
            onChanged();
        }
        if (this.f26507n == null) {
            if (!c2Var.f26575m.isEmpty()) {
                if (this.f26506m.isEmpty()) {
                    this.f26506m = c2Var.f26575m;
                    this.f26500d &= -33;
                } else {
                    if ((this.f26500d & 32) == 0) {
                        this.f26506m = new ArrayList(this.f26506m);
                        this.f26500d |= 32;
                    }
                    this.f26506m.addAll(c2Var.f26575m);
                }
                onChanged();
            }
        } else if (!c2Var.f26575m.isEmpty()) {
            if (this.f26507n.p()) {
                this.f26507n.f27025a = null;
                this.f26507n = null;
                this.f26506m = c2Var.f26575m;
                this.f26500d &= -33;
                this.f26507n = l6.alwaysUseFieldBuilders ? f() : null;
            } else {
                this.f26507n.b(c2Var.f26575m);
            }
        }
        if (this.f26509p == null) {
            if (!c2Var.f26576n.isEmpty()) {
                if (this.f26508o.isEmpty()) {
                    this.f26508o = c2Var.f26576n;
                    this.f26500d &= -65;
                } else {
                    if ((this.f26500d & 64) == 0) {
                        this.f26508o = new ArrayList(this.f26508o);
                        this.f26500d |= 64;
                    }
                    this.f26508o.addAll(c2Var.f26576n);
                }
                onChanged();
            }
        } else if (!c2Var.f26576n.isEmpty()) {
            if (this.f26509p.p()) {
                this.f26509p.f27025a = null;
                this.f26509p = null;
                this.f26508o = c2Var.f26576n;
                this.f26500d &= -65;
                this.f26509p = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f26509p.b(c2Var.f26576n);
            }
        }
        if (this.f26511r == null) {
            if (!c2Var.f26577o.isEmpty()) {
                if (this.f26510q.isEmpty()) {
                    this.f26510q = c2Var.f26577o;
                    this.f26500d &= -129;
                } else {
                    if ((this.f26500d & 128) == 0) {
                        this.f26510q = new ArrayList(this.f26510q);
                        this.f26500d |= 128;
                    }
                    this.f26510q.addAll(c2Var.f26577o);
                }
                onChanged();
            }
        } else if (!c2Var.f26577o.isEmpty()) {
            if (this.f26511r.p()) {
                this.f26511r.f27025a = null;
                this.f26511r = null;
                this.f26510q = c2Var.f26577o;
                this.f26500d &= -129;
                this.f26511r = l6.alwaysUseFieldBuilders ? g() : null;
            } else {
                this.f26511r.b(c2Var.f26577o);
            }
        }
        if (this.f26513t == null) {
            if (!c2Var.f26578p.isEmpty()) {
                if (this.f26512s.isEmpty()) {
                    this.f26512s = c2Var.f26578p;
                    this.f26500d &= -257;
                } else {
                    if ((this.f26500d & 256) == 0) {
                        this.f26512s = new ArrayList(this.f26512s);
                        this.f26500d |= 256;
                    }
                    this.f26512s.addAll(c2Var.f26578p);
                }
                onChanged();
            }
        } else if (!c2Var.f26578p.isEmpty()) {
            if (this.f26513t.p()) {
                this.f26513t.f27025a = null;
                this.f26513t = null;
                this.f26512s = c2Var.f26578p;
                this.f26500d &= -257;
                this.f26513t = l6.alwaysUseFieldBuilders ? e() : null;
            } else {
                this.f26513t.b(c2Var.f26578p);
            }
        }
        if (c2Var.j()) {
            g2 g2VarF = c2Var.f();
            t9 t9Var = this.f26515v;
            if (t9Var == null) {
                if ((this.f26500d & 512) == 0 || (g2Var = this.f26514u) == null || g2Var == (g2Var2 = g2.E)) {
                    this.f26514u = g2VarF;
                } else {
                    e2 builder = g2Var2.toBuilder();
                    builder.l(g2Var);
                    builder.l(g2VarF);
                    this.f26514u = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(g2VarF);
            }
            this.f26500d |= 512;
        }
        if ((c2Var.f26569d & 8) != 0) {
            i3 i3VarH = c2Var.h();
            t9 t9Var2 = this.f26517x;
            if (t9Var2 == null) {
                if ((this.f26500d & 1024) == 0 || (i3Var = this.f26516w) == null || i3Var == (i3Var2 = i3.f26803f)) {
                    this.f26516w = i3VarH;
                } else {
                    e3 builder2 = i3Var2.toBuilder();
                    builder2.f(i3Var);
                    builder2.f(i3VarH);
                    this.f26516w = builder2.buildPartial();
                }
                onChanged();
            } else {
                t9Var2.g(i3VarH);
            }
            this.f26500d |= 1024;
        }
        if ((c2Var.f26569d & 16) != 0) {
            this.f26500d |= 2048;
            this.f26518y = c2Var.f26581s;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f26999b;
        j6Var.c(c2.class, b2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        g2 g2Var;
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26507n;
            if (i16 < (p9Var == null ? this.f26506m.size() : p9Var.l())) {
                p9 p9Var2 = this.f26507n;
                if (!(p9Var2 == null ? (x0) this.f26506m.get(i16) : (x0) p9Var2.m(i16, false)).isInitialized()) {
                    return false;
                }
                i16++;
            } else {
                int i17 = 0;
                while (true) {
                    p9 p9Var3 = this.f26509p;
                    if (i17 < (p9Var3 == null ? this.f26508o.size() : p9Var3.l())) {
                        p9 p9Var4 = this.f26509p;
                        if (!(p9Var4 == null ? (d1) this.f26508o.get(i17) : (d1) p9Var4.m(i17, false)).isInitialized()) {
                            return false;
                        }
                        i17++;
                    } else {
                        int i18 = 0;
                        while (true) {
                            p9 p9Var5 = this.f26511r;
                            if (i18 < (p9Var5 == null ? this.f26510q.size() : p9Var5.l())) {
                                p9 p9Var6 = this.f26511r;
                                if (!(p9Var6 == null ? (z2) this.f26510q.get(i18) : (z2) p9Var6.m(i18, false)).isInitialized()) {
                                    return false;
                                }
                                i18++;
                            } else {
                                int i19 = 0;
                                while (true) {
                                    p9 p9Var7 = this.f26513t;
                                    if (i19 >= (p9Var7 == null ? this.f26512s.size() : p9Var7.l())) {
                                        if ((this.f26500d & 512) != 0) {
                                            t9 t9Var = this.f26515v;
                                            if (t9Var == null) {
                                                g2Var = this.f26514u;
                                                if (g2Var == null) {
                                                    g2Var = g2.E;
                                                }
                                            } else {
                                                g2Var = (g2) t9Var.e();
                                            }
                                            if (!g2Var.isInitialized()) {
                                                return false;
                                            }
                                        }
                                        return true;
                                    }
                                    p9 p9Var8 = this.f26513t;
                                    if (!(p9Var8 == null ? (u1) this.f26512s.get(i19) : (u1) p9Var8.m(i19, false)).isInitialized()) {
                                        return false;
                                    }
                                    i19++;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void maybeForceBuilderInitialization() {
        i3 i3Var;
        g2 g2Var;
        if (l6.alwaysUseFieldBuilders) {
            f();
            d();
            g();
            e();
            t9 t9Var = this.f26515v;
            if (t9Var == null) {
                if (t9Var == null) {
                    g2Var = this.f26514u;
                    if (g2Var == null) {
                        g2Var = g2.E;
                    }
                } else {
                    g2Var = (g2) t9Var.e();
                }
                this.f26515v = new t9(g2Var, getParentForChildren(), isClean());
                this.f26514u = null;
            }
            t9 t9Var2 = this.f26517x;
            if (t9Var2 == null) {
                if (t9Var2 == null) {
                    i3Var = this.f26516w;
                    if (i3Var == null) {
                        i3Var = i3.f26803f;
                    }
                } else {
                    i3Var = (i3) t9Var2.e();
                }
                this.f26517x = new t9(i3Var, getParentForChildren(), isClean());
                this.f26516w = null;
            }
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        h(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        return (b2) m98mergeUnknownFields(waVar);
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
        return c2.f26567u;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        h(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        h(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        c2 c2VarBuildPartial = buildPartial();
        if (c2VarBuildPartial.isInitialized()) {
            return c2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) c2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        h(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof c2) {
            i((c2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof c2) {
            i((c2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public b2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26501e = "";
        this.f26502f = "";
        this.f26503g = f7.f26702f;
        this.f26504h = l6.emptyIntList();
        this.f26505i = l6.emptyIntList();
        this.f26506m = Collections.emptyList();
        this.f26508o = Collections.emptyList();
        this.f26510q = Collections.emptyList();
        this.f26512s = Collections.emptyList();
        this.f26518y = "";
        maybeForceBuilderInitialization();
    }
}
