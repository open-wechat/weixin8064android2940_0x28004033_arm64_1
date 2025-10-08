package com.tencent.mm.xwebutil;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes.dex */
final class g0 implements com.tencent.mm.ipcinvoker.k0 {
    private g0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        Bundle bundle = new Bundle();
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            int hostByName = !x8.K0(iPCString.f64406d) ? j1.n().f345592b.f66669d.getHostByName(iPCString.f64406d, arrayList) : 0;
            bundle.putStringArrayList("ipList", arrayList);
            bundle.putInt("result", hostByName);
            m2.j("XWeb.MM.GetHostByNameFromNewTask", "GetHostByNameFromNewTask, result:" + hostByName + ", ipList:" + arrayList, null);
        } catch (Exception e16) {
            m2.n("XWeb.MM.GetHostByNameFromNewTask", e16, "GetHostByNameFromNewTask error", new Object[0]);
        }
        return bundle;
    }
}
