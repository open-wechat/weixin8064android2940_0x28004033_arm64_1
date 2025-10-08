package com.tencent.mm.storage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class m extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183614e = {ht4.l0.getCreateSQLs(l.f183587r, "BackupMoveTime")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183615d;

    public m(xu4.a0 a0Var) {
        super(a0Var, l.f183587r, "BackupMoveTime", null);
        this.f183615d = a0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = a0Var.b(Thread.currentThread().getId());
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList("CREATE INDEX IF NOT EXISTS DeviceIdSessionIndex ON BackupMoveTime ( deviceId,sessionName )"));
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            a0Var.i("BackupMoveTime", (String) arrayList.get(i16));
        }
        System.currentTimeMillis();
        a0Var.h(jB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupMoveTimeStorage", "executeInitSQL last time[%d]", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.l0
    public boolean update(long j16, ht4.f0 f0Var) {
        return super.update(j16, (l) f0Var);
    }
}
