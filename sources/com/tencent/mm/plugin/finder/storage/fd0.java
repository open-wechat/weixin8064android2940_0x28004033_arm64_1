package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class fd0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f119661e = {ht4.l0.getCreateSQLs(ed0.E, "FinderVideoState")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f119662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd0(ht4.i0 db6) {
        super(db6, ed0.E, "FinderVideoState", gl.y4.f253764s);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = ed0.E;
        this.f119662d = db6;
    }

    public final void x0(long j16) {
        if (j16 == 0) {
            return;
        }
        lt4.i0 i0Var = gl.y4.f253760o;
        lt4.h0 h0VarI = gl.y4.f253763r.i(Long.valueOf(j16));
        lt4.i0 i0Var2 = gl.y4.f253760o;
        i0Var2.getClass();
        if (i0Var2 instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var2.c();
        String strC = h0VarI.c();
        String[] strArrE = h0VarI.e();
        kotlin.jvm.internal.o.g(table, "table");
        ht4.i0 i0Var3 = this.f119662d;
        if (i0Var3 != null) {
            i0Var3.delete(table, strC, strArrE);
        }
    }
}
