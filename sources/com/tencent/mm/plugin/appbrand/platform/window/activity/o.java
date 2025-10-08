package com.tencent.mm.plugin.appbrand.platform.window.activity;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class o implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f82526d = new AtomicBoolean(true);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nb1.m f82527e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f82528f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nb1.l f82529g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f82530h;

    public o(nb1.m mVar, boolean z16, nb1.l lVar, q qVar) {
        this.f82527e = mVar;
        this.f82528f = z16;
        this.f82529g = lVar;
        this.f82530h = qVar;
    }

    public void a(String reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        if (this.f82526d.getAndSet(false)) {
            StringBuilder sb6 = new StringBuilder("requestDeviceOrientation, will invoke outer listener reason:[");
            sb6.append(reason);
            sb6.append("], orientation:");
            nb1.m mVar = this.f82527e;
            sb6.append(mVar);
            sb6.append(" success:");
            boolean z16 = this.f82528f;
            sb6.append(z16);
            m2.j("Luggage.WXA.ActivityWindowOrientationHandlerProxyImpl", sb6.toString(), null);
            nb1.l lVar = this.f82529g;
            if (lVar != null) {
                lVar.a(mVar, z16);
            }
            r0 r0Var = this.f82530h.f82541a;
            if (mVar != null) {
                mVar.name();
            }
            r0Var.getClass();
        }
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((String) obj);
        return oh5.f0.f319900a;
    }
}
