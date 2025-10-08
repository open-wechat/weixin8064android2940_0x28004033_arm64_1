package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ji implements aa0.v {

    /* renamed from: a */
    public final /* synthetic */ ki f107085a;

    public ji(ki kiVar) {
        this.f107085a = kiVar;
    }

    @Override // aa0.w
    public void a(String action, JSONObject params) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(params, "params");
        ki kiVar = this.f107085a;
        com.tencent.mm.sdk.platformtools.m2.j(kiVar.f107178h, "finderLiveCallback action:".concat(action), null);
        if (kotlin.jvm.internal.o.b(action, "dynamicCardServerLost")) {
            ah0.v.V(new ii(kiVar));
        }
    }
}
