package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import dl.hi;

/* loaded from: classes15.dex */
public class IPCInvoke_KindaJSInvoke implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Bundle bundle, final r rVar) {
        final KindaJSInvokeEvent kindaJSInvokeEvent = new KindaJSInvokeEvent();
        String string = bundle.getString("jsapiName", "");
        hi hiVar = kindaJSInvokeEvent.f51804g;
        hiVar.f213038c = string;
        hiVar.f213036a = bundle.getInt("jsapi_type", 0);
        hiVar.f213037b = bundle;
        hiVar.f213039d = new Runnable() { // from class: com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke.1
            @Override // java.lang.Runnable
            public void run() {
                rVar.a(kindaJSInvokeEvent.f51805h.f213153a);
            }
        };
        kindaJSInvokeEvent.e();
    }
}
