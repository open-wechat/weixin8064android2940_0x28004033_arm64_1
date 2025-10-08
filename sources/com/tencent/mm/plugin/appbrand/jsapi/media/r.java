package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f77173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f77174g;

    public r(u uVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16) {
        this.f77174g = uVar;
        this.f77171d = lVar;
        this.f77172e = str;
        this.f77173f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        OutputStream outputStreamB;
        Exception e16;
        IOException e17;
        if (this.f77171d.isRunning()) {
            if (com.tencent.mm.plugin.appbrand.utils.s4.a()) {
                ((rd5.t0) rd5.t0.f344539d).p(this);
                return;
            }
            InputStream stream = this.f77171d.getFileSystem().readStream(this.f77172e);
            OutputStream outputStream = null;
            outputStream = null;
            OutputStream outputStream2 = null;
            try {
                try {
                } catch (IOException e18) {
                    outputStreamB = null;
                    e17 = e18;
                } catch (Exception e19) {
                    outputStreamB = null;
                    e16 = e19;
                } catch (Throwable th6) {
                    th = th6;
                    outputStreamB = outputStream;
                    x8.v1(stream);
                    x8.v1(outputStreamB);
                    throw th;
                }
                if (stream == null) {
                    this.f77171d.a(this.f77173f, this.f77174g.o("fail file not exists"));
                } else {
                    String strC = wm5.c.c(this.f77172e);
                    String strB = mt4.g.b(strC);
                    if (!this.f77174g.D(strB)) {
                        this.f77171d.a(this.f77173f, this.f77174g.o("fail invalid file type"));
                        x8.v1(stream);
                        return;
                    }
                    String strE = this.f77174g.E(strC);
                    String str = "ok";
                    if (Build.VERSION.SDK_INT < 29 || com.tencent.mm.sdk.platformtools.x.f182570a) {
                        boolean zC = u.C(this.f77174g, strE, stream);
                        if (zC) {
                            this.f77174g.F(strE);
                            mt4.c.f(strE, this.f77171d.getContext());
                        }
                        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77171d;
                        int i16 = this.f77173f;
                        u uVar = this.f77174g;
                        if (!zC) {
                            str = "fail";
                        }
                        lVar.a(i16, uVar.o(str));
                    } else {
                        com.tencent.mm.sdk.platformtools.e7[] e7VarArr = {null};
                        if (ym5.l.a(strB, "video")) {
                            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            com.tencent.mm.sdk.platformtools.f7.d(context, strE, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new com.tencent.mm.sdk.platformtools.x6(new p(this, e7VarArr), strE, context));
                        } else if (ym5.l.a(strB, "image")) {
                            com.tencent.mm.sdk.platformtools.y6.b(com.tencent.mm.sdk.platformtools.a3.f181960a, strE, new q(this, e7VarArr));
                        }
                        com.tencent.mm.sdk.platformtools.e7 e7Var = e7VarArr[0];
                        outputStreamB = e7Var != null ? e7Var.b() : null;
                        try {
                            try {
                            } catch (IOException e26) {
                                e17 = e26;
                                this.f77171d.a(this.f77173f, this.f77174g.o("fail"));
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.BaseJsApiSaveToPhotosAlbum", e17, "", new Object[0]);
                                outputStream2 = outputStreamB;
                                x8.v1(stream);
                                x8.v1(outputStream2);
                            } catch (Exception e27) {
                                e16 = e27;
                                this.f77171d.a(this.f77173f, this.f77174g.o("fail"));
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.BaseJsApiSaveToPhotosAlbum", e16, "", new Object[0]);
                                outputStream2 = outputStreamB;
                                x8.v1(stream);
                                x8.v1(outputStream2);
                            }
                            if (outputStreamB == null) {
                                throw new IOException("Open OutputStream with MediaStore fail!");
                            }
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i17 = stream.read(bArr);
                                if (-1 == i17) {
                                    break;
                                } else {
                                    outputStreamB.write(bArr, 0, i17);
                                }
                            }
                            outputStreamB.flush();
                            e7VarArr[0].c();
                            this.f77174g.F(strE);
                            com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = this.f77171d;
                            int i18 = this.f77173f;
                            u uVar2 = this.f77174g;
                            uVar2.getClass();
                            String str2 = TextUtils.isEmpty(null) ? "ok" : null;
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("errno", 0);
                            } catch (Exception e28) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e28);
                            }
                            lVar2.a(i18, uVar2.u(str2, jSONObject));
                            outputStream2 = outputStreamB;
                        } catch (Throwable th7) {
                            th = th7;
                            x8.v1(stream);
                            x8.v1(outputStreamB);
                            throw th;
                        }
                    }
                }
                x8.v1(stream);
                x8.v1(outputStream2);
            } catch (Throwable th8) {
                th = th8;
                outputStream = outputStreamB;
                outputStreamB = outputStream;
                x8.v1(stream);
                x8.v1(outputStreamB);
                throw th;
            }
        }
    }
}
