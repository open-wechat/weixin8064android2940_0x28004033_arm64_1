package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q0 implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.ipc.i0 f72471d;

    public q0(com.tencent.mm.plugin.appbrand.ipc.i0 i0Var) {
        this.f72471d = i0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (bVar == r11.b.DESTROYED) {
            MMToClientEvent.B(str, this.f72471d);
            m2.j("MicroMsg.AppBrand.AppBrandOnBackgroundFetchDataEvent", "app stop listening background fetched data event, appId:%s", str);
        }
    }
}
