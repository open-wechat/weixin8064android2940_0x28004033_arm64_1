package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.z30;

/* loaded from: classes6.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ wq4.y1 f81796d;

    /* renamed from: e */
    public final /* synthetic */ o0 f81797e;

    public n0(o0 o0Var, wq4.y1 y1Var) {
        this.f81797e = o0Var;
        this.f81796d = y1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue;
        o0 o0Var = this.f81797e;
        AppBrandMenuHeader appBrandMenuHeader = o0Var.f81837e;
        wq4.y1 y1Var = this.f81796d;
        if (y1Var != null) {
            Boolean bool = appBrandMenuHeader.F;
            com.tencent.mm.plugin.appbrand.k6 k6Var = o0Var.f81834b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                ICommLibReader iCommLibReaderL2 = k6Var.l2(false);
                if (iCommLibReaderL2 == null) {
                    zBooleanValue = false;
                } else {
                    Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(iCommLibReaderL2.Uc("gameComponent")));
                    appBrandMenuHeader.F = boolValueOf;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeader", "canShowActivityInfo:%b", boolValueOf);
                    zBooleanValue = appBrandMenuHeader.F.booleanValue();
                }
            }
            if (zBooleanValue) {
                appBrandMenuHeader.E.setVisibility(0);
                View view = appBrandMenuHeader.A;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader", "showActivityInfo", "(Lcom/tencent/mm/protocal/protobuf/ActivityInfo;Lcom/tencent/mm/plugin/appbrand/AppBrandRuntimeWC;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader", "showActivityInfo", "(Lcom/tencent/mm/protocal/protobuf/ActivityInfo;Lcom/tencent/mm/plugin/appbrand/AppBrandRuntimeWC;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) appBrandMenuHeader.f81306t.getLayoutParams();
                layoutParams.bottomMargin = 0;
                appBrandMenuHeader.f81306t.setLayoutParams(layoutParams);
                LinkedList linkedList = new LinkedList();
                z30 z30Var = y1Var.f414823d;
                if (z30Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(z30Var.f415717d)) {
                    linkedList.add(new w0(1, y1Var.f414823d));
                }
                z30 z30Var2 = y1Var.f414824e;
                if (z30Var2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(z30Var2.f415717d)) {
                    linkedList.add(new w0(0, y1Var.f414824e));
                }
                if (!linkedList.isEmpty()) {
                    appBrandMenuHeader.E.setAdapter(new q0(appBrandMenuHeader, linkedList, k6Var));
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(appBrandMenuHeader.f81294e.getContext());
                    linearLayoutManager.Q(1);
                    appBrandMenuHeader.E.setLayoutManager(linearLayoutManager);
                    appBrandMenuHeader.E.setNestedScrollingEnabled(false);
                    appBrandMenuHeader.E.setOverScrollMode(2);
                    return;
                }
            }
        }
        appBrandMenuHeader.E.setVisibility(8);
    }
}
