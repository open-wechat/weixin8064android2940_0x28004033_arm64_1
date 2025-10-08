package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.ui.launcher.LauncherUIRegistry$LauncherUIMoveTaskToBackEvent;

/* loaded from: classes.dex */
public final class md extends com.tencent.mm.sdk.event.n {
    public md() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LauncherUIRegistry$LauncherUIMoveTaskToBackEvent event = (LauncherUIRegistry$LauncherUIMoveTaskToBackEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIMoveTaskToBackGuardLogic", "LauncherUI moveTaskToBack " + event.f195920g + ", invoke onMMTaskToFront", null);
        v9.f85060b.post(ld.f84624d);
        return false;
    }
}
