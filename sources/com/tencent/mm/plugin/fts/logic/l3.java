package com.tencent.mm.plugin.fts.logic;

import com.tencent.wcdb.database.SQLiteDatabaseCorruptException;

/* loaded from: classes9.dex */
public class l3 extends fs2.c {
    public l3(s3 s3Var, k3 k3Var) {
    }

    @Override // fs2.c
    public boolean i() {
        throw new SQLiteDatabaseCorruptException("For Test");
    }
}
