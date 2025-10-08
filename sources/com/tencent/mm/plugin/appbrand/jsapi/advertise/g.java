package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.service.c0;
import ue.k;

/* loaded from: classes.dex */
public final class g implements k {

    /* renamed from: a */
    public final /* synthetic */ c0 f74315a;

    /* renamed from: b */
    public final /* synthetic */ int f74316b;

    /* renamed from: c */
    public final /* synthetic */ h f74317c;

    public g(c0 c0Var, int i16, h hVar) {
        this.f74315a = c0Var;
        this.f74316b = i16;
        this.f74317c = hVar;
    }

    @Override // ue.k
    public final void onResult(int i16, Intent intent) {
        this.f74315a.a(this.f74316b, this.f74317c.o("ok"));
    }
}
