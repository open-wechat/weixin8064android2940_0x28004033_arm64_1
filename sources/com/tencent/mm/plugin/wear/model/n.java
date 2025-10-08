package com.tencent.mm.plugin.wear.model;

import nt0.n8;
import wq4.uv6;

/* loaded from: classes10.dex */
public class n extends gh4.d {

    /* renamed from: d, reason: collision with root package name */
    public final uv6 f171405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f171406e;

    public n(o oVar, uv6 uv6Var) {
        this.f171406e = oVar;
        this.f171405d = uv6Var;
    }

    @Override // gh4.d
    public void a() {
        n8.e().a(x31.b.CTRL_INDEX, this.f171406e);
        n8.e().g(new eh4.a(this.f171405d.f412014d, "gh_43f2581f6fd6"));
    }

    @Override // gh4.d
    public String b() {
        return "RegisterDeviceTask";
    }
}
