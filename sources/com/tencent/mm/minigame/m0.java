package com.tencent.mm.minigame;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.shadow.core.common.IWVAHostPathDelegate;

/* loaded from: classes6.dex */
public final class m0 implements IWVAHostPathDelegate {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f65053a = new m0();

    /* renamed from: b, reason: collision with root package name */
    public static com.tencent.mm.plugin.appbrand.service.c0 f65054b;

    @Override // com.tencent.shadow.core.common.IWVAHostPathDelegate
    public String convertToHostPath(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (path.length() == 0) {
            return "";
        }
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = f65054b;
        if (c0Var == null) {
            kotlin.jvm.internal.o.o("service");
            throw null;
        }
        t1 fileSystem = c0Var.getFileSystem();
        kotlin.jvm.internal.o.d(fileSystem);
        i1 i1VarCreateTempFileFrom = fileSystem.createTempFileFrom(new r6(z7.a(path)), null, false, e0Var);
        kotlin.jvm.internal.o.f(i1VarCreateTempFileFrom, "createTempFileFrom(...)");
        if (i1VarCreateTempFileFrom == i1.OK) {
            Object value = e0Var.f443487a;
            kotlin.jvm.internal.o.f(value, "value");
            return (String) value;
        }
        m2.e("WVA.WVAHostPathDelegate", "convertToHostPath failed, opRet=" + i1VarCreateTempFileFrom, null);
        return "";
    }
}
