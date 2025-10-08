package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public class f implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ t8 f74495d;

    /* renamed from: e */
    public final /* synthetic */ i f74496e;

    public f(i iVar, t8 t8Var) {
        this.f74496e = iVar;
        this.f74495d = t8Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (bVar == r11.b.DESTROYED) {
            t8 t8Var = this.f74495d;
            MMToClientEvent.B(t8Var.getAppId(), this.f74496e.f74499i);
            i.f74497m.remove(t8Var.getAppId());
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(t8Var.getAppId()), h.class, null);
        }
    }
}
