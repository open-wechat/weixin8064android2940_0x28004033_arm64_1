package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import nt0.i2;

/* loaded from: classes12.dex */
public class v implements r0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f75996a;

    /* renamed from: b */
    public final /* synthetic */ boolean f75997b;

    /* renamed from: c */
    public final /* synthetic */ int f75998c;

    public v(x xVar, com.tencent.mm.plugin.appbrand.jsapi.t tVar, boolean z16, int i16) {
        this.f75996a = tVar;
        this.f75997b = z16;
        this.f75998c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.coverview.r0
    public void a(View view, int i16, int i17, int i18, int i19) {
        String strF;
        if (view instanceof WxaScrollView) {
            boolean z16 = this.f75997b;
            com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f75996a;
            i2 i2VarB = tVar.q(z16).b(this.f75998c, false);
            if (i2VarB == null || (strF = i2VarB.f("data", null)) == null) {
                return;
            }
            ViewGroup targetView = ((WxaScrollView) view).getTargetView();
            HashMap map = new HashMap();
            map.put("data", strF);
            map.put("scrollLeft", Integer.valueOf(zc1.z.d(i16)));
            map.put("scrollTop", Integer.valueOf(zc1.z.d(i17)));
            map.put("scrollWidth", Integer.valueOf(zc1.z.d(targetView.getWidth())));
            map.put("scrollHeight", Integer.valueOf(zc1.z.d(targetView.getHeight())));
            q0 q0Var = new q0();
            q0Var.t(map);
            tVar.j(q0Var, null);
        }
    }
}
