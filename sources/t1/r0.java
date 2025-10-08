package t1;

import j1.b5;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f360183a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f360184b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f360185c;

    /* renamed from: d, reason: collision with root package name */
    public final k1.i f360186d;

    /* renamed from: e, reason: collision with root package name */
    public i f360187e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f360188f;

    /* renamed from: g, reason: collision with root package name */
    public n0 f360189g;

    public r0(di5.l onChangedExecutor) {
        kotlin.jvm.internal.o.g(onChangedExecutor, "onChangedExecutor");
        this.f360183a = onChangedExecutor;
        this.f360184b = new p0(this);
        this.f360185c = new q0(this);
        this.f360186d = new k1.i(new n0[16], 0);
    }

    public final void a() {
        synchronized (this.f360186d) {
            k1.i iVar = this.f360186d;
            int i16 = iVar.f285542f;
            if (i16 > 0) {
                Object[] objArr = iVar.f285540d;
                int i17 = 0;
                do {
                    k1.e eVar = ((n0) objArr[i17]).f360165b;
                    int length = eVar.f285532c.length;
                    for (int i18 = 0; i18 < length; i18++) {
                        k1.d dVar = eVar.f285532c[i18];
                        if (dVar != null) {
                            dVar.clear();
                        }
                        eVar.f285530a[i18] = i18;
                        eVar.f285531b[i18] = null;
                    }
                    eVar.f285533d = 0;
                    i17++;
                } while (i17 < i16);
            }
        }
    }

    public final void b(Object scope, di5.l onValueChangedForScope, di5.a block) {
        int i16;
        n0 n0Var;
        boolean z16;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(onValueChangedForScope, "onValueChangedForScope");
        kotlin.jvm.internal.o.g(block, "block");
        n0 n0Var2 = this.f360189g;
        boolean z17 = this.f360188f;
        synchronized (this.f360186d) {
            try {
                k1.i iVar = this.f360186d;
                int i17 = iVar.f285542f;
                if (i17 > 0) {
                    Object[] objArr = iVar.f285540d;
                    i16 = 0;
                    do {
                        if (((n0) objArr[i16]).f360164a == onValueChangedForScope) {
                            break;
                        } else {
                            i16++;
                        }
                    } while (i16 < i17);
                    i16 = -1;
                } else {
                    i16 = -1;
                }
                if (i16 == -1) {
                    n0Var = new n0(onValueChangedForScope);
                    iVar.b(n0Var);
                } else {
                    n0Var = (n0) iVar.f285540d[i16];
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        Object obj = n0Var.f360167d;
        n0Var.f360167d = scope;
        this.f360189g = n0Var;
        this.f360188f = false;
        synchronized (this.f360186d) {
            try {
                k1.e eVar = n0Var.f360165b;
                int i18 = eVar.f285533d;
                int i19 = 0;
                int i26 = 0;
                while (i19 < i18) {
                    int i27 = eVar.f285530a[i19];
                    k1.d dVar = eVar.f285532c[i27];
                    kotlin.jvm.internal.o.d(dVar);
                    int i28 = dVar.f285528d;
                    int i29 = i18;
                    int i36 = 0;
                    int i37 = 0;
                    while (i37 < i28) {
                        int i38 = i28;
                        Object[] objArr2 = dVar.f285529e;
                        boolean z18 = z17;
                        Object obj2 = objArr2[i37];
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                        }
                        if (!(obj2 == scope)) {
                            if (i36 != i37) {
                                objArr2[i36] = obj2;
                            }
                            i36++;
                        }
                        i37++;
                        i28 = i38;
                        z17 = z18;
                    }
                    boolean z19 = z17;
                    int i39 = dVar.f285528d;
                    for (int i46 = i36; i46 < i39; i46++) {
                        dVar.f285529e[i46] = null;
                    }
                    dVar.f285528d = i36;
                    if (i36 > 0) {
                        if (i26 != i19) {
                            int[] iArr = eVar.f285530a;
                            int i47 = iArr[i26];
                            iArr[i26] = i27;
                            iArr[i19] = i47;
                        }
                        i26++;
                    }
                    i19++;
                    i18 = i29;
                    z17 = z19;
                }
                z16 = z17;
                int i48 = eVar.f285533d;
                for (int i49 = i26; i49 < i48; i49++) {
                    eVar.f285531b[eVar.f285530a[i49]] = null;
                }
                eVar.f285533d = i26;
            } catch (Throwable th7) {
                throw th7;
            }
        }
        m.f360158e.a(this.f360185c, null, block);
        this.f360189g = n0Var2;
        n0Var.f360167d = obj;
        this.f360188f = z16;
    }

    public final void c() {
        di5.p observer = this.f360184b;
        kotlin.jvm.internal.o.g(observer, "observer");
        b5 b5Var = z.f360213a;
        z.f(v.f360202d);
        synchronized (z.f360214b) {
            ((ArrayList) z.f360218f).add(observer);
        }
        this.f360187e = new k(observer);
    }
}
