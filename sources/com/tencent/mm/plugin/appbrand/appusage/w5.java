package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appusage/w5;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class w5 implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f72215a = "AppBrandAutoPullGuideLogic";

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        boolean z16 = d.f72003c;
        String str = this.f72215a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "switch=false", null);
            return new IPCInteger(-1);
        }
        if (iPCString == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "data is null", null);
            return new IPCInteger(-1);
        }
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "accHasReady false", null);
            return new IPCInteger(-1);
        }
        boolean zCompareAndSet = e.f72012a.compareAndSet(true, false);
        com.tencent.mm.sdk.platformtools.m2.s(str, "UsedWeAppQueryAndMarkUsedCall shouldShowGuide:" + (zCompareAndSet ? 1 : 0), null);
        return new IPCInteger(zCompareAndSet ? 1 : 0);
    }
}
