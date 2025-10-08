package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f81862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f81863e;

    public p0(q0 q0Var, w0 w0Var) {
        this.f81863e = q0Var;
        this.f81862d = w0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f3 f3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7VarG2 = this.f81863e.f81924e.g2();
        if (h7VarG2 != null && (f3Var = h7VarG2.P1) != null) {
            f3Var.d();
        }
        com.tencent.mm.plugin.appbrand.service.c0 service = (com.tencent.mm.plugin.appbrand.service.c0) this.f81863e.f81924e.f70473p;
        w0 w0Var = this.f81862d;
        int i16 = w0Var.f82085a;
        String data = w0Var.f82086b.f415718e;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EventOnGameComponentClick", "dispatch bizType:" + i16 + " data:" + data, null);
        HashMap map = new HashMap();
        map.put("bizType", Integer.valueOf(i16));
        map.put("data", data);
        va vaVar = new va();
        vaVar.t(map);
        vaVar.u(service);
        vaVar.m();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
