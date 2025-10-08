package com.tencent.mm.plugin.appbrand.ui;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;

/* loaded from: classes8.dex */
public final class b4 implements CronetRequestCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f84340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84341b;

    public b4(com.tencent.mm.vfs.r6 r6Var, String str, AppBrandDebugUI appBrandDebugUI, String str2) {
        this.f84340a = r6Var;
        this.f84341b = appBrandDebugUI;
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onCanceled(UrlResponseInfo urlResponseInfo) {
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onFailed(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDebugUI", "onFailed: info=" + urlResponseInfo + " exception=" + cronetException, null);
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onSucceeded(UrlResponseInfo urlResponseInfo, Object obj) throws IOException {
        com.tencent.mm.vfs.r6 r6Var = this.f84340a;
        String strA = rj.k.a(r6Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDebugUI", "download success: md5=" + strA + " filePath=" + r6Var.o() + " isMatch=" + kotlin.jvm.internal.o.b(strA, "22ce9fe8fecba3a6996b60eb9207c862"), null);
        com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(this.f84341b.getCacheDir().getAbsolutePath(), "interrupted.jpg");
        r6Var2.l();
        r6Var2.k();
        FileInputStream fileInputStream = new FileInputStream(r6Var.o());
        FileOutputStream fileOutputStream = new FileOutputStream(r6Var2.o());
        byte[] bArr = new byte[new Random().nextInt(1048576)];
        fileOutputStream.write(bArr, 0, fileInputStream.read(bArr));
        com.tencent.mm.plugin.appbrand.appcache.b0.f71066a.a("https://pic-go-1252561521.cos.ap-guangzhou.myqcloud.com/157deb5c-3a30-4bc6-b12e-f10ac933b210.png", null, r6Var2, 60000L, new a4(r6Var2, strA, "22ce9fe8fecba3a6996b60eb9207c862"), (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? false : true);
    }
}
