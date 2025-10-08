package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class v extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ String f74828d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f74829e;

    public v(String str, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f74828d = str;
        this.f74829e = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void b() {
        Map map = x91.a.f421571d;
        ((ConcurrentHashMap) map).put(this.f74828d, Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "onDestroy, appId:%s", this.f74828d);
        w wVar = new w();
        wVar.f74834f = 2;
        wVar.f74832d = this.f74828d;
        System.currentTimeMillis();
        wVar.a();
        com.tencent.mm.plugin.appbrand.x0.e(this.f74828d, this);
        x.f74837g.remove(this.f74828d);
        d dVar = d.INSTANCE;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74829e;
        String str = this.f74828d;
        dVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioInstanceContext", "removeBufferURLManager", null);
        com.tencent.mm.plugin.appbrand.jsruntime.c1 c1Var = (com.tencent.mm.plugin.appbrand.jsruntime.c1) dVar.f74715e.remove(str);
        com.tencent.mm.plugin.appbrand.jsruntime.d1 d1VarM = ((com.tencent.mm.plugin.appbrand.jsruntime.v) lVar.getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class)).M();
        if (c1Var == null || d1VarM == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.a aVar = (com.tencent.mm.plugin.appbrand.jsruntime.a) d1VarM;
        synchronized (aVar.f79048a) {
            aVar.f79048a.remove(c1Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        String str = this.f74828d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "onPause, appId:%s", str);
        ((ConcurrentHashMap) x91.a.f421571d).put(str, Boolean.FALSE);
        w wVar = new w();
        wVar.f74834f = 1;
        wVar.f74832d = str;
        wVar.c();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        Map map = x91.a.f421571d;
        ((ConcurrentHashMap) map).put(this.f74828d, Boolean.TRUE);
    }
}
