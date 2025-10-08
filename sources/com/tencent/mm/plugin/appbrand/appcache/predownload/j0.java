package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.appbrand.service.j5;
import com.tencent.mm.plugin.appbrand.service.l5;

/* loaded from: classes4.dex */
public final class j0 implements j5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f71456a;

    public j0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f71456a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.j5
    public final void a(l5 l5Var) {
        this.f71456a.a(new IPCInteger(l5Var.ordinal()));
    }
}
