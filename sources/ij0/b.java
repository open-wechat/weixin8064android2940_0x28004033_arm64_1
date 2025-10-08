package ij0;

import jj0.j;
import pj0.o;

/* loaded from: classes15.dex */
public final class b implements e {

    /* renamed from: a */
    public final com.tencent.mm.loader.cache.memory.e f270437a;

    /* renamed from: b */
    public final hj0.d f270438b;

    /* renamed from: c */
    public final jj0.g f270439c;

    /* renamed from: d */
    public final jj0.i f270440d;

    /* renamed from: e */
    public final oj0.h f270441e;

    /* renamed from: f */
    public final nj0.a f270442f;

    /* renamed from: g */
    public final i f270443g;

    /* renamed from: h */
    public final oj0.f f270444h;

    /* renamed from: i */
    public final oj0.b f270445i;

    /* renamed from: j */
    public final j f270446j;

    /* renamed from: k */
    public final o f270447k;

    public b(c cVar) {
        this.f270437a = cVar.f270449b;
        hj0.d dVar = cVar.f270450c;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("builder_diskCache");
            throw null;
        }
        this.f270438b = dVar;
        jj0.g gVar = cVar.f270451d;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("builder_dataFetcher");
            throw null;
        }
        this.f270439c = gVar;
        jj0.i iVar = cVar.f270453f;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("imageProducer");
            throw null;
        }
        this.f270440d = iVar;
        this.f270441e = cVar.f270452e;
        this.f270442f = cVar.f270454g;
        this.f270443g = cVar.f270448a;
        this.f270444h = cVar.f270457j;
        this.f270445i = cVar.f270456i;
        this.f270446j = cVar.f270455h;
        cVar.getClass();
        this.f270447k = null;
    }

    @Override // ij0.e
    public oj0.b a() {
        return this.f270445i;
    }

    @Override // ij0.e
    public hj0.d b() {
        return this.f270438b;
    }

    @Override // ij0.e
    public jj0.a c() {
        return null;
    }

    @Override // ij0.e
    public nj0.a d() {
        return this.f270442f;
    }

    @Override // ij0.e
    public i e() {
        return this.f270443g;
    }

    @Override // ij0.e
    public j f() {
        return this.f270446j;
    }

    @Override // ij0.e
    public oj0.h g() {
        return this.f270441e;
    }

    @Override // ij0.e
    public o h() {
        return this.f270447k;
    }

    @Override // ij0.e
    public jj0.g i() {
        return this.f270439c;
    }

    @Override // ij0.e
    public jj0.h j() {
        return null;
    }

    @Override // ij0.e
    public jj0.i k() {
        return this.f270440d;
    }

    @Override // ij0.e
    public com.tencent.mm.loader.cache.memory.e l() {
        return this.f270437a;
    }

    @Override // ij0.e
    public oj0.f m() {
        return this.f270444h;
    }
}
