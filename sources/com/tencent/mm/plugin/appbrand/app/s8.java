package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class s8 implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f70920a;

    public s8(com.tencent.mm.ipcinvoker.r rVar) {
        this.f70920a = rVar;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        String str = (String) obj;
        com.tencent.mm.ipcinvoker.r rVar = this.f70920a;
        if (rVar != null) {
            rVar.a(new IPCString(str));
        }
        return Boolean.TRUE;
    }
}
