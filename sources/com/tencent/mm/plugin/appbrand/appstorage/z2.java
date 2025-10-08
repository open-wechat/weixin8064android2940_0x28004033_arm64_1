package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class z2 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f71929a;

    public z2(i3 i3Var) {
        this.f71929a = i3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        if (r6Var.x() || !r6Var.m()) {
            return i1.RET_NOT_EXISTS;
        }
        if (r6Var.equals(this.f71929a.b())) {
            return i1.ERR_PERMISSION_DENIED;
        }
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        i1 i1Var = i1.OK;
        i1 i1Var2 = i1.ERR_OP_FAIL;
        if (zBooleanValue) {
            try {
                k1.f(r6Var);
                return i1Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "rmdir recursive exp = %s", e16);
                return i1Var2;
            }
        }
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE.length > 0) {
            int length = r6VarArrE.length;
            i1 i1Var3 = i1.ERR_DIR_NOT_EMPTY;
            if (length != 1 || !r6VarArrE[0].getName().equals(".nomedia")) {
                return i1Var3;
            }
            r6VarArrE[0].l();
        }
        return r6Var.l() ? i1Var : i1Var2;
    }
}
