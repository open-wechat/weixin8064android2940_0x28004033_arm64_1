package com.tencent.mm.plugin.appbrand.app;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes8.dex */
class x0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PluginAppBrand", "current not it MM proc", null);
            return null;
        }
        String str = iPCString.f64406d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginAppBrand", "try resolve host %s", str);
        ArrayList arrayList = new ArrayList();
        int iF = com.tencent.mm.network.n.f(str, false, arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginAppBrand", "resolved dnstype %d iplist %s", Integer.valueOf(iF), Arrays.toString(strArr));
        Bundle bundle = new Bundle();
        bundle.putStringArray("NEW_DNS_IP", strArr);
        return bundle;
    }
}
