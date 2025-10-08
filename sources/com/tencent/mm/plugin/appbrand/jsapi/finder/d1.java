package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Map;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f76415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f76417g;

    public d1(String str, t8 t8Var, String str2, JSONObject jSONObject) {
        this.f76414d = str;
        this.f76415e = t8Var;
        this.f76416f = str2;
        this.f76417g = jSONObject;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f76414d;
        if (str != null) {
            int iHashCode = str.hashCode();
            String str2 = this.f76416f;
            t8 t8Var = this.f76415e;
            switch (iHashCode) {
                case -1867169789:
                    if (str.equals(oa.b.SUCCESS)) {
                        u7.h(t8Var.getF139119d(), str2);
                        break;
                    }
                    break;
                case 3135262:
                    if (str.equals("fail")) {
                        u7.g(t8Var.getF139119d(), str2);
                        break;
                    }
                    break;
                case 3387192:
                    if (str.equals(LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
                        u7.m(t8Var.getF139119d(), str2);
                        break;
                    }
                    break;
                case 336650556:
                    if (str.equals("loading")) {
                        JsApiShowFinderLiveToast$ShowLoadingDialogRequest jsApiShowFinderLiveToast$ShowLoadingDialogRequest = new JsApiShowFinderLiveToast$ShowLoadingDialogRequest();
                        jsApiShowFinderLiveToast$ShowLoadingDialogRequest.b(this.f76417g.toString());
                        Context f139119d = t8Var.getF139119d();
                        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
                        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiShowFinderLiveToast$ShowLoadingDialogRequest, null, null);
                        break;
                    }
                    break;
            }
        }
    }
}
