package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes7.dex */
public class j3 implements ht4.x0 {
    public j3(l3 l3Var) {
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        try {
            if (!rg0.j1.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.SubCoreExDevice", "onNotifyChange,acc has not ready", null);
            } else if (obj instanceof String) {
                rg0.j1.e().k(new i3(this, obj), 2000L);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SubCoreExDevice", "ap : onNotifyChange exception %s", e16.getMessage());
        }
    }
}
