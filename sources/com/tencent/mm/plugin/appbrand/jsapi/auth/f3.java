package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.k6;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.vi5;

/* loaded from: classes8.dex */
public class f3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f75072d;

    /* renamed from: e */
    public final /* synthetic */ JsApiOperateWXData$OperateWXDataTask f75073e;

    public f3(JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask, LinkedList linkedList) {
        this.f75073e = jsApiOperateWXData$OperateWXDataTask;
        this.f75072d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        LinkedList linkedList = this.f75072d;
        vi5 vi5Var = (vi5) linkedList.getFirst();
        a3 a3Var = new a3(this);
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75073e;
        AppBrandRuntime runtime = jsApiOperateWXData$OperateWXDataTask.f74914g.getRuntime();
        boolean zB = ib1.d1.b(vi5Var.f412557d, runtime.i0());
        kb1.z zVarA = kb1.w.a(jsApiOperateWXData$OperateWXDataTask.f74914g, a3Var, linkedList);
        zVarA.setAppBrandName(jsApiOperateWXData$OperateWXDataTask.B);
        zVarA.setRequestDesc(vi5Var.f412558e);
        zVarA.setApplyWording(jsApiOperateWXData$OperateWXDataTask.G);
        zVarA.setNegativeButtonText(jsApiOperateWXData$OperateWXDataTask.H);
        zVarA.setPositiveButtonText(jsApiOperateWXData$OperateWXDataTask.I);
        zVarA.setIconUrl(jsApiOperateWXData$OperateWXDataTask.C);
        boolean z16 = false;
        if ((runtime instanceof k6 ? ((k6) runtime).a0().D1.c() : false) || !jsApiOperateWXData$OperateWXDataTask.f74912J || TextUtils.isEmpty(jsApiOperateWXData$OperateWXDataTask.K)) {
            zVarA.s(false);
        } else {
            zVarA.s(true);
            zVarA.setExplainOnClickListener(new b3(this, zVarA));
        }
        if (!TextUtils.isEmpty(jsApiOperateWXData$OperateWXDataTask.N)) {
            zVarA.setSimpleDetailDesc(jsApiOperateWXData$OperateWXDataTask.N);
        } else if (zB) {
            if (TextUtils.isEmpty(ib1.d1.a(vi5Var.f412557d, runtime))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOperateWXData", "error = fail:require permission desc", null);
                jsApiOperateWXData$OperateWXDataTask.f74914g.a(jsApiOperateWXData$OperateWXDataTask.f74916i, jsApiOperateWXData$OperateWXDataTask.f74913f.o("fail:require permission desc"));
                ((x2) jsApiOperateWXData$OperateWXDataTask.f74915h).a();
                return;
            }
            zVarA.setSimpleDetailDesc(ib1.d1.a(vi5Var.f412557d, runtime));
        }
        if ("scope.userInfo".equals(vi5Var.f412557d) || "scope.userProfileChange".equals(vi5Var.f412557d)) {
            if (jsApiOperateWXData$OperateWXDataTask.f74914g.getRuntime() instanceof k6) {
                jsApiOperateWXData$OperateWXDataTask.f74929v = ((k6) jsApiOperateWXData$OperateWXDataTask.f74914g.getRuntime()).a0().f28806v;
            }
            if (jsApiOperateWXData$OperateWXDataTask.L != null) {
                com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var = new com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0(jsApiOperateWXData$OperateWXDataTask.f74914g.getF139119d(), jsApiOperateWXData$OperateWXDataTask.L, vi5Var.f412557d, new c3(this, zVarA));
                zVarA.setItemCheckedListener(new d3(this, m0Var));
                zVarA.setOnListItemLongClickListener(new e3(this, zVarA, m0Var));
            } else {
                ArrayList arrayList = new ArrayList();
                String str = jsApiOperateWXData$OperateWXDataTask.f74930w;
                String string = jsApiOperateWXData$OperateWXDataTask.f74914g.getF139119d().getResources().getString(R.string.a07);
                String str2 = vi5Var.f412557d;
                rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
                String str3 = jsApiOperateWXData$OperateWXDataTask.f74931x;
                ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
                arrayList.add(new wd1.h1(0, str, string, str2, true, com.tencent.mm.modelavatar.y.e(str3, null, false), 0));
                zVarA.setSelectListItem(arrayList);
            }
        } else {
            zVarA.setScope(vi5Var.f412557d);
        }
        if (jsApiOperateWXData$OperateWXDataTask.M.f75015d && (!wk5.n0.K(r2.f75016e))) {
            z16 = true;
        }
        if (z16) {
            zVarA.setUserAgreementCheckBoxWording(jsApiOperateWXData$OperateWXDataTask.M.f75016e);
            zVarA.setIExternalToolsHelper((com.tencent.mm.plugin.appbrand.jsapi.q1) jsApiOperateWXData$OperateWXDataTask.f74914g.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class));
        }
        zVarA.l(jsApiOperateWXData$OperateWXDataTask.f74914g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOperateWXData", "dialog show", null);
    }
}
