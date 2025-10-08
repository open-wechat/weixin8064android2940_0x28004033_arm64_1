package com.tencent.mm.plugin.finder.profile;

import g32.c2;

/* loaded from: classes2.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f116486d;

    /* renamed from: e */
    public final /* synthetic */ String f116487e;

    /* renamed from: f */
    public final /* synthetic */ w f116488f;

    /* renamed from: g */
    public final /* synthetic */ long f116489g;

    public t(String str, String str2, w wVar, long j16) {
        this.f116486d = str;
        this.f116487e = str2;
        this.f116488f = wVar;
        this.f116489g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new c2(this.f116486d, this.f116487e).j().K(new s(this.f116488f, this.f116489g));
    }
}
