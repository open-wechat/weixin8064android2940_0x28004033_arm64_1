package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.util.ArraySet;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;

@ve0.a
/* loaded from: classes8.dex */
class c implements com.tencent.mm.ipcinvoker.i<IPCVoid, IPCBoolean> {
    private c() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean zIsEmpty;
        a aVar = k0.f73476b;
        synchronized (aVar) {
            zIsEmpty = ((ArraySet) aVar.f73437b).isEmpty();
        }
        rVar.a(new IPCBoolean(zIsEmpty));
    }
}
