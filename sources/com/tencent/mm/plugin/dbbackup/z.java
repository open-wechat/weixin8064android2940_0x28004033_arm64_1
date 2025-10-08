package com.tencent.mm.plugin.dbbackup;

import com.tencent.wcdb.repair.DBDumpUtil;

/* loaded from: classes10.dex */
public class z implements DBDumpUtil.ExecuteSqlCallback {

    /* renamed from: a */
    public final /* synthetic */ int[] f91539a;

    public z(a0 a0Var, int[] iArr) {
        this.f91539a = iArr;
    }

    @Override // com.tencent.wcdb.repair.DBDumpUtil.ExecuteSqlCallback
    public String preExecute(String str) {
        int[] iArr = this.f91539a;
        iArr[0] = iArr[0] + 1;
        return null;
    }
}
