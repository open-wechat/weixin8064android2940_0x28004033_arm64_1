package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.errno.AppBrandErrorInfoParcelable;
import java.io.IOException;
import java.util.LinkedList;
import wq4.fr3;
import wq4.hs3;
import wq4.vi5;

/* loaded from: classes8.dex */
public class l2 implements c40.j {

    /* renamed from: a */
    public final /* synthetic */ n2 f75161a;

    public l2(JsApiLogin$LoginTask jsApiLogin$LoginTask, n2 n2Var) {
        this.f75161a = n2Var;
    }

    @Override // c40.j
    public void a(int i16, int i17, String str, c40.k kVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        String str2 = "";
        n2 n2Var = this.f75161a;
        if (i16 != 0 || i17 != 0) {
            if (i16 != 4) {
                ((h2) n2Var).a(-1, String.format("cgi fail(%d,%d)", Integer.valueOf(i16), Integer.valueOf(i17)), new AppBrandErrorInfoParcelable(f51.f.f225957l));
                return;
            }
            AppBrandErrorInfoParcelable appBrandErrorInfoParcelable = new AppBrandErrorInfoParcelable();
            appBrandErrorInfoParcelable.f76093d = 1000;
            if (kVar != null) {
                kf0.c cVar = (kf0.c) kVar;
                if (cVar.K() != null && cVar.K().f400994d != null && cVar.K().f400994d.f399332f != 0) {
                    appBrandErrorInfoParcelable.f76093d = cVar.K().f400994d.f399332f;
                }
            }
            if (i17 == -3003) {
                appBrandErrorInfoParcelable.f76093d = 1003;
                str2 = "fail:meet server frequency limit";
            }
            ((h2) n2Var).a(-1, str2, appBrandErrorInfoParcelable);
            return;
        }
        if (kVar != null) {
            kf0.c cVar2 = (kf0.c) kVar;
            if (cVar2.K() != null && cVar2.K().f400994d != null) {
                hs3 hs3VarK = cVar2.K();
                fr3 fr3Var = hs3VarK.f400994d;
                int i18 = fr3Var.f399330d;
                String str3 = fr3Var.f399331e;
                String str4 = hs3VarK.f401003p;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "stev NetSceneJSLogin jsErrcode %d", Integer.valueOf(i18));
                if (i18 != -12000) {
                    if (i18 == 0) {
                        String str5 = hs3VarK.f400995e;
                        h2 h2Var = (h2) n2Var;
                        h2Var.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onSuccess !", null);
                        JsApiLogin$LoginTask jsApiLogin$LoginTask = h2Var.f75104a;
                        jsApiLogin$LoginTask.f74901q = str5;
                        jsApiLogin$LoginTask.f74902r = "ok";
                        jsApiLogin$LoginTask.c();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "resp data code [%s]", str5);
                        return;
                    }
                    AppBrandErrorInfoParcelable appBrandErrorInfoParcelable2 = new AppBrandErrorInfoParcelable();
                    int i19 = hs3VarK.f400994d.f399332f;
                    appBrandErrorInfoParcelable2.f76093d = i19;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "resp data errno:%d", Integer.valueOf(i19));
                    if (i18 == -12001) {
                        ((h2) n2Var).a(i18, str3, appBrandErrorInfoParcelable2);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "onSceneEnd NetSceneJSLogin Invalid Scope %s", str3);
                        return;
                    } else if (i18 == -12002) {
                        ((h2) n2Var).a(i18, str3, appBrandErrorInfoParcelable2);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "onSceneEnd NetSceneJSLogin Invalid Data %s", str3);
                        return;
                    } else if (i18 == -12003) {
                        ((h2) n2Var).a(i18, str3, appBrandErrorInfoParcelable2);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "onSceneEnd NetSceneJSLogin Invalid ApiName %s", str3);
                        return;
                    } else {
                        ((h2) n2Var).a(i18, str3, appBrandErrorInfoParcelable2);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "onSceneEnd NetSceneJSLogin %s", str3);
                        return;
                    }
                }
                LinkedList linkedList = hs3VarK.f400996f;
                String str6 = hs3VarK.f400997g;
                String str7 = hs3VarK.f400998h;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "stev appName %s, appIconUrl %s", str6, str7);
                h2 h2Var2 = (h2) n2Var;
                h2Var2.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onConfirm !", null);
                int size = linkedList.size();
                JsApiLogin$LoginTask jsApiLogin$LoginTask2 = h2Var2.f75104a;
                jsApiLogin$LoginTask2.f74909y = size;
                for (int i26 = 0; i26 < jsApiLogin$LoginTask2.f74909y; i26++) {
                    vi5 vi5Var = (vi5) linkedList.get(i26);
                    try {
                        jsApiLogin$LoginTask2.f74910z.putByteArray(i26 + "", vi5Var.toByteArray());
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "IOException %s", e16.getMessage());
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiLogin", e16, "", new Object[0]);
                        jsApiLogin$LoginTask2.f74902r = "fail";
                        jsApiLogin$LoginTask2.E = new AppBrandErrorInfoParcelable(f51.b.f225909a);
                        jsApiLogin$LoginTask2.c();
                        return;
                    }
                }
                jsApiLogin$LoginTask2.f74906v = str4;
                jsApiLogin$LoginTask2.f74907w = str6;
                jsApiLogin$LoginTask2.f74908x = str7;
                jsApiLogin$LoginTask2.f74902r = "needConfirm";
                jsApiLogin$LoginTask2.c();
                return;
            }
        }
        ((h2) n2Var).a(-1, String.format("cgi fail response null", new Object[0]), new AppBrandErrorInfoParcelable(f51.f.f225958m));
    }
}
