package com.tencent.mm.plugin.appbrand.profile;

import android.os.Looper;
import com.tencent.luggage.sdk.jsapi.component.service.z;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import vj.z6;
import wk5.n0;

/* loaded from: classes8.dex */
public final class v extends o {

    /* renamed from: o, reason: collision with root package name */
    public final String f82611o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f82612p;

    /* renamed from: q, reason: collision with root package name */
    public final q f82613q;

    /* renamed from: r, reason: collision with root package name */
    public e4 f82614r;

    /* renamed from: s, reason: collision with root package name */
    public final e f82615s;

    public v() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = x8.f182599a;
        this.f82611o = new SimpleDateFormat("HH:mm:ss").format(new Date(jCurrentTimeMillis));
        this.f82612p = oh5.h.a(new p(this));
        this.f82613q = new q(this);
        this.f82615s = new u();
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o, com.tencent.mm.plugin.appbrand.profile.d
    public String Q0() {
        e4 e4Var = this.f82614r;
        if (e4Var != null) {
            e4Var.d();
        }
        return super.Q0();
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o
    public void a(t8 t8Var) {
        z zVar;
        com.tencent.luggage.sdk.jsapi.component.service.e eVarN;
        StringBuilder sb6 = new StringBuilder("init isEnable:");
        boolean z16 = this.f82599d;
        sb6.append(z16);
        sb6.append(" service:");
        sb6.append(t8Var);
        m2.j("Luggage.LuggageProfileManager", sb6.toString(), null);
        if (z16 && t8Var != null) {
            uc.f.e(d.class, this);
            this.f82600e = t8Var;
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = t8Var.getF139120e();
            if (f139120e != null) {
                f139120e.addJavascriptInterface(new w(this), "ProfileGlobal");
            }
            kotlin.jvm.internal.o.d(f139120e);
            t8 t8Var2 = this.f82600e;
            com.tencent.luggage.sdk.jsapi.component.service.x xVar = t8Var2 instanceof com.tencent.luggage.sdk.jsapi.component.service.x ? (com.tencent.luggage.sdk.jsapi.component.service.x) t8Var2 : null;
            this.f82601f = (xVar == null || (zVar = xVar.L) == null || (eVarN = zVar.N()) == null) ? null : eVarN.f28912a;
            m2.j("Luggage.LuggageProfileManager", "installCommonBindingJni waService:" + this.f82600e + " inspectorAccessible:" + this.f82601f, null);
            ((f0) f139120e.r0(f0.class)).v0(new k(this, (l0) f139120e.r0(l0.class)));
            com.tencent.mm.plugin.appbrand.jsruntime.u uVarR0 = f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class);
            kotlin.jvm.internal.o.f(uVarR0, "getAddon(...)");
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) uVarR0).r(new l(this));
        }
        if (z16) {
            z6 z6Var = (z6) ((oh5.n) this.f82612p).getValue();
            kotlin.jvm.internal.o.d(z6Var);
            ((es1.k) z6Var).da(this.f82613q);
            this.f82614r = new e4(Looper.getMainLooper(), (d4) new s(this), true);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o
    public void b(String msg) {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        kotlin.jvm.internal.o.g(msg, "msg");
        e eVar = this.f82615s;
        boolean z16 = false;
        if (eVar != null) {
            u uVar = (u) eVar;
            JSONObject jSONObject = new JSONObject(msg);
            String strOptString = jSONObject.optString(oa.b.METHOD, "");
            int iOptInt = jSONObject.optInt(gl.d4.COL_ID, 0);
            kotlin.jvm.internal.o.d(strOptString);
            if (n0.y(strOptString, "HeapProfiler", false) || uVar.f82610a.contains(Integer.valueOf(iOptInt))) {
                z16 = true;
            }
        }
        if (z16) {
            this.f82613q.c(msg);
            return;
        }
        if (this.f82599d) {
            String str = String.format(Locale.ENGLISH, "ProfileGlobal.onInspectMessage('%s')", Arrays.copyOf(new Object[]{w2.a(msg)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            t8 t8Var = this.f82600e;
            if (t8Var == null || (f139120e = t8Var.getF139120e()) == null) {
                return;
            }
            f139120e.evaluateJavascript(str, new m(msg));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o
    public void d() {
        super.d();
        z6 z6Var = (z6) ((oh5.n) this.f82612p).getValue();
        kotlin.jvm.internal.o.d(z6Var);
        ((es1.k) z6Var).fa(this.f82613q);
        e4 e4Var = this.f82614r;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.b
    public void s(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f82613q.c(data);
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o, com.tencent.mm.plugin.appbrand.profile.d
    public void y() {
        super.y();
        e4 e4Var = this.f82614r;
        if (e4Var != null) {
            e4Var.c(500L, 500L);
        }
    }
}
