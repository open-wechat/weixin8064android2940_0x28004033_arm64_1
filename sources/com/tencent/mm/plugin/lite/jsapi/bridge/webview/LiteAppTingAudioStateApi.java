package com.tencent.mm.plugin.lite.jsapi.bridge.webview;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.si;
import f74.a5;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pa0.k3;
import vj.w8;
import zz2.a;
import zz2.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/bridge/webview/LiteAppTingAudioStateApi;", "Lzz2/a;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiteAppTingAudioStateApi extends a {

    /* renamed from: m */
    public static final HashSet f134978m = new HashSet();

    /* renamed from: g */
    public long f134979g;

    /* renamed from: h */
    public final a5 f134980h = new i(this);

    /* renamed from: i */
    public final IListener f134981i;

    public LiteAppTingAudioStateApi() {
        final b0 b0Var = b0.f50648d;
        this.f134981i = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.bridge.webview.LiteAppTingAudioStateApi$liteAppCloseWindowEvent$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                String str = siVar.f214098c;
                LiteAppTingAudioStateApi liteAppTingAudioStateApi = this.f134982d;
                if (!x8.D0(str, liteAppTingAudioStateApi.f134946e.f335424b)) {
                    return false;
                }
                m2.j("LiteAppSetTingAudioStateApi", "unregisterPlayerEventListener appId %s, %d", siVar.f214098c, Long.valueOf(liteAppTingAudioStateApi.f134979g));
                LiteAppTingAudioStateApi.f134978m.remove(Long.valueOf(liteAppTingAudioStateApi.f134979g));
                ((k3) ((w8) n0.c(w8.class))).da(liteAppTingAudioStateApi.f134980h);
                dead();
                return false;
            }
        };
    }

    @Override // zz2.a, qc.b
    public void a(String appId, JSONObject data, boolean z16) {
        o.g(appId, "appId");
        o.g(data, "data");
        super.a(appId, data, z16);
        long j16 = this.f134946e.f335423a;
        this.f134979g = j16;
        HashSet hashSet = f134978m;
        if (hashSet.contains(Long.valueOf(j16))) {
            return;
        }
        m2.j("LiteAppSetTingAudioStateApi", "registerPlayerEventListener %d", Long.valueOf(this.f134979g));
        hashSet.add(Long.valueOf(this.f134979g));
        this.f134981i.alive();
        ((k3) ((w8) n0.c(w8.class))).aa(this.f134980h);
    }
}
