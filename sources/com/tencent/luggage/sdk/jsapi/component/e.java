package com.tencent.luggage.sdk.jsapi.component;

import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f28865d;

    public e(f fVar) {
        this.f28865d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f28865d;
        fVar.f28866a.f28873m.f28874a.W1();
        za zaVar = fVar.f28866a.f28873m.f28874a.L;
        if (zaVar != null) {
            zaVar.setVerticalScrollBarEnabled(true);
        }
    }
}
