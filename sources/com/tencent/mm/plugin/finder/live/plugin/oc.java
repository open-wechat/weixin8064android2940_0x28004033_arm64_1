package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class oc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f107714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(wc wcVar) {
        super(0);
        this.f107714d = wcVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_CHARGE_VISITOR_LICENSE_BOOLEAN_SYNC, Boolean.TRUE);
        wc.t1(this.f107714d);
        return oh5.f0.f319900a;
    }
}
