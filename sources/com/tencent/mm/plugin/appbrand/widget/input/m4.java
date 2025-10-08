package com.tencent.mm.plugin.appbrand.widget.input;

import com.tenpay.ndk.FitScLibraryLoader;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class m4 {

    /* renamed from: a, reason: collision with root package name */
    public static final m4 f86284a = new m4();

    static {
        FitScLibraryLoader.setLoader(l4.f86277a);
    }

    public final String a(com.tencent.mm.plugin.appbrand.jsapi.l env, String certPath) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(certPath, "certPath");
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = env.getFileSystem();
        com.tencent.mm.plugin.appbrand.appstorage.i1 file = fileSystem != null ? fileSystem.readFile(certPath, e0Var) : null;
        if (file == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.FitRelativeLogic", "readCertPem, opResult is null", null);
            throw new n4("env error");
        }
        if (com.tencent.mm.plugin.appbrand.appstorage.i1.OK != file) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.FitRelativeLogic", "getEncryptedData, opResult: " + file, null);
            throw new n4("certPath is illegal");
        }
        Object value = e0Var.f443487a;
        kotlin.jvm.internal.o.f(value, "value");
        ByteBuffer byteBuffer = (ByteBuffer) value;
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new String(bArr, wk5.c.f393260a);
    }
}
