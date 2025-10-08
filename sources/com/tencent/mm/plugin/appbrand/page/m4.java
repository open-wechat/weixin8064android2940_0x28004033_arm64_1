package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.c2$$b;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m4 implements r4 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f81765a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f81766b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f81767c = false;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd f81769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f81770f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f81771g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g3 f81772h;

    public m4(g3 g3Var, String str, qd qdVar, long j16, JSONObject jSONObject) {
        this.f81772h = g3Var;
        this.f81768d = str;
        this.f81769e = qdVar;
        this.f81770f = j16;
        this.f81771g = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void a() {
        if (this.f81766b) {
            return;
        }
        g3 g3Var = this.f81772h;
        AppBrandRuntime appBrandRuntime = g3Var.f81548e;
        qd qdVar = this.f81769e;
        if (appBrandRuntime == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "attempt to proceed but destroyed, url[%s], type[%s]", this.f81768d, qdVar);
            return;
        }
        if (this.f81765a) {
            return;
        }
        g3Var.A(this.f81770f, this.f81768d, this.f81769e, this.f81767c, this.f81771g);
        this.f81765a = true;
        g3 g3Var2 = this.f81772h;
        u4 u4Var = g3Var2.f81566z;
        if (u4Var != null) {
            Objects.requireNonNull(g3Var2.getCurrentPage());
            qd qdVar2 = qd.APP_LAUNCH;
            com.tencent.mm.plugin.appbrand.c2 c2Var = ((c2$$b) u4Var).f72607a;
            if (qdVar2 == qdVar) {
                c2Var.f72605d.I1.b();
            } else {
                c2Var.getClass();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void c(String str, Object obj) {
        this.f81772h.f81564x.a(this.f81770f, str, obj, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void cancel() {
        this.f81766b = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void setAnimationEnabled(boolean z16) {
        this.f81767c = !z16;
    }
}
