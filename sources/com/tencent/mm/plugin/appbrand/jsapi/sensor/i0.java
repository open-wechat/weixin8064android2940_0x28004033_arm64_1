package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.j2;

/* loaded from: classes8.dex */
public class i0 implements j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f78107a;

    public i0(k0 k0Var) {
        this.f78107a = k0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.j2
    public boolean onAction(Object... objArr) {
        synchronized (this.f78107a.f78119a) {
            if (this.f78107a.f78119a.isEmpty()) {
                return false;
            }
            ((h0) this.f78107a.f78121c).run();
            return true;
        }
    }
}
