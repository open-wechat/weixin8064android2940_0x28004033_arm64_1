package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.l;
import pp2.m4;

/* loaded from: classes.dex */
public final class c implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f75725a;

    public c(d dVar) {
        this.f75725a = dVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        m2.j("JsApiOpenChannelsActivityMB", "onCallback, ret:" + obj, null);
        l lVar = obj instanceof l ? (l) obj : null;
        d dVar = this.f75725a;
        if (lVar != null) {
            Object obj2 = lVar.f319907d;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            dVar.finishProcess(new JsApiOpenChannelsActivityMB$EnterChannelActivityResult(num != null ? num.intValue() : 0));
        }
        dVar.finishProcess(new JsApiOpenChannelsActivityMB$EnterChannelActivityResult(0));
    }
}
