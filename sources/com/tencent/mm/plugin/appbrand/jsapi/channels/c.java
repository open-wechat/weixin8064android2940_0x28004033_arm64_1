package com.tencent.mm.plugin.appbrand.jsapi.channels;

import org.json.JSONObject;
import pp2.m4;

/* loaded from: classes8.dex */
public final class c implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f75701a;

    public c(e eVar) {
        this.f75701a = eVar;
    }

    @Override // pp2.m4
    public final void a(Object obj) {
        b bVar = EnterFinderResult.CREATOR;
        kotlin.jvm.internal.o.d(obj);
        bVar.getClass();
        com.tencent.mm.protobuf.f fVar = obj instanceof com.tencent.mm.protobuf.f ? (com.tencent.mm.protobuf.f) obj : null;
        Object json = fVar != null ? fVar.toJSON() : null;
        this.f75701a.finishProcess(new EnterFinderResult(0, json instanceof JSONObject ? (JSONObject) json : null));
    }
}
