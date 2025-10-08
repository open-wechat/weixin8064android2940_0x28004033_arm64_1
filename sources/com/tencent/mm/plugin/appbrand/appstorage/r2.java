package com.tencent.mm.plugin.appbrand.appstorage;

import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class r2 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f71909a;

    public r2(i3 i3Var) {
        this.f71909a = i3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        r6 r6Var2 = (r6) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        if (r6Var.w()) {
            return i1.RET_ALREADY_EXISTS;
        }
        if (k1.a(r6Var)) {
            return i1.ERR_SYMLINK;
        }
        if (this.f71909a.f71819f > 0 && this.f71909a.c() + r6Var2.z() > this.f71909a.f71819f) {
            return i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
        }
        i1 i1Var = i1.OK;
        i1 i1Var2 = i1.ERR_OP_FAIL;
        if (!zBooleanValue) {
            return com.tencent.mm.sdk.platformtools.k1.a(r6Var2.o(), r6Var.o(), false) ? i1Var : i1Var2;
        }
        Pair pairA = h1.a(r6Var2.o(), r6Var.o());
        if (((Boolean) pairA.first).booleanValue()) {
            return i1Var;
        }
        ErrnoException errnoException = (ErrnoException) pairA.second;
        if (errnoException == null) {
            return i1Var2;
        }
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileMove", errnoException, "handleFileMoveErrnoException", new Object[0]);
        return errnoException.errno == OsConstants.ENAMETOOLONG ? i1.ERR_NAME_TOO_LONG : i1Var2;
    }
}
