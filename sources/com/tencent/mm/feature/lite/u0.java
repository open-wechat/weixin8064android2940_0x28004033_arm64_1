package com.tencent.mm.feature.lite;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f63333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63335f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f63336g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f63337h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f63338i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TextureRegistry f63339m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Map f63340n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f63341o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f63342p;

    public u0(i iVar, boolean z16, long j16, String str, long j17, Context context, ViewGroup viewGroup, TextureRegistry textureRegistry, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f63342p = iVar;
        this.f63333d = z16;
        this.f63334e = j16;
        this.f63335f = str;
        this.f63336g = j17;
        this.f63337h = context;
        this.f63338i = viewGroup;
        this.f63339m = textureRegistry;
        this.f63340n = map;
        this.f63341o = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f63342p.f63247p) {
            if (!this.f63333d) {
                Iterator it = this.f63342p.f63247p.keySet().iterator();
                while (it.hasNext()) {
                    HashMap map = (HashMap) this.f63342p.f63247p.get((Long) it.next());
                    Iterator it5 = map.keySet().iterator();
                    while (it5.hasNext()) {
                        k03.a aVar = (k03.a) map.get(Long.valueOf(((Long) it5.next()).longValue()));
                        if (aVar != null) {
                            aVar.a(false);
                        }
                    }
                }
            }
            if (!this.f63342p.f63247p.containsKey(Long.valueOf(this.f63334e)) && !this.f63333d) {
                m2.j("MicroMsg.LiteAppFeatureService", "LiteAppCamera setCameraComponent appId:%s, appUUid:%d, pageId:%d", this.f63335f, Long.valueOf(this.f63334e), Long.valueOf(this.f63336g));
                k03.a aVar2 = new k03.a(this.f63335f, this.f63334e, this.f63336g, this.f63337h, this.f63338i, this.f63339m, this.f63340n, this.f63341o);
                HashMap map2 = new HashMap();
                map2.put(Long.valueOf(this.f63336g), aVar2);
                this.f63342p.f63247p.put(Long.valueOf(this.f63334e), map2);
            } else if (this.f63342p.f63247p.containsKey(Long.valueOf(this.f63334e))) {
                HashMap map3 = (HashMap) this.f63342p.f63247p.get(Long.valueOf(this.f63334e));
                if (!map3.containsKey(Long.valueOf(this.f63336g)) && !this.f63333d) {
                    m2.j("MicroMsg.LiteAppFeatureService", "LiteAppCamera setCameraComponent appId:%s, appUUid:%d, pageId:%d", this.f63335f, Long.valueOf(this.f63334e), Long.valueOf(this.f63336g));
                    map3.put(Long.valueOf(this.f63336g), new k03.a(this.f63335f, this.f63334e, this.f63336g, this.f63337h, this.f63338i, this.f63339m, this.f63340n, this.f63341o));
                } else if (map3.containsKey(Long.valueOf(this.f63336g))) {
                    m2.j("MicroMsg.LiteAppFeatureService", "LiteAppCamera setCameraComponent resume appId:%s, appUUid:%d, pageId:%d", this.f63335f, Long.valueOf(this.f63334e), Long.valueOf(this.f63336g));
                    ((k03.a) map3.get(Long.valueOf(this.f63336g))).b();
                }
            }
        }
    }
}
