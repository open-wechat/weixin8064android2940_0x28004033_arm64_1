package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.vfs.e8;
import java.io.IOException;

/* loaded from: classes10.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f77233d;

    public u3(w3 w3Var) {
        this.f77233d = w3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        w3 w3Var = this.f77233d;
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(w3Var.f77260f);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "take media camera, mVideoFilePath is %s, the file not exist, fail", w3Var.f77260f);
            w3Var.f77258d.f76817d = -2;
            w3Var.finishProcess(w3Var.f77258d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "take media camera, the mVideoFilePath file exist, success", null);
        w3Var.f77258d.f76817d = -1;
        if (w3Var.f77259e.f76809i) {
            w3Var.f77258d.f76818e = "mix";
        } else {
            w3Var.f77258d.f76818e = "video";
        }
        AppBrandLocalVideoObject appBrandLocalVideoObjectO = w3Var.O(w3Var.f77260f, w3Var.f77259e.f76814q);
        if (appBrandLocalVideoObjectO == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addVideoItem fail ,mVideoFilePath is %s", w3Var.f77260f);
            w3Var.f77258d.f76817d = -2;
            w3Var.finishProcess(w3Var.f77258d);
        } else {
            w3Var.T(w3Var.f77260f);
            w3Var.f77258d.f76819f = w3.e0(appBrandLocalVideoObjectO.f71700d, w3Var.N(), appBrandLocalVideoObjectO.f71710n, appBrandLocalVideoObjectO.f71713q, appBrandLocalVideoObjectO.f71712p, appBrandLocalVideoObjectO.f71711o);
            w3Var.finishProcess(w3Var.f77258d);
        }
    }
}
