package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public final class ad extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j11.z0 f79627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IPCString f79628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(j11.z0 z0Var, IPCString iPCString) {
        super(0);
        this.f79627d = z0Var;
        this.f79628e = iPCString;
    }

    @Override // di5.a
    public Object invoke() {
        IPCString iPCString = this.f79628e;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str == null) {
            str = "";
        }
        this.f79627d.c(str);
        return oh5.f0.f319900a;
    }
}
