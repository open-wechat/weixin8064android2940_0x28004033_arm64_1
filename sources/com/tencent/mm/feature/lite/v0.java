package com.tencent.mm.feature.lite;

import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f63343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f63345f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f63346g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f63347h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f63348i;

    public v0(i iVar, long j16, String str, long j17, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f63348i = iVar;
        this.f63343d = j16;
        this.f63344e = str;
        this.f63345f = j17;
        this.f63346g = map;
        this.f63347h = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f63348i.f63247p) {
            if (!this.f63348i.f63247p.containsKey(Long.valueOf(this.f63343d))) {
                if (this.f63347h != null) {
                    HashMap map = new HashMap();
                    map.put("error", "camera has not init");
                    this.f63347h.b(map);
                }
                return;
            }
            m2.j("MicroMsg.LiteAppFeatureService", "LiteAppCamera callCameraMethod %s", this.f63344e);
            HashMap map2 = new HashMap();
            HashMap map3 = (HashMap) this.f63348i.f63247p.get(Long.valueOf(this.f63343d));
            if (this.f63344e.equals("releaseLiteApp")) {
                Iterator it = map3.keySet().iterator();
                while (it.hasNext()) {
                    k03.a aVar = (k03.a) map3.get(Long.valueOf(((Long) it.next()).longValue()));
                    if (aVar != null) {
                        aVar.a(true);
                    }
                }
                map3.clear();
                this.f63348i.f63247p.remove(Long.valueOf(this.f63343d));
            }
            if (map3.containsKey(Long.valueOf(this.f63345f))) {
                k03.a aVar2 = (k03.a) map3.get(Long.valueOf(this.f63345f));
                if (this.f63344e.equals("takePhoto")) {
                    aVar2.d(this.f63346g, this.f63347h);
                } else if (this.f63344e.equals("setZoom")) {
                    aVar2.c(this.f63346g, this.f63347h);
                } else if (this.f63344e.equals(b3.NAME)) {
                    Map map4 = this.f63346g;
                    com.tencent.mm.plugin.lite.api.g gVar = this.f63347h;
                    aVar2.getClass();
                    m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper startRecord", null);
                    k03.b.e().j(map4, gVar);
                } else if (this.f63344e.equals(j3.NAME)) {
                    Map map5 = this.f63346g;
                    com.tencent.mm.plugin.lite.api.g gVar2 = this.f63347h;
                    aVar2.getClass();
                    m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper stopRecord", null);
                    k03.b.e().k(map5, gVar2);
                } else if (this.f63344e.equals("destroyCamera")) {
                    aVar2.a(false);
                    Map map6 = this.f63346g;
                    if (map6 != null && map6.containsKey("releaseSelf")) {
                        map3.remove(Long.valueOf(this.f63345f));
                    }
                } else if (this.f63344e.equals(p41.t0.NAME)) {
                    aVar2.e(this.f63346g);
                } else if (this.f63347h != null) {
                    map2.put("error", "invalid method");
                    this.f63347h.b(map2);
                }
            }
        }
    }
}
