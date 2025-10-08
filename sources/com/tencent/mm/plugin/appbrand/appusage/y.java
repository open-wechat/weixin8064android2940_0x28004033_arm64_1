package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/plugin/appbrand/appusage/AppIdentity;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class y<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y f72247a = new y();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        boolean zN1;
        AppIdentity appIdentity = (AppIdentity) obj;
        if (!rg0.j1.a() || appIdentity == null) {
            zN1 = false;
        } else {
            a0 a0Var = b0.f71984a;
            zN1 = ((y5) bv4.n0.c(y5.class)).N1(appIdentity.f71952d, appIdentity.f71953e);
        }
        return new IPCBoolean(zN1);
    }
}
