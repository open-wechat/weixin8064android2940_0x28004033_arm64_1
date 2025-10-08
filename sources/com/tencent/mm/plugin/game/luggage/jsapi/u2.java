package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes8.dex */
public class u2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.b f131342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f131343e;

    public u2(z2 z2Var, zc.b bVar, i40.d0 d0Var) {
        this.f131342d = bVar;
        this.f131343e = d0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCLong iPCLong = (IPCLong) obj;
        zc.b bVar = this.f131342d;
        if (iPCLong != null) {
            long j16 = iPCLong.f64405d;
            if (j16 >= 0) {
                i40.d0 d0Var = this.f131343e;
                if (j16 > 0) {
                    d0Var.f266633n = j16;
                }
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443406d, d0Var, new t2(this));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("JsApiOpenLiteApp", "Open LiteApp fail", null);
        bVar.c("fail", null);
    }
}
