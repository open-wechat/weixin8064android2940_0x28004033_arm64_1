package androidx.work.impl;

import android.content.Context;
import c6.b;
import c6.f;
import c6.g0;
import c6.h;
import c6.i0;
import c6.j;
import c6.k0;
import c6.m;
import c6.o;
import c6.q;
import c6.r;
import c6.u;
import c6.x;
import e5.a;
import e5.t;
import i5.d;
import java.util.HashMap;
import u5.v;

/* loaded from: classes11.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f8155s = 0;

    /* renamed from: l, reason: collision with root package name */
    public volatile x f8156l;

    /* renamed from: m, reason: collision with root package name */
    public volatile b f8157m;

    /* renamed from: n, reason: collision with root package name */
    public volatile i0 f8158n;

    /* renamed from: o, reason: collision with root package name */
    public volatile j f8159o;

    /* renamed from: p, reason: collision with root package name */
    public volatile o f8160p;

    /* renamed from: q, reason: collision with root package name */
    public volatile r f8161q;

    /* renamed from: r, reason: collision with root package name */
    public volatile f f8162r;

    @Override // e5.q
    public e5.j d() {
        return new e5.j(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // e5.q
    public i5.f e(a aVar) {
        t tVar = new t(aVar, new v(this, 12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        Context context = aVar.f218571b;
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        return aVar.f218570a.a(new d(context, aVar.f218572c, tVar, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public b i() {
        b bVar;
        if (this.f8157m != null) {
            return this.f8157m;
        }
        synchronized (this) {
            if (this.f8157m == null) {
                this.f8157m = new c6.d(this);
            }
            bVar = this.f8157m;
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public f j() {
        f fVar;
        if (this.f8162r != null) {
            return this.f8162r;
        }
        synchronized (this) {
            if (this.f8162r == null) {
                this.f8162r = new h(this);
            }
            fVar = this.f8162r;
        }
        return fVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public j k() {
        j jVar;
        if (this.f8159o != null) {
            return this.f8159o;
        }
        synchronized (this) {
            if (this.f8159o == null) {
                this.f8159o = new m(this);
            }
            jVar = this.f8159o;
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public o l() {
        o oVar;
        if (this.f8160p != null) {
            return this.f8160p;
        }
        synchronized (this) {
            if (this.f8160p == null) {
                this.f8160p = new q(this);
            }
            oVar = this.f8160p;
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public r m() {
        r rVar;
        if (this.f8161q != null) {
            return this.f8161q;
        }
        synchronized (this) {
            if (this.f8161q == null) {
                this.f8161q = new u(this);
            }
            rVar = this.f8161q;
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public x n() {
        x xVar;
        if (this.f8156l != null) {
            return this.f8156l;
        }
        synchronized (this) {
            if (this.f8156l == null) {
                this.f8156l = new g0(this);
            }
            xVar = this.f8156l;
        }
        return xVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i0 o() {
        i0 i0Var;
        if (this.f8158n != null) {
            return this.f8158n;
        }
        synchronized (this) {
            if (this.f8158n == null) {
                this.f8158n = new k0(this);
            }
            i0Var = this.f8158n;
        }
        return i0Var;
    }
}
