package com.tencent.mm.storage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class j2 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183519e = {ht4.l0.getCreateSQLs(i2.f183479z, "CleanDeleteItem")};

    /* renamed from: f, reason: collision with root package name */
    public static j2 f183520f;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183521d;

    public j2(xu4.a0 a0Var) {
        super(a0Var, i2.f183479z, "CleanDeleteItem", null);
        this.f183521d = a0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = a0Var.b(Thread.currentThread().getId());
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList("CREATE INDEX IF NOT EXISTS ID ON CleanDeleteItem ( id )"));
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            a0Var.i("CleanDeleteItem", (String) arrayList.get(i16));
        }
        System.currentTimeMillis();
        a0Var.h(jB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanDeleteItemStorage", "executeInitSQL last time[%d]", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static j2 x0() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (f183520f == null) {
            f183520f = new j2(rg0.j1.u().f345459f);
        }
        return f183520f;
    }

    @Override // ht4.l0
    public boolean update(long j16, ht4.f0 f0Var) {
        return super.update(j16, (gl.z1) f0Var);
    }
}
