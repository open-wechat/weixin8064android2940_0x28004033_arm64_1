package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (h.f91283b == null) {
            h.f91283b = new h();
        }
        h.f91283b.a();
        return false;
    }
}
