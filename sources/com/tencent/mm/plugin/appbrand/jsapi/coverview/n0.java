package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import nt0.i2;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class n0 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f75982a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f75983b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f75984c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f75985d;

    public n0(o0 o0Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject, int i16) {
        this.f75985d = o0Var;
        this.f75982a = tVar;
        this.f75983b = jSONObject;
        this.f75984c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.coverview.r0
    public void a(View view, int i16, int i17, int i18, int i19) {
        String strF;
        if (view instanceof WxaScrollView) {
            this.f75985d.getClass();
            boolean zOptBoolean = this.f75983b.optBoolean("independent", false);
            com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f75982a;
            i2 i2VarB = tVar.q(zOptBoolean).b(this.f75984c, false);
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
