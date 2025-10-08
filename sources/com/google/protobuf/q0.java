package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class q0 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f27036d;

    /* renamed from: e, reason: collision with root package name */
    public Object f27037e;

    /* renamed from: f, reason: collision with root package name */
    public List f27038f;

    /* renamed from: g, reason: collision with root package name */
    public p9 f27039g;

    /* renamed from: h, reason: collision with root package name */
    public List f27040h;

    /* renamed from: i, reason: collision with root package name */
    public p9 f27041i;

    /* renamed from: m, reason: collision with root package name */
    public List f27042m;

    /* renamed from: n, reason: collision with root package name */
    public p9 f27043n;

    /* renamed from: o, reason: collision with root package name */
    public List f27044o;

    /* renamed from: p, reason: collision with root package name */
    public p9 f27045p;

    /* renamed from: q, reason: collision with root package name */
    public List f27046q;

    /* renamed from: r, reason: collision with root package name */
    public p9 f27047r;

    /* renamed from: s, reason: collision with root package name */
    public List f27048s;

    /* renamed from: t, reason: collision with root package name */
    public p9 f27049t;

    /* renamed from: u, reason: collision with root package name */
    public j2 f27050u;

    /* renamed from: v, reason: collision with root package name */
    public t9 f27051v;

    /* renamed from: w, reason: collision with root package name */
    public List f27052w;

    /* renamed from: x, reason: collision with root package name */
    public p9 f27053x;

    /* renamed from: y, reason: collision with root package name */
    public g7 f27054y;

    public q0(o0 o0Var) {
        super(null);
        this.f27037e = "";
        this.f27038f = Collections.emptyList();
        this.f27040h = Collections.emptyList();
        this.f27042m = Collections.emptyList();
        this.f27044o = Collections.emptyList();
        this.f27046q = Collections.emptyList();
        this.f27048s = Collections.emptyList();
        this.f27052w = Collections.emptyList();
        this.f27054y = f7.f26702f;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        x0 x0VarBuildPartial = buildPartial();
        if (x0VarBuildPartial.isInitialized()) {
            return x0VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) x0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public x0 buildPartial() {
        x0 x0Var = new x0(this, null);
        int i16 = this.f27036d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        x0Var.f27272e = this.f27037e;
        p9 p9Var = this.f27039g;
        if (p9Var == null) {
            if ((this.f27036d & 2) != 0) {
                this.f27038f = Collections.unmodifiableList(this.f27038f);
                this.f27036d &= -3;
            }
            x0Var.f27273f = this.f27038f;
        } else {
            x0Var.f27273f = p9Var.g();
        }
        p9 p9Var2 = this.f27041i;
        if (p9Var2 == null) {
            if ((this.f27036d & 4) != 0) {
                this.f27040h = Collections.unmodifiableList(this.f27040h);
                this.f27036d &= -5;
            }
            x0Var.f27274g = this.f27040h;
        } else {
            x0Var.f27274g = p9Var2.g();
        }
        p9 p9Var3 = this.f27043n;
        if (p9Var3 == null) {
            if ((this.f27036d & 8) != 0) {
                this.f27042m = Collections.unmodifiableList(this.f27042m);
                this.f27036d &= -9;
            }
            x0Var.f27275h = this.f27042m;
        } else {
            x0Var.f27275h = p9Var3.g();
        }
        p9 p9Var4 = this.f27045p;
        if (p9Var4 == null) {
            if ((this.f27036d & 16) != 0) {
                this.f27044o = Collections.unmodifiableList(this.f27044o);
                this.f27036d &= -17;
            }
            x0Var.f27276i = this.f27044o;
        } else {
            x0Var.f27276i = p9Var4.g();
        }
        p9 p9Var5 = this.f27047r;
        if (p9Var5 == null) {
            if ((this.f27036d & 32) != 0) {
                this.f27046q = Collections.unmodifiableList(this.f27046q);
                this.f27036d &= -33;
            }
            x0Var.f27277m = this.f27046q;
        } else {
            x0Var.f27277m = p9Var5.g();
        }
        p9 p9Var6 = this.f27049t;
        if (p9Var6 == null) {
            if ((this.f27036d & 64) != 0) {
                this.f27048s = Collections.unmodifiableList(this.f27048s);
                this.f27036d &= -65;
            }
            x0Var.f27278n = this.f27048s;
        } else {
            x0Var.f27278n = p9Var6.g();
        }
        if ((i16 & 128) != 0) {
            t9 t9Var = this.f27051v;
            if (t9Var == null) {
                x0Var.f27279o = this.f27050u;
            } else {
                x0Var.f27279o = (j2) t9Var.b();
            }
            i17 |= 2;
        }
        p9 p9Var7 = this.f27053x;
        if (p9Var7 == null) {
            if ((this.f27036d & 256) != 0) {
                this.f27052w = Collections.unmodifiableList(this.f27052w);
                this.f27036d &= -257;
            }
            x0Var.f27280p = this.f27052w;
        } else {
            x0Var.f27280p = p9Var7.g();
        }
        if ((this.f27036d & 512) != 0) {
            this.f27054y = this.f27054y.b();
            this.f27036d &= -513;
        }
        x0Var.f27281q = this.f27054y;
        x0Var.f27271d = i17;
        onBuilt();
        return x0Var;
    }

    public Object clone() {
        return (q0) m65clone();
    }

    public final p9 d() {
        if (this.f27045p == null) {
            this.f27045p = new p9(this.f27044o, (this.f27036d & 16) != 0, getParentForChildren(), isClean());
            this.f27044o = null;
        }
        return this.f27045p;
    }

    public final p9 e() {
        if (this.f27041i == null) {
            this.f27041i = new p9(this.f27040h, (this.f27036d & 4) != 0, getParentForChildren(), isClean());
            this.f27040h = null;
        }
        return this.f27041i;
    }

    public final p9 f() {
        if (this.f27047r == null) {
            this.f27047r = new p9(this.f27046q, (this.f27036d & 32) != 0, getParentForChildren(), isClean());
            this.f27046q = null;
        }
        return this.f27047r;
    }

    public final p9 g() {
        if (this.f27039g == null) {
            this.f27039g = new p9(this.f27038f, (this.f27036d & 2) != 0, getParentForChildren(), isClean());
            this.f27038f = null;
        }
        return this.f27039g;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return x0.f27269s;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27000c;
    }

    public final p9 h() {
        if (this.f27043n == null) {
            this.f27043n = new p9(this.f27042m, (this.f27036d & 8) != 0, getParentForChildren(), isClean());
            this.f27042m = null;
        }
        return this.f27043n;
    }

    public final p9 i() {
        if (this.f27049t == null) {
            this.f27049t = new p9(this.f27048s, (this.f27036d & 64) != 0, getParentForChildren(), isClean());
            this.f27048s = null;
        }
        return this.f27049t;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27001d;
        j6Var.c(x0.class, q0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        j2 j2Var;
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f27039g;
            if (i16 < (p9Var == null ? this.f27038f.size() : p9Var.l())) {
                p9 p9Var2 = this.f27039g;
                if (!(p9Var2 == null ? (u1) this.f27038f.get(i16) : (u1) p9Var2.m(i16, false)).isInitialized()) {
                    return false;
                }
                i16++;
            } else {
                int i17 = 0;
                while (true) {
                    p9 p9Var3 = this.f27041i;
                    if (i17 < (p9Var3 == null ? this.f27040h.size() : p9Var3.l())) {
                        p9 p9Var4 = this.f27041i;
                        if (!(p9Var4 == null ? (u1) this.f27040h.get(i17) : (u1) p9Var4.m(i17, false)).isInitialized()) {
                            return false;
                        }
                        i17++;
                    } else {
                        int i18 = 0;
                        while (true) {
                            p9 p9Var5 = this.f27043n;
                            if (i18 < (p9Var5 == null ? this.f27042m.size() : p9Var5.l())) {
                                p9 p9Var6 = this.f27043n;
                                if (!(p9Var6 == null ? (x0) this.f27042m.get(i18) : (x0) p9Var6.m(i18, false)).isInitialized()) {
                                    return false;
                                }
                                i18++;
                            } else {
                                int i19 = 0;
                                while (true) {
                                    p9 p9Var7 = this.f27045p;
                                    if (i19 < (p9Var7 == null ? this.f27044o.size() : p9Var7.l())) {
                                        p9 p9Var8 = this.f27045p;
                                        if (!(p9Var8 == null ? (d1) this.f27044o.get(i19) : (d1) p9Var8.m(i19, false)).isInitialized()) {
                                            return false;
                                        }
                                        i19++;
                                    } else {
                                        int i26 = 0;
                                        while (true) {
                                            p9 p9Var9 = this.f27047r;
                                            if (i26 < (p9Var9 == null ? this.f27046q.size() : p9Var9.l())) {
                                                p9 p9Var10 = this.f27047r;
                                                if (!(p9Var10 == null ? (t0) this.f27046q.get(i26) : (t0) p9Var10.m(i26, false)).isInitialized()) {
                                                    return false;
                                                }
                                                i26++;
                                            } else {
                                                int i27 = 0;
                                                while (true) {
                                                    p9 p9Var11 = this.f27049t;
                                                    if (i27 >= (p9Var11 == null ? this.f27048s.size() : p9Var11.l())) {
                                                        if ((this.f27036d & 128) != 0) {
                                                            t9 t9Var = this.f27051v;
                                                            if (t9Var == null) {
                                                                j2Var = this.f27050u;
                                                                if (j2Var == null) {
                                                                    j2Var = j2.f26839o;
                                                                }
                                                            } else {
                                                                j2Var = (j2) t9Var.e();
                                                            }
                                                            if (!j2Var.isInitialized()) {
                                                                return false;
                                                            }
                                                        }
                                                        return true;
                                                    }
                                                    p9 p9Var12 = this.f27049t;
                                                    if (!(p9Var12 == null ? (t2) this.f27048s.get(i27) : (t2) p9Var12.m(i27, false)).isInitialized()) {
                                                        return false;
                                                    }
                                                    i27++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final p9 j() {
        if (this.f27053x == null) {
            this.f27053x = new p9(this.f27052w, (this.f27036d & 256) != 0, getParentForChildren(), isClean());
            this.f27052w = null;
        }
        return this.f27053x;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.q0 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.x0.f27270t     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.p0 r0 = (com.google.protobuf.p0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.x0 r2 = (com.google.protobuf.x0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.x0 r3 = (com.google.protobuf.x0) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.l(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.q0.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.q0");
    }

    public q0 l(x0 x0Var) {
        j2 j2Var;
        j2 j2Var2;
        if (x0Var == x0.f27269s) {
            return this;
        }
        if ((x0Var.f27271d & 1) != 0) {
            this.f27036d |= 1;
            this.f27037e = x0Var.f27272e;
            onChanged();
        }
        if (this.f27039g == null) {
            if (!x0Var.f27273f.isEmpty()) {
                if (this.f27038f.isEmpty()) {
                    this.f27038f = x0Var.f27273f;
                    this.f27036d &= -3;
                } else {
                    if ((this.f27036d & 2) == 0) {
                        this.f27038f = new ArrayList(this.f27038f);
                        this.f27036d |= 2;
                    }
                    this.f27038f.addAll(x0Var.f27273f);
                }
                onChanged();
            }
        } else if (!x0Var.f27273f.isEmpty()) {
            if (this.f27039g.p()) {
                this.f27039g.f27025a = null;
                this.f27039g = null;
                this.f27038f = x0Var.f27273f;
                this.f27036d &= -3;
                this.f27039g = l6.alwaysUseFieldBuilders ? g() : null;
            } else {
                this.f27039g.b(x0Var.f27273f);
            }
        }
        if (this.f27041i == null) {
            if (!x0Var.f27274g.isEmpty()) {
                if (this.f27040h.isEmpty()) {
                    this.f27040h = x0Var.f27274g;
                    this.f27036d &= -5;
                } else {
                    if ((this.f27036d & 4) == 0) {
                        this.f27040h = new ArrayList(this.f27040h);
                        this.f27036d |= 4;
                    }
                    this.f27040h.addAll(x0Var.f27274g);
                }
                onChanged();
            }
        } else if (!x0Var.f27274g.isEmpty()) {
            if (this.f27041i.p()) {
                this.f27041i.f27025a = null;
                this.f27041i = null;
                this.f27040h = x0Var.f27274g;
                this.f27036d &= -5;
                this.f27041i = l6.alwaysUseFieldBuilders ? e() : null;
            } else {
                this.f27041i.b(x0Var.f27274g);
            }
        }
        if (this.f27043n == null) {
            if (!x0Var.f27275h.isEmpty()) {
                if (this.f27042m.isEmpty()) {
                    this.f27042m = x0Var.f27275h;
                    this.f27036d &= -9;
                } else {
                    if ((this.f27036d & 8) == 0) {
                        this.f27042m = new ArrayList(this.f27042m);
                        this.f27036d |= 8;
                    }
                    this.f27042m.addAll(x0Var.f27275h);
                }
                onChanged();
            }
        } else if (!x0Var.f27275h.isEmpty()) {
            if (this.f27043n.p()) {
                this.f27043n.f27025a = null;
                this.f27043n = null;
                this.f27042m = x0Var.f27275h;
                this.f27036d &= -9;
                this.f27043n = l6.alwaysUseFieldBuilders ? h() : null;
            } else {
                this.f27043n.b(x0Var.f27275h);
            }
        }
        if (this.f27045p == null) {
            if (!x0Var.f27276i.isEmpty()) {
                if (this.f27044o.isEmpty()) {
                    this.f27044o = x0Var.f27276i;
                    this.f27036d &= -17;
                } else {
                    if ((this.f27036d & 16) == 0) {
                        this.f27044o = new ArrayList(this.f27044o);
                        this.f27036d |= 16;
                    }
                    this.f27044o.addAll(x0Var.f27276i);
                }
                onChanged();
            }
        } else if (!x0Var.f27276i.isEmpty()) {
            if (this.f27045p.p()) {
                this.f27045p.f27025a = null;
                this.f27045p = null;
                this.f27044o = x0Var.f27276i;
                this.f27036d &= -17;
                this.f27045p = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f27045p.b(x0Var.f27276i);
            }
        }
        if (this.f27047r == null) {
            if (!x0Var.f27277m.isEmpty()) {
                if (this.f27046q.isEmpty()) {
                    this.f27046q = x0Var.f27277m;
                    this.f27036d &= -33;
                } else {
                    if ((this.f27036d & 32) == 0) {
                        this.f27046q = new ArrayList(this.f27046q);
                        this.f27036d |= 32;
                    }
                    this.f27046q.addAll(x0Var.f27277m);
                }
                onChanged();
            }
        } else if (!x0Var.f27277m.isEmpty()) {
            if (this.f27047r.p()) {
                this.f27047r.f27025a = null;
                this.f27047r = null;
                this.f27046q = x0Var.f27277m;
                this.f27036d &= -33;
                this.f27047r = l6.alwaysUseFieldBuilders ? f() : null;
            } else {
                this.f27047r.b(x0Var.f27277m);
            }
        }
        if (this.f27049t == null) {
            if (!x0Var.f27278n.isEmpty()) {
                if (this.f27048s.isEmpty()) {
                    this.f27048s = x0Var.f27278n;
                    this.f27036d &= -65;
                } else {
                    if ((this.f27036d & 64) == 0) {
                        this.f27048s = new ArrayList(this.f27048s);
                        this.f27036d |= 64;
                    }
                    this.f27048s.addAll(x0Var.f27278n);
                }
                onChanged();
            }
        } else if (!x0Var.f27278n.isEmpty()) {
            if (this.f27049t.p()) {
                this.f27049t.f27025a = null;
                this.f27049t = null;
                this.f27048s = x0Var.f27278n;
                this.f27036d &= -65;
                this.f27049t = l6.alwaysUseFieldBuilders ? i() : null;
            } else {
                this.f27049t.b(x0Var.f27278n);
            }
        }
        if (x0Var.h()) {
            j2 j2VarG = x0Var.g();
            t9 t9Var = this.f27051v;
            if (t9Var == null) {
                if ((this.f27036d & 128) == 0 || (j2Var = this.f27050u) == null || j2Var == (j2Var2 = j2.f26839o)) {
                    this.f27050u = j2VarG;
                } else {
                    i2 builder = j2Var2.toBuilder();
                    builder.l(j2Var);
                    builder.l(j2VarG);
                    this.f27050u = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(j2VarG);
            }
            this.f27036d |= 128;
        }
        if (this.f27053x == null) {
            if (!x0Var.f27280p.isEmpty()) {
                if (this.f27052w.isEmpty()) {
                    this.f27052w = x0Var.f27280p;
                    this.f27036d &= -257;
                } else {
                    if ((this.f27036d & 256) == 0) {
                        this.f27052w = new ArrayList(this.f27052w);
                        this.f27036d |= 256;
                    }
                    this.f27052w.addAll(x0Var.f27280p);
                }
                onChanged();
            }
        } else if (!x0Var.f27280p.isEmpty()) {
            if (this.f27053x.p()) {
                this.f27053x.f27025a = null;
                this.f27053x = null;
                this.f27052w = x0Var.f27280p;
                this.f27036d &= -257;
                this.f27053x = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f27053x.b(x0Var.f27280p);
            }
        }
        if (!x0Var.f27281q.isEmpty()) {
            if (this.f27054y.isEmpty()) {
                this.f27054y = x0Var.f27281q;
                this.f27036d &= -513;
            } else {
                if ((this.f27036d & 512) == 0) {
                    this.f27054y = new f7(this.f27054y);
                    this.f27036d |= 512;
                }
                this.f27054y.addAll(x0Var.f27281q);
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    public final void maybeForceBuilderInitialization() {
        j2 j2Var;
        if (l6.alwaysUseFieldBuilders) {
            g();
            e();
            h();
            d();
            f();
            i();
            t9 t9Var = this.f27051v;
            if (t9Var == null) {
                if (t9Var == null) {
                    j2Var = this.f27050u;
                    if (j2Var == null) {
                        j2Var = j2.f26839o;
                    }
                } else {
                    j2Var = (j2) t9Var.e();
                }
                this.f27051v = new t9(j2Var, getParentForChildren(), isClean());
                this.f27050u = null;
            }
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m66mergeUnknownFields(wa waVar) {
        return (q0) m66mergeUnknownFields(waVar);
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
        return x0.f27269s;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        x0 x0VarBuildPartial = buildPartial();
        if (x0VarBuildPartial.isInitialized()) {
            return x0VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) x0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof x0) {
            l((x0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof x0) {
            l((x0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public q0(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27037e = "";
        this.f27038f = Collections.emptyList();
        this.f27040h = Collections.emptyList();
        this.f27042m = Collections.emptyList();
        this.f27044o = Collections.emptyList();
        this.f27046q = Collections.emptyList();
        this.f27048s = Collections.emptyList();
        this.f27052w = Collections.emptyList();
        this.f27054y = f7.f26702f;
        maybeForceBuilderInitialization();
    }
}
