package com.tencent.mm.plugin.appbrand.extendplugin;

import android.content.Context;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import h81.k;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b implements ze.f {

    /* renamed from: a */
    public final int f73598a;

    /* renamed from: b */
    public final JSONObject f73599b;

    /* renamed from: c */
    public final j0 f73600c;

    /* renamed from: d */
    public final WeakReference f73601d;

    /* renamed from: e */
    public final String f73602e;

    /* renamed from: f */
    public x f73603f;

    /* renamed from: g */
    public v f73604g;

    /* renamed from: h */
    public w f73605h;

    public b(int i16, JSONObject jSONObject, l lVar, j0 j0Var) {
        this.f73598a = i16;
        this.f73599b = jSONObject;
        this.f73601d = new WeakReference(lVar);
        this.f73600c = j0Var;
        this.f73602e = lVar.getAppId();
    }

    @Override // ze.f
    public JSONObject a() {
        JSONObject jSONObject = this.f73599b;
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    @Override // ze.f
    public String b(f51.d dVar, Map map) {
        j0 j0Var;
        l lVar = (l) this.f73601d.get();
        if (lVar != null && (j0Var = this.f73600c) != null) {
            lVar.a(this.f73598a, j0Var.p(null, dVar, map));
        }
        return null;
    }

    @Override // ze.f
    public void c(ze.e eVar) {
    }

    @Override // ze.f
    public void d() {
        l lVar = (l) this.f73601d.get();
        if (lVar instanceof t) {
            m2.j("MicroMsg.AppBrand.AppBrandInvokeContext", "removeLifecycleListener", null);
            t tVar = (t) lVar;
            x xVar = this.f73603f;
            if (xVar != null) {
                tVar.l(xVar);
                this.f73603f = null;
            }
            v vVar = this.f73604g;
            if (vVar != null) {
                tVar.r(vVar);
                this.f73604g = null;
            }
            w wVar = this.f73605h;
            if (wVar != null) {
                tVar.n(wVar);
                this.f73605h = null;
            }
        }
    }

    @Override // ze.f
    public String e(String str) {
        j0 j0Var;
        l lVar = (l) this.f73601d.get();
        if (lVar == null || (j0Var = this.f73600c) == null) {
            return null;
        }
        lVar.a(this.f73598a, j0Var.o(str));
        return null;
    }

    @Override // ze.f
    public String f(String str, Map map) {
        j0 j0Var;
        l lVar = (l) this.f73601d.get();
        if (lVar == null || (j0Var = this.f73600c) == null) {
            return null;
        }
        lVar.a(this.f73598a, j0Var.r(str, map));
        return null;
    }

    @Override // ze.f
    public boolean g() {
        return this.f73600c instanceof z0;
    }

    @Override // ze.f
    public String getAppId() {
        return this.f73602e;
    }

    @Override // ze.f
    public Context getContext() {
        l lVar = (l) this.f73601d.get();
        if (lVar != null) {
            return lVar.getF139119d();
        }
        return null;
    }

    @Override // ze.f
    public String h(f51.d dVar) {
        j0 j0Var;
        l lVar = (l) this.f73601d.get();
        if (lVar != null && (j0Var = this.f73600c) != null) {
            lVar.a(this.f73598a, j0Var.q(null, dVar, null));
        }
        return null;
    }

    @Override // ze.f
    public boolean i() {
        return this.f73600c instanceof k;
    }

    @Override // ze.f
    public String j() {
        j0 j0Var = this.f73600c;
        if (j0Var != null) {
            return j0Var.k();
        }
        return null;
    }

    @Override // ze.f
    public String k(String str, f51.d dVar) {
        j0 j0Var;
        l lVar = (l) this.f73601d.get();
        if (lVar != null && (j0Var = this.f73600c) != null) {
            lVar.a(this.f73598a, j0Var.q(str, dVar, null));
        }
        return null;
    }

    @Override // ze.f
    public l l() {
        return (l) this.f73601d.get();
    }

    @Override // ze.f
    public void m(final ze.e eVar) {
        final l lVar = (l) this.f73601d.get();
        if (!(lVar instanceof t)) {
            final y lifecycleOwner = lVar.getLifecycleOwner();
            if (lifecycleOwner != null) {
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.extendplugin.b$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b bVar = this.f73606d;
                        bVar.getClass();
                        lifecycleOwner.getLifecycle().a(new androidx.lifecycle.x(bVar, eVar, lVar) { // from class: com.tencent.mm.plugin.appbrand.extendplugin.AppBrandInvokeContext$4

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ ze.e f73596d;

                            /* renamed from: e, reason: collision with root package name */
                            public final /* synthetic */ l f73597e;

                            {
                                this.f73596d = eVar;
                                this.f73597e = lVar;
                            }

                            @l0(m.ON_DESTROY)
                            public void onDestroyed() {
                                ze.e eVar2 = this.f73596d;
                                if (eVar2 != null) {
                                    eVar2.onDestroy();
                                }
                            }

                            @l0(m.ON_PAUSE)
                            public void onPaused() {
                                ze.e eVar2 = this.f73596d;
                                if (eVar2 != null) {
                                    eVar2.a(h81.h.b(this.f73597e.getAppId()));
                                }
                            }

                            @l0(m.ON_RESUME)
                            public void onResumed() {
                                ze.e eVar2 = this.f73596d;
                                if (eVar2 != null) {
                                    eVar2.b();
                                }
                            }
                        });
                    }
                };
                if (x3.e()) {
                    runnable.run();
                    return;
                } else {
                    x3.h(runnable);
                    return;
                }
            }
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandInvokeContext", "addLifecycleListener", null);
        t tVar = (t) lVar;
        c cVar = new c(this, eVar);
        this.f73603f = cVar;
        this.f73604g = new d(this, eVar, lVar);
        this.f73605h = new e(this, eVar);
        tVar.A(cVar);
        tVar.x(this.f73604g);
        tVar.f(this.f73605h);
    }
}
