package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import wd1.a2;
import wd1.g1;

/* loaded from: classes8.dex */
public class h0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f77373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ge.n f77374b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f77375c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchParcel f77378f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f77379g;

    public h0(i0 i0Var, zc1.e0 e0Var, ge.n nVar, String str, String str2, com.tencent.mm.plugin.appbrand.y yVar, LaunchParcel launchParcel) {
        this.f77379g = i0Var;
        this.f77373a = e0Var;
        this.f77374b = nVar;
        this.f77375c = str;
        this.f77376d = str2;
        this.f77377e = yVar;
        this.f77378f = launchParcel;
    }

    @Override // a65.a
    public Object call(Object obj) {
        e65.b bVarC = e65.u.c();
        this.f77373a.f443487a = new da1.k();
        ((da1.k) this.f77373a.f443487a).f209391d = new e0(this);
        da1.k kVar = (da1.k) this.f77373a.f443487a;
        f0 f0Var = new f0(this, bVarC);
        kVar.f209394g = f0Var;
        a2 a2Var = kVar.f209393f;
        if (a2Var != null) {
            ((g1) a2Var).setOnCancelListener(f0Var);
        }
        ((da1.k) this.f77373a.f443487a).b(this.f77374b);
        if (!this.f77379g.d(this.f77377e, this.f77378f, new g0(this, bVarC))) {
            bVarC.c(Boolean.TRUE);
        }
        return Boolean.FALSE;
    }
}
