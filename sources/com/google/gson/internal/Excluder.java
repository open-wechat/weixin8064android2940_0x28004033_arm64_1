package com.google.gson.internal;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class Excluder implements com.google.gson.s, Cloneable {

    /* renamed from: i, reason: collision with root package name */
    public static final Excluder f26314i = new Excluder();

    /* renamed from: d, reason: collision with root package name */
    public final double f26315d = -1.0d;

    /* renamed from: e, reason: collision with root package name */
    public final int f26316e = 136;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f26317f = true;

    /* renamed from: g, reason: collision with root package name */
    public final List f26318g = Collections.emptyList();

    /* renamed from: h, reason: collision with root package name */
    public final List f26319h = Collections.emptyList();

    @Override // com.google.gson.s
    public com.google.gson.r a(final com.google.gson.i iVar, final ya.a aVar) {
        final boolean z16;
        final boolean z17;
        Class cls = aVar.f433343a;
        boolean zB = b(cls);
        if (zB) {
            z16 = true;
        } else {
            c(cls, true);
            z16 = false;
        }
        if (zB) {
            z17 = true;
        } else {
            c(cls, false);
            z17 = false;
        }
        if (z16 || z17) {
            return new com.google.gson.r() { // from class: com.google.gson.internal.Excluder.1

                /* renamed from: a, reason: collision with root package name */
                public com.google.gson.r f26320a;

                @Override // com.google.gson.r
                public Object b(za.b bVar) throws IOException {
                    if (z17) {
                        bVar.P();
                        return null;
                    }
                    com.google.gson.r rVarE = this.f26320a;
                    if (rVarE == null) {
                        rVarE = iVar.e(Excluder.this, aVar);
                        this.f26320a = rVarE;
                    }
                    return rVarE.b(bVar);
                }

                @Override // com.google.gson.r
                public void c(za.d dVar, Object obj) throws IOException {
                    if (z16) {
                        dVar.q();
                        return;
                    }
                    com.google.gson.r rVarE = this.f26320a;
                    if (rVarE == null) {
                        rVarE = iVar.e(Excluder.this, aVar);
                        this.f26320a = rVarE;
                    }
                    rVarE.c(dVar, obj);
                }
            };
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.Class r5) {
        /*
            r4 = this;
            double r0 = r4.f26315d
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto L20
            java.lang.Class<va.c> r0 = va.c.class
            java.lang.annotation.Annotation r0 = r5.getAnnotation(r0)
            va.c r0 = (va.c) r0
            java.lang.Class<va.d> r2 = va.d.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)
            va.d r2 = (va.d) r2
            boolean r0 = r4.d(r0, r2)
            if (r0 != 0) goto L20
            return r1
        L20:
            boolean r0 = r4.f26317f
            r2 = 0
            if (r0 != 0) goto L3e
            boolean r0 = r5.isMemberClass()
            if (r0 == 0) goto L3a
            int r0 = r5.getModifiers()
            r0 = r0 & 8
            if (r0 == 0) goto L35
            r0 = r1
            goto L36
        L35:
            r0 = r2
        L36:
            if (r0 != 0) goto L3a
            r0 = r1
            goto L3b
        L3a:
            r0 = r2
        L3b:
            if (r0 == 0) goto L3e
            return r1
        L3e:
            java.lang.Class<java.lang.Enum> r0 = java.lang.Enum.class
            boolean r0 = r0.isAssignableFrom(r5)
            if (r0 != 0) goto L54
            boolean r0 = r5.isAnonymousClass()
            if (r0 != 0) goto L52
            boolean r5 = r5.isLocalClass()
            if (r5 == 0) goto L54
        L52:
            r5 = r1
            goto L55
        L54:
            r5 = r2
        L55:
            if (r5 == 0) goto L58
            return r1
        L58:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.Excluder.b(java.lang.Class):boolean");
    }

    public final boolean c(Class cls, boolean z16) {
        Iterator it = (z16 ? this.f26318g : this.f26319h).iterator();
        if (!it.hasNext()) {
            return false;
        }
        s.e.a(it.next());
        throw null;
    }

    public Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e16) {
            throw new AssertionError(e16);
        }
    }

    public final boolean d(va.c cVar, va.d dVar) {
        double d16 = this.f26315d;
        if (cVar == null || cVar.value() <= d16) {
            return dVar == null || (dVar.value() > d16 ? 1 : (dVar.value() == d16 ? 0 : -1)) > 0;
        }
        return false;
    }
}
