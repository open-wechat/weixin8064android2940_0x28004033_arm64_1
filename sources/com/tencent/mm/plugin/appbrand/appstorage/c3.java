package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public class c3 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f71750a;

    public c3(i3 i3Var) {
        this.f71750a = i3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        Long l16;
        Long lValueOf;
        zc1.e0 e0Var = (zc1.e0) objArr[0];
        if (objArr.length >= 3) {
            l16 = (Long) objArr[1];
            lValueOf = (Long) objArr[2];
        } else {
            l16 = null;
            lValueOf = null;
        }
        if (!r6Var.m()) {
            return i1.RET_NOT_EXISTS;
        }
        if (!r6Var.x()) {
            return i1.ERR_PERMISSION_DENIED;
        }
        if (k1.a(r6Var)) {
            return i1.ERR_SYMLINK;
        }
        i1 i1Var = i1.OK;
        if (e0Var != null) {
            if (l16 == null || lValueOf == null) {
                e0Var.f443487a = k1.d(r6Var, 0L, -1L);
            } else {
                if (lValueOf.longValue() == Database.DictDefaultMatchValue) {
                    lValueOf = Long.valueOf(r6Var.z() - l16.longValue());
                }
                i1 i1VarA = this.f71750a.a(l16.longValue(), lValueOf.longValue(), r6Var.z());
                if (i1VarA != i1Var) {
                    return i1VarA;
                }
                e0Var.f443487a = k1.d(r6Var, l16.longValue(), lValueOf.longValue());
            }
        }
        return i1Var;
    }
}
