package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class u extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static boolean C(u uVar, String str, InputStream inputStream) {
        uVar.getClass();
        OutputStream outputStreamI = null;
        try {
            try {
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
                r6Var.r().H();
                outputStreamI = com.tencent.mm.vfs.w6.I(r6Var);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = inputStream.read(bArr, 0, 4096);
                    if (i16 == -1) {
                        outputStreamI.flush();
                        x8.v1(outputStreamI);
                        x8.v1(inputStream);
                        return true;
                    }
                    outputStreamI.write(bArr, 0, i16);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.BaseJsApiSaveToPhotosAlbum", "writeFile exp %s", e16);
                x8.v1(outputStreamI);
                x8.v1(inputStream);
                return false;
            }
        } catch (Throwable th6) {
            x8.v1(outputStreamI);
            x8.v1(inputStream);
            throw th6;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public final void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "");
        if (x8.K0(strOptString)) {
            lVar.a(i16, o("fail filePath invalid"));
            return;
        }
        r rVar = new r(this, lVar, strOptString, i16);
        t tVar = (t) bv4.n0.c(t.class);
        if (tVar == null || Build.VERSION.SDK_INT >= 29) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.BaseJsApiSaveToPhotosAlbum", "NULL permissionInterface with appId:%s, run directly", lVar.getAppId());
            rVar.run();
        } else {
            ((com.tencent.mm.plugin.appbrand.app.t7) tVar).aa(lVar.getF139119d(), lVar, rVar, new s(this, lVar, i16));
        }
    }

    public abstract boolean D(String str);

    public abstract String E(String str);

    public abstract void F(String str);
}
