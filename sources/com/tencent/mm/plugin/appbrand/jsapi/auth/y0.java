package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserPrivacyProtectInfo;
import com.tencent.mm.plugin.appbrand.k6;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.vi5;

/* loaded from: classes8.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f75326d;

    /* renamed from: e */
    public final /* synthetic */ JsApiAuthorize$AuthorizeTask f75327e;

    public y0(JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask, LinkedList linkedList) {
        this.f75327e = jsApiAuthorize$AuthorizeTask;
        this.f75326d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr;
        boolean z16;
        LinkedList linkedList = this.f75326d;
        boolean z17 = false;
        vi5 vi5Var = (vi5) linkedList.get(0);
        final y yVar = new y(vi5Var.f412557d);
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = this.f75327e;
        AppBrandRuntime runtime = jsApiAuthorize$AuthorizeTask.f74868g.getRuntime();
        boolean zB = ib1.d1.b(vi5Var.f412557d, runtime.i0());
        kb1.z zVarA = kb1.w.a(jsApiAuthorize$AuthorizeTask.f74868g, new z0(this, yVar), linkedList);
        zVarA.setAppBrandName(runtime.i0().f258266d);
        zVarA.setApplyWording(jsApiAuthorize$AuthorizeTask.f74882x);
        zVarA.setRequestDesc(vi5Var.f412558e);
        zVarA.setNegativeButtonText(jsApiAuthorize$AuthorizeTask.f74883y);
        zVarA.setPositiveButtonText(jsApiAuthorize$AuthorizeTask.f74884z);
        zVarA.setIconUrl(jsApiAuthorize$AuthorizeTask.f74881w);
        zVarA.setIExternalToolsHelper((com.tencent.mm.plugin.appbrand.jsapi.q1) jsApiAuthorize$AuthorizeTask.f74868g.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class));
        if ((runtime instanceof k6 ? ((k6) runtime).a0().D1.c() : false) || !jsApiAuthorize$AuthorizeTask.A || TextUtils.isEmpty(jsApiAuthorize$AuthorizeTask.B)) {
            zVarA.s(false);
        } else {
            zVarA.s(true);
            zVarA.setExplainOnClickListener(new a1(this, zVarA));
        }
        if ("scope.userInfo".equals(vi5Var.f412557d)) {
            a0 a0Var = c0.f74955a;
            Context f139119d = jsApiAuthorize$AuthorizeTask.f74868g.getF139119d();
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String str = jsApiAuthorize$AuthorizeTask.C;
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            objArr = null;
            a0Var.e(f139119d, com.tencent.mm.modelavatar.y.e(str, null, false), jsApiAuthorize$AuthorizeTask.D, vi5Var.f412557d, zVarA);
            z16 = true;
        } else {
            objArr = null;
            z16 = true;
            if (linkedList.size() > 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new wd1.h1(1, ((vi5) linkedList.get(0)).f412563m, ((vi5) linkedList.get(0)).f412557d, true));
                for (int i16 = 1; i16 < linkedList.size(); i16++) {
                    arrayList.add(new wd1.h1(1, ((vi5) linkedList.get(i16)).f412563m, ((vi5) linkedList.get(i16)).f412557d, false));
                }
                zVarA.setFunctionButtonVisibility(8);
                zVarA.setSelectListItem(arrayList);
                zVarA.setScope("");
            } else {
                zVarA.setScope(vi5Var.f412557d);
            }
        }
        if (!TextUtils.isEmpty(jsApiAuthorize$AuthorizeTask.G)) {
            zVarA.setSimpleDetailDesc(jsApiAuthorize$AuthorizeTask.G);
        } else if (zB) {
            if (TextUtils.isEmpty(ib1.d1.a(vi5Var.f412557d, runtime))) {
                jsApiAuthorize$AuthorizeTask.y("fail:require permission desc");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "error = fail:require permission desc", objArr);
                return;
            }
            zVarA.setSimpleDetailDesc(ib1.d1.a(vi5Var.f412557d, runtime));
        }
        MMUserPrivacyProtectInfo mMUserPrivacyProtectInfo = jsApiAuthorize$AuthorizeTask.P;
        if (mMUserPrivacyProtectInfo.f75015d && (wk5.n0.K(mMUserPrivacyProtectInfo.f75016e) ^ z16)) {
            z17 = z16;
        }
        if (z17) {
            zVarA.setUserAgreementCheckBoxWording(jsApiAuthorize$AuthorizeTask.P.f75016e);
            yVar.f75323b = z16;
            zVarA.setUserAgreementCheckedAlertListener(new wd1.j2() { // from class: com.tencent.mm.plugin.appbrand.jsapi.auth.y0$$a
                @Override // wd1.j2
                public final void a() {
                    yVar.f75324c = true;
                }
            });
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "Confirm dialog scope=%s desc =%s auth_desc=%s ext_desc=%s", vi5Var.f412557d, vi5Var.f412558e, vi5Var.f412561h, vi5Var.f412560g);
        jsApiAuthorize$AuthorizeTask.R = z16;
        zVarA.l(jsApiAuthorize$AuthorizeTask.f74868g);
    }
}
