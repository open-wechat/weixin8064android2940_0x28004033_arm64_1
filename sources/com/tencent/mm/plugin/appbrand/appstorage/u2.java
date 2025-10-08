package com.tencent.mm.plugin.appbrand.appstorage;

import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class u2 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r6 f71917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f71918b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f71919c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f71920d;

    public u2(i3 i3Var, r6 r6Var, zc1.e0 e0Var, String str) {
        this.f71920d = i3Var;
        this.f71917a = r6Var;
        this.f71918b = e0Var;
        this.f71919c = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        long jZ = r6Var.z();
        long jZ2 = this.f71917a.z();
        r6Var.l();
        Pair pairA = h1.a(this.f71917a.o(), r6Var.o());
        if (!((Boolean) pairA.first).booleanValue()) {
            ErrnoException errnoException = (ErrnoException) pairA.second;
            i1 i1Var = i1.ERR_OP_FAIL;
            if (errnoException == null) {
                return i1Var;
            }
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileMove", errnoException, "handleFileMoveErrnoException", new Object[0]);
            return errnoException.errno == OsConstants.ENAMETOOLONG ? i1.ERR_NAME_TOO_LONG : i1Var;
        }
        zc1.e0 e0Var = this.f71918b;
        if (e0Var != null) {
            e0Var.f443487a = this.f71919c;
        }
        w1 w1Var = this.f71920d.f71820g;
        if (w1Var != null) {
            ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var).g(this.f71917a.t(), this.f71917a.z() - jZ2, "LuggageNonFlattenedFileSystem#saveFile");
            ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) this.f71920d.f71820g).g(r6Var.t(), r6Var.z() - jZ, "LuggageNonFlattenedFileSystem#saveFile");
        }
        return i1.OK;
    }
}
