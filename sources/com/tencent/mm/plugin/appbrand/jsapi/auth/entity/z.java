package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f75067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f75069f;

    public z(com.tencent.mm.ipcinvoker.r rVar, int i16, int i17) {
        this.f75067d = rVar;
        this.f75068e = i16;
        this.f75069f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ipcinvoker.r rVar = this.f75067d;
        if (rVar != null) {
            rVar.a(new IPCBoolean(this.f75068e == 0 && this.f75069f == 0));
        }
    }
}
