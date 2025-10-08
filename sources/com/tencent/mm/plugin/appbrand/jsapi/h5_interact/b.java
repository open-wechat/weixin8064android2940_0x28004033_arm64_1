package com.tencent.mm.plugin.appbrand.jsapi.h5_interact;

import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.ipc.i0;

/* loaded from: classes8.dex */
public class b implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f76497d;

    public b(i0 i0Var) {
        this.f76497d = i0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (bVar == r11.b.DESTROYED) {
            MMToClientEvent.B(str, this.f76497d);
        }
    }
}
