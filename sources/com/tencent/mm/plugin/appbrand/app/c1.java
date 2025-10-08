package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public final class c1 implements com.tencent.mm.plugin.appbrand.jsapi.auth.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f70694a;

    public c1(com.tencent.mm.ipcinvoker.r rVar) {
        this.f70694a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.b0
    public void a(String str) {
        com.tencent.mm.ipcinvoker.r rVar = this.f70694a;
        if (rVar != null) {
            rVar.a(new IPCString(str));
        }
    }
}
