package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class m3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f80793a;

    public m3(h3 h3Var) {
        this.f80793a = h3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h3 h3Var = this.f80793a;
        e65.u.a(h3Var.i("ensureXWebPreLoaded").i(new s3(h3Var)));
        return Boolean.FALSE;
    }
}
