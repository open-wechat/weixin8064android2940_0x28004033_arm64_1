package com.tencent.mm.plugin.appbrand.luggage.customize;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public class k0 extends r81.i {

    /* renamed from: d, reason: collision with root package name */
    public boolean f80632d = false;

    @Override // se.f
    public boolean a() {
        if (this.f80632d) {
            return true;
        }
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, null, j0.class);
        boolean z16 = iPCBoolean == null ? false : iPCBoolean.f64400d;
        m2.j("MicroMsg.WxaMapViewFactoryWC", "isOverseasUserFromMainTask:%b", Boolean.valueOf(z16));
        this.f80632d = z16;
        return z16;
    }
}
