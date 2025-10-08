package com.tencent.luggage.sdk.jsapi.component;

import com.tencent.mm.plugin.appbrand.jsapi.y;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public class i implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f28875a;

    public i(j jVar) {
        this.f28875a = jVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.y
    public void a() {
        j jVar = this.f28875a;
        jVar.f28877d.t0(this);
        jVar.f28877d.L.k0(new Runnable() { // from class: com.tencent.luggage.sdk.jsapi.component.i$$a
            @Override // java.lang.Runnable
            public final void run() {
                j jVar2 = this.f28876d.f28875a;
                jVar2.f28877d.W1();
                za zaVar = jVar2.f28877d.L;
                if (zaVar != null) {
                    zaVar.setVerticalScrollBarEnabled(true);
                }
            }
        });
    }
}
