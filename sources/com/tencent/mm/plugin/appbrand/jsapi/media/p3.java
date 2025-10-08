package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONStringer;

/* loaded from: classes10.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f77143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w3 f77144f;

    public p3(w3 w3Var, ArrayList arrayList, boolean z16) {
        this.f77144f = w3Var;
        this.f77142d = arrayList;
        this.f77143e = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        ArrayList arrayList = this.f77142d;
        int size = arrayList.size();
        boolean z16 = this.f77143e;
        int i16 = -1;
        com.tencent.mm.vfs.z2 z2Var = null;
        w3 w3Var = this.f77144f;
        if (size == 1) {
            w3Var.f77260f = com.tencent.mm.vfs.w6.i((String) arrayList.get(0), false);
            if (x8.K0(w3Var.f77260f)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "take media local, mVideoFilePath is  null, fail", null);
                w3Var.f77258d.f76817d = -2;
                w3Var.finishProcess(w3Var.f77258d);
                return;
            }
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
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "take media local, mVideoFilePath is %s, the file not exist, fail", w3Var.f77260f);
                w3Var.f77258d.f76817d = -2;
                w3Var.finishProcess(w3Var.f77258d);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "take media local, the mVideoFilePath file exist, success", null);
            w3Var.f77258d.f76817d = -1;
            w3Var.f77258d.f76818e = "video";
            AppBrandLocalVideoObject appBrandLocalVideoObjectO = w3Var.O(w3Var.f77260f, z16);
            if (appBrandLocalVideoObjectO == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addVideoItem fail ,mVideoFilePath is %s", w3Var.f77260f);
                w3Var.f77258d.f76817d = -2;
                w3Var.finishProcess(w3Var.f77258d);
                return;
            } else {
                w3Var.T(w3Var.f77260f);
                w3Var.f77258d.f76819f = w3.e0(appBrandLocalVideoObjectO.f71700d, w3Var.N(), appBrandLocalVideoObjectO.f71710n, appBrandLocalVideoObjectO.f71713q, appBrandLocalVideoObjectO.f71712p, appBrandLocalVideoObjectO.f71711o);
                w3Var.finishProcess(w3Var.f77258d);
                return;
            }
        }
        if (arrayList.size() > 1) {
            w3Var.f77258d.f76817d = -2;
            JSONStringer jSONStringer = new JSONStringer();
            try {
                jSONStringer.array();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(str2);
                    String str3 = z7VarA2.f199965f;
                    if (str3 != null) {
                        String strK2 = e8.k(str3, z, z);
                        if (!str3.equals(strK2)) {
                            z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, z2Var);
                    if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "take media local, the path file exist, success, path:%s", str2);
                        w3Var.f77258d.f76817d = i16;
                        w3Var.f77258d.f76818e = "video";
                        AppBrandLocalVideoObject appBrandLocalVideoObjectO2 = w3Var.O(str2, z16);
                        if (appBrandLocalVideoObjectO2 == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "addVideoItem fail ,videoFilePath is %s", str2);
                            z = false;
                        } else {
                            w3Var.T(str2);
                            w3.d(jSONStringer, appBrandLocalVideoObjectO2.f71700d, w3Var.N(), appBrandLocalVideoObjectO2.f71710n, appBrandLocalVideoObjectO2.f71713q, appBrandLocalVideoObjectO2.f71712p, appBrandLocalVideoObjectO2.f71711o);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "take media local, videoFilePath is %s, the file not exist, fail", str2);
                    }
                    i16 = -1;
                    z2Var = null;
                    z = false;
                }
                jSONStringer.endArray();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMedia", e16, "", new Object[0]);
            }
            w3Var.f77258d.f76819f = jSONStringer.toString();
            w3Var.finishProcess(w3Var.f77258d);
        }
    }
}
