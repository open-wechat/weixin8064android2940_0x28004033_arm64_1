package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class yb implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ dc f109119d;

    public yb(dc dcVar) {
        this.f109119d = dcVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj;
        StringBuilder sb6 = new StringBuilder("boxChangedObserver, ");
        sb6.append(concurrentHashMap != null ? Integer.valueOf(concurrentHashMap.size()) : null);
        String str = sb6.toString();
        kotlin.jvm.internal.o.g(str, "str");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxPlugin", "liveDataLog ".concat(str), null);
        if (concurrentHashMap == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveBoxPlugin", "getAllBoxInfo is null", null);
            return;
        }
        dc dcVar = this.f109119d;
        boolean z16 = true;
        if (dcVar.f106363v.size() == concurrentHashMap.size()) {
            boolean z17 = false;
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (!dcVar.f106363v.containsKey(entry.getKey()) || !kotlin.jvm.internal.o.b(dcVar.f106363v.get(entry.getKey()), entry.getValue())) {
                    z17 = true;
                }
            }
            z16 = z17;
        }
        dcVar.f106363v.clear();
        dcVar.f106363v.putAll(concurrentHashMap);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxPlugin", "mainFlowLog ".concat("status FINDER_LIVE_UPDATE_BOX_INFO"), null);
            dcVar.f106357p.statusChange(aj0.b.U4, new Bundle());
        }
    }
}
