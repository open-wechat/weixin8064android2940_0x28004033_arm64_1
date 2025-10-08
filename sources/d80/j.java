package d80;

import android.content.Context;

@cv4.b
/* loaded from: classes4.dex */
public final class j extends bv4.w implements qc0.s {
    public boolean aa(Context context, String packageName, String publicKey) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(packageName, "packageName");
        kotlin.jvm.internal.o.g(publicKey, "publicKey");
        return kk3.c.f290903a.b(context, packageName, publicKey);
    }

    public void da(Context context, String downloadUrl, String appId) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
        kotlin.jvm.internal.o.g(appId, "appId");
        if (appId.equals("wxa5e0de08d96cc09d")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckDownloadUtil", "download SecondCut url ".concat(downloadUrl), null);
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_zJ3ZCIGTevklRQPhnw";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        }
    }
}
