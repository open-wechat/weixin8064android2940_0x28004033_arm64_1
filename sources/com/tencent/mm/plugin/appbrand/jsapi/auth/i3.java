package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserAvatarInfo;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserPrivacyProtectInfo;
import java.io.IOException;
import java.util.LinkedList;
import tq4.pg;
import wq4.fr3;
import wq4.js3;
import wq4.o6;
import wq4.oj6;
import wq4.ri6;
import wq4.vi5;

/* loaded from: classes8.dex */
public class i3 implements ha1.f {

    /* renamed from: a */
    public final /* synthetic */ j3 f75123a;

    /* renamed from: b */
    public final /* synthetic */ JsApiOperateWXData$OperateWXDataTask f75124b;

    public i3(JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask, String str, j3 j3Var) {
        this.f75124b = jsApiOperateWXData$OperateWXDataTask;
        this.f75123a = j3Var;
    }

    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ha1.g gVar = (ha1.g) n1Var;
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75124b;
        jsApiOperateWXData$OperateWXDataTask.getClass();
        try {
            pg respObj = gVar.getReqResp().getRespObj();
            jsApiOperateWXData$OperateWXDataTask.f74917l1 = respObj.getProfile();
            jsApiOperateWXData$OperateWXDataTask.f74923p1 = respObj.getMMNativeNetTaskAdapterProfile();
        } catch (NullPointerException unused) {
        }
        if (jsApiOperateWXData$OperateWXDataTask.V) {
            jsApiOperateWXData$OperateWXDataTask.f74934y0 = System.currentTimeMillis();
        } else {
            jsApiOperateWXData$OperateWXDataTask.f74922p0 = System.currentTimeMillis();
        }
        j3 j3Var = this.f75123a;
        if (i16 != 0 || i17 != 0) {
            ((z2) j3Var).a(String.format("cgi fail(%d,%d)", Integer.valueOf(i16), Integer.valueOf(i17)), 0);
            return;
        }
        if (gVar == null || jsApiOperateWXData$OperateWXDataTask.f74925r == 2) {
            return;
        }
        com.tencent.mm.modelbase.o oVar = gVar.f260230d;
        js3 js3Var = oVar == null ? null : (js3) oVar.f66621b.f66604a;
        fr3 fr3Var = js3Var.f402659d;
        if (fr3Var == null) {
            ((z2) j3Var).a("cgi fail response null", 0);
            return;
        }
        int i18 = fr3Var.f399330d;
        String str2 = fr3Var.f399331e;
        vi5 vi5Var = js3Var.f402661f;
        LinkedList linkedList = new LinkedList();
        if (vi5Var != null) {
            linkedList.add(vi5Var);
        }
        String str3 = js3Var.f402662g;
        String str4 = js3Var.f402663h;
        if (i18 != -12000) {
            if (i18 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "onSceneEnd NetSceneJSOperateWxData Failed %s", str2);
                ((z2) j3Var).a(str2, i18);
                return;
            }
            com.tencent.mm.protobuf.g gVar2 = js3Var.f402660e;
            if (gVar2 == null) {
                ((z2) j3Var).a(VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR, i18);
                return;
            }
            String strI = gVar2.i();
            z2 z2Var = (z2) j3Var;
            z2Var.getClass();
            if (k4.f75158g == null) {
                k4.f75158g = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_appbrand_android_operatewxdata_ipc_optimization, false));
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "isIpcOptimization= %s", k4.f75158g);
            boolean zBooleanValue = k4.f75158g.booleanValue();
            JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask2 = z2Var.f75343a;
            if (zBooleanValue) {
                if (strI.getBytes().length < 200000) {
                    jsApiOperateWXData$OperateWXDataTask2.f74921p = null;
                    jsApiOperateWXData$OperateWXDataTask2.f74920o = strI;
                } else {
                    z2Var.b(strI);
                }
                jsApiOperateWXData$OperateWXDataTask2.f74919n = null;
            } else {
                z2Var.b(strI);
            }
            jsApiOperateWXData$OperateWXDataTask2.f74935z = "ok";
            jsApiOperateWXData$OperateWXDataTask2.c();
            return;
        }
        jsApiOperateWXData$OperateWXDataTask.V = true;
        jsApiOperateWXData$OperateWXDataTask.G = js3Var.f402668p;
        jsApiOperateWXData$OperateWXDataTask.I = js3Var.f402667o;
        jsApiOperateWXData$OperateWXDataTask.H = js3Var.f402666n;
        o6 o6Var = js3Var.f402670r;
        if (o6Var != null) {
            jsApiOperateWXData$OperateWXDataTask.f74912J = o6Var.f406321d;
            jsApiOperateWXData$OperateWXDataTask.K = o6Var.f406322e;
            if (vt0.h.f385975a.b(null, jsApiOperateWXData$OperateWXDataTask.f74933y)) {
                String mPrivacyInfo = jsApiOperateWXData$OperateWXDataTask.K;
                kotlin.jvm.internal.o.g(mPrivacyInfo, "mPrivacyInfo");
                jsApiOperateWXData$OperateWXDataTask.K = wk5.i0.r(mPrivacyInfo, "\u5c0f\u6e38\u620f", "\u8f7b\u6e38\u620f", false);
            }
        }
        ri6 ri6Var = js3Var.f402669q;
        if (ri6Var != null) {
            jsApiOperateWXData$OperateWXDataTask.L = new MMUserAvatarInfo(ri6Var);
        }
        oj6 oj6Var = js3Var.f402671s;
        if (oj6Var != null) {
            jsApiOperateWXData$OperateWXDataTask.M = new MMUserPrivacyProtectInfo(oj6Var);
        }
        z2 z2Var2 = (z2) j3Var;
        z2Var2.getClass();
        int size = linkedList.size();
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask3 = z2Var2.f75343a;
        jsApiOperateWXData$OperateWXDataTask3.E = size;
        int i19 = 0;
        while (true) {
            if (i19 >= jsApiOperateWXData$OperateWXDataTask3.E) {
                break;
            }
            vi5 vi5Var2 = (vi5) linkedList.get(i19);
            try {
                jsApiOperateWXData$OperateWXDataTask3.F.put(i19 + "", vi5Var2.toByteArray());
                i19++;
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "IOException %s", e16.getMessage());
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiOperateWXData", e16, "", new Object[0]);
                jsApiOperateWXData$OperateWXDataTask3.f74935z = "fail";
                jsApiOperateWXData$OperateWXDataTask3.c();
                return;
            }
        }
        jsApiOperateWXData$OperateWXDataTask3.B = str3;
        jsApiOperateWXData$OperateWXDataTask3.C = str4;
        jsApiOperateWXData$OperateWXDataTask3.f74935z = "needConfirm";
        if (linkedList.size() <= 0) {
            jsApiOperateWXData$OperateWXDataTask3.c();
            return;
        }
        vi5 vi5Var3 = (vi5) linkedList.get(0);
        String str5 = vi5Var3.f412562i;
        jsApiOperateWXData$OperateWXDataTask3.N = str5 != null ? str5 : "";
        if (!"scope.userInfo".equals(vi5Var3.f412557d)) {
            jsApiOperateWXData$OperateWXDataTask3.c();
            return;
        }
        String strM = nt0.w1.m();
        jsApiOperateWXData$OperateWXDataTask3.f74930w = strM;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOperateWXData", "userNickName=".concat(strM), null);
        c0.f74955a.a(nt0.w1.s(), new y2(z2Var2));
    }
}
