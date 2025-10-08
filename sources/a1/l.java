package a1;

/* loaded from: classes12.dex */
public final class l implements p2.d, o2.f {

    /* renamed from: d, reason: collision with root package name */
    public final f1 f256d;

    /* renamed from: e, reason: collision with root package name */
    public final j f257e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f258f;

    /* renamed from: g, reason: collision with root package name */
    public final i3.s f259g;

    public l(f1 state, j beyondBoundsInfo, boolean z16, i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(beyondBoundsInfo, "beyondBoundsInfo");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        this.f256d = state;
        this.f257e = beyondBoundsInfo;
        this.f258f = z16;
        this.f259g = layoutDirection;
    }

    public static final boolean b(i iVar, l lVar) {
        return iVar.f213b < lVar.f256d.f().a() - 1;
    }

    public final boolean a(i iVar, int i16) {
        if (!(i16 == 1)) {
            if (i16 == 2) {
                return b(iVar, this);
            }
            boolean z16 = i16 == 5;
            boolean z17 = this.f258f;
            if (!z16) {
                if (!(i16 == 6)) {
                    boolean z18 = i16 == 3;
                    i3.s sVar = this.f259g;
                    if (z18) {
                        int iOrdinal = sVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new oh5.j();
                            }
                            if (!z17) {
                                return b(iVar, this);
                            }
                            if (iVar.f212a <= 0) {
                                return false;
                            }
                        } else {
                            if (z17) {
                                return b(iVar, this);
                            }
                            if (iVar.f212a <= 0) {
                                return false;
                            }
                        }
                    } else {
                        if (!(i16 == 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int iOrdinal2 = sVar.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new oh5.j();
                            }
                            if (z17) {
                                return b(iVar, this);
                            }
                            if (iVar.f212a <= 0) {
                                return false;
                            }
                        } else {
                            if (!z17) {
                                return b(iVar, this);
                            }
                            if (iVar.f212a <= 0) {
                                return false;
                            }
                        }
                    }
                } else {
                    if (!z17) {
                        return b(iVar, this);
                    }
                    if (iVar.f212a <= 0) {
                        return false;
                    }
                }
            } else {
                if (z17) {
                    return b(iVar, this);
                }
                if (iVar.f212a <= 0) {
                    return false;
                }
            }
        } else if (iVar.f212a <= 0) {
            return false;
        }
        return true;
    }

    @Override // p2.d
    public p2.f getKey() {
        return o2.h.f315982a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
