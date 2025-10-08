package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mm.plugin.appbrand.jsapi.errno.AppBrandErrorInfoParcelable;
import wq4.fr3;
import wq4.fs3;

/* loaded from: classes8.dex */
public class m2 implements c40.l {

    /* renamed from: a */
    public final /* synthetic */ n2 f75172a;

    /* renamed from: b */
    public final /* synthetic */ int f75173b;

    public m2(JsApiLogin$LoginTask jsApiLogin$LoginTask, n2 n2Var, int i16) {
        this.f75172a = n2Var;
        this.f75173b = i16;
    }

    @Override // c40.l
    public void a(int i16, int i17, String str, c40.m mVar) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        n2 n2Var = this.f75172a;
        if (i16 != 0 || i17 != 0) {
            if (i16 != 4) {
                ((h2) n2Var).a(-1, "confirm cgi fail", new AppBrandErrorInfoParcelable(f51.f.f225957l));
                return;
            }
            AppBrandErrorInfoParcelable appBrandErrorInfoParcelable = new AppBrandErrorInfoParcelable();
            appBrandErrorInfoParcelable.f76093d = 1000;
            if (mVar != null) {
                kf0.d dVar = (kf0.d) mVar;
                if (dVar.K() != null && dVar.K().f399346d != null && dVar.K().f399346d.f399332f != 0) {
                    appBrandErrorInfoParcelable.f76093d = dVar.K().f399346d.f399332f;
                }
            }
            if (i17 == -3003) {
                appBrandErrorInfoParcelable.f76093d = 1003;
                str2 = "fail:meet server frequency limit";
            } else {
                str2 = "";
            }
            ((h2) n2Var).a(-1, str2, appBrandErrorInfoParcelable);
            return;
        }
        if (!(mVar instanceof c40.m)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "not jslogin cgi reqeust", null);
            ((h2) n2Var).a(-1, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR, new AppBrandErrorInfoParcelable(f51.f.f225949d));
            return;
        }
        if (this.f75173b == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "press reject button", null);
            ((h2) n2Var).a(i17, "auth deny", new AppBrandErrorInfoParcelable(f51.f.f225954i));
            return;
        }
        fs3 fs3VarK = ((kf0.d) mVar).K();
        fr3 fr3Var = fs3VarK.f399346d;
        int i18 = fr3Var.f399330d;
        String str3 = fr3Var.f399331e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "stev NetSceneJSLoginConfirm jsErrcode %d", Integer.valueOf(i18));
        if (i18 != 0) {
            AppBrandErrorInfoParcelable appBrandErrorInfoParcelable2 = new AppBrandErrorInfoParcelable();
            appBrandErrorInfoParcelable2.f76093d = fs3VarK.f399346d.f399332f;
            ((h2) n2Var).a(i18, str3, appBrandErrorInfoParcelable2);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "onSceneEnd NetSceneJSLoginConfirm %s errnoInfo.errno:%d", str3, Integer.valueOf(appBrandErrorInfoParcelable2.f76093d));
            return;
        }
        String str4 = fs3VarK.f399347e;
        h2 h2Var = (h2) n2Var;
        h2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onSuccess !", null);
        JsApiLogin$LoginTask jsApiLogin$LoginTask = h2Var.f75104a;
        jsApiLogin$LoginTask.f74901q = str4;
        jsApiLogin$LoginTask.f74902r = "ok";
        jsApiLogin$LoginTask.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "resp data code [%s]", str4);
    }
}
