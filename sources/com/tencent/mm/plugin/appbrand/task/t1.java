package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.autogen.events.FontSizeChangedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t1 extends com.tencent.mm.sdk.event.n {
    public t1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FontSizeChangedEvent event = (FontSizeChangedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.AppBrand.StaticOnFontSizeChangedEventListener", "FontSizeChangedEvent received, killAllApps", null);
        s0.f83978h.a().r();
        return false;
    }
}
