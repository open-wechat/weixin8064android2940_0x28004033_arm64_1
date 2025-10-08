package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.shell.events.NetFlowEvent;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class gp extends md {
    public gp() {
    }

    private void a() {
        u.a();
        new NetFlowEvent(this.f31852a);
    }

    @Override // com.tencent.mapsdk.internal.md, com.tencent.map.tools.net.processor.ResponseProcessor
    public void onResponse(NetResponse netResponse) {
        super.onResponse(netResponse);
        u.a();
        new NetFlowEvent(this.f31852a);
    }

    private gp(HashMap<String, String> map) {
        super(map);
    }
}
