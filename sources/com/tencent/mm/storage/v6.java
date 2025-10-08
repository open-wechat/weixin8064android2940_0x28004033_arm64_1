package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public final class v6 {

    /* renamed from: a, reason: collision with root package name */
    public final u6 f183840a;

    /* renamed from: b, reason: collision with root package name */
    public final ht4.i0 f183841b;

    public v6(u6 storage, ht4.i0 db6) {
        kotlin.jvm.internal.o.g(storage, "storage");
        kotlin.jvm.internal.o.g(db6, "db");
        this.f183840a = storage;
        this.f183841b = db6;
    }

    public final t6 a(String str) {
        if (str == null || wk5.n0.K(str)) {
            return null;
        }
        lt4.d0 d0VarI = gl.b3.f248429p.i();
        lt4.u uVar = (lt4.u) gl.b3.f248430q.j(str).d(gl.b3.f248431r.i(1));
        uVar.f(gl.b3.f248433t.i(1));
        d0VarI.f300465d = uVar;
        d0VarI.e(gl.b3.f248432s.u());
        d0VarI.c(1, 0);
        return (t6) d0VarI.a().o(this.f183841b, t6.class);
    }

    public final t6 b(String str) {
        if (str == null || wk5.n0.K(str)) {
            return null;
        }
        lt4.d0 d0VarI = gl.b3.f248429p.i();
        d0VarI.f300465d = gl.b3.f248430q.j(str).d(gl.b3.f248431r.i(1));
        d0VarI.e(gl.b3.f248432s.u());
        d0VarI.c(1, 0);
        return (t6) d0VarI.a().o(this.f183841b, t6.class);
    }
}
