package com.tencent.mm.plugin.webview.stub;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import com.tencent.mm.autogen.events.OnEnterFinderFullscreenEvent;
import com.tencent.mm.autogen.events.OnExitFinderFullscreenEvent;
import com.tencent.mm.autogen.events.OnFinderFeedInfoUpdatedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.autogen.events.WebViewImagePreviewPositionChangedEvent;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.webview.model.x5;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;
import dl.q20;
import dl.qm;
import gx.v1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import rg0.j1;
import vt2.w1;
import xb0.d4;
import yb0.k3;

/* loaded from: classes9.dex */
public class WebViewStubService extends Service implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int B = 0;
    public final IListener A;

    /* renamed from: d */
    public final SparseArray f173427d = new SparseArray();

    /* renamed from: e */
    public final t0 f173428e = new s(this);

    /* renamed from: f */
    public Map f173429f;

    /* renamed from: g */
    public final IListener f173430g;

    /* renamed from: h */
    public final IListener f173431h;

    /* renamed from: i */
    public final List f173432i;

    /* renamed from: m */
    public int f173433m;

    /* renamed from: n */
    public q3 f173434n;

    /* renamed from: o */
    public g1 f173435o;

    /* renamed from: p */
    public com.tencent.mm.plugin.webview.model.m0 f173436p;

    /* renamed from: q */
    public com.tencent.mm.plugin.webview.model.k0 f173437q;

    /* renamed from: r */
    public com.tencent.mm.plugin.webview.model.l0 f173438r;

    /* renamed from: s */
    public com.tencent.mm.network.s0 f173439s;

    /* renamed from: t */
    public l44.g0 f173440t;

    /* renamed from: u */
    public w1 f173441u;

    /* renamed from: v */
    public final Set f173442v;

    /* renamed from: w */
    public int f173443w;

    /* renamed from: x */
    public final IListener f173444x;

    /* renamed from: y */
    public final IListener f173445y;

    /* renamed from: z */
    public final IListener f173446z;

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebViewStubService$2 */
    public class AnonymousClass2 extends IListener<RecogQBarOfImageFileResultEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewStubService webViewStubService;
            Map map;
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            if ((recogQBarOfImageFileResultEvent instanceof RecogQBarOfImageFileResultEvent) && ((map = (webViewStubService = WebViewStubService.this).f173429f) == null || map.containsKey(recogQBarOfImageFileResultEvent.f52010g.f212846a))) {
                Map map2 = webViewStubService.f173429f;
                if (map2 != null) {
                    map2.remove(recogQBarOfImageFileResultEvent.f52010g.f212846a);
                }
                i6 i6Var = i6.f181266a;
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                try {
                    Iterator it = ((ArrayList) webViewStubService.f173432i).iterator();
                    while (it.hasNext()) {
                        WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                        int i16 = webViewStubCallbackWrapper.f173738e;
                        if (WebViewStubService.b(webViewStubService, webViewStubCallbackWrapper)) {
                            webViewStubCallbackWrapper.f173737d.R2(recogQBarOfImageFileResultEvent.f52010g.f212846a, strD, iB, iC);
                        }
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebViewStubService", e16, "", new Object[0]);
                }
                w6.h(recogQBarOfImageFileResultEvent.f52010g.f212846a);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebViewStubService$3 */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 extends IListener<RecogQBarOfImageFileFailedEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1700407223;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
            WebViewStubService webViewStubService = WebViewStubService.this;
            Map map = webViewStubService.f173429f;
            if (map != null && !map.containsKey(recogQBarOfImageFileFailedEvent.f52009g.f212733a)) {
                return false;
            }
            Map map2 = webViewStubService.f173429f;
            if (map2 != null) {
                map2.remove(recogQBarOfImageFileFailedEvent.f52009g.f212733a);
            }
            m2.s("MicroMsg.WebViewStubService", "delete qb recog fail: %s", recogQBarOfImageFileFailedEvent.f52009g.f212733a);
            w6.h(recogQBarOfImageFileFailedEvent.f52009g.f212733a);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebViewStubService$4 */
    /* loaded from: classes2.dex */
    public class AnonymousClass4 extends IListener<OnFinderFeedInfoUpdatedEvent> {
        public AnonymousClass4(WebViewStubService webViewStubService, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1121981664;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            OnFinderFeedInfoUpdatedEvent onFinderFeedInfoUpdatedEvent = (OnFinderFeedInfoUpdatedEvent) iEvent;
            String str = onFinderFeedInfoUpdatedEvent.f51917g.f213927a;
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
            Bundle bundle = new Bundle();
            qm qmVar = onFinderFeedInfoUpdatedEvent.f51917g;
            bundle.putString("localFeedId", qmVar.f213927a);
            bundle.putBoolean("isLike", qmVar.f213928b);
            bundle.putBoolean("isFav", qmVar.f213930d);
            bundle.putInt("likeCount", qmVar.f213929c);
            bundle.putInt("favCount", qmVar.f213931e);
            bVar.b(bundle);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebViewStubService$5 */
    /* loaded from: classes2.dex */
    public class AnonymousClass5 extends IListener<OnExitFinderFullscreenEvent> {
        public AnonymousClass5(WebViewStubService webViewStubService, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1342273228;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            m2.j("MicroMsg.WebViewStubService", "onExitFinderFullscreenEvent", null);
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.d(2, (OnExitFinderFullscreenEvent) iEvent);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebViewStubService$6 */
    /* loaded from: classes2.dex */
    public class AnonymousClass6 extends IListener<OnEnterFinderFullscreenEvent> {
        public AnonymousClass6(WebViewStubService webViewStubService, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -97019376;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            m2.j("MicroMsg.WebViewStubService", "onEnterFinderFullscreenEvent", null);
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.d(1, (OnEnterFinderFullscreenEvent) iEvent);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.stub.WebViewStubService$7 */
    public class AnonymousClass7 extends IListener<WebViewImagePreviewPositionChangedEvent> {
        public AnonymousClass7(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 193090981;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewImagePreviewPositionChangedEvent webViewImagePreviewPositionChangedEvent = (WebViewImagePreviewPositionChangedEvent) iEvent;
            Integer numValueOf = Integer.valueOf(webViewImagePreviewPositionChangedEvent.f52331g.f213893b);
            q20 q20Var = webViewImagePreviewPositionChangedEvent.f52331g;
            m2.j("MicroMsg.WebViewStubService", "onImagePreviewPositionChanged pos: %s, webViewId: %s", numValueOf, Integer.valueOf(q20Var.f213892a));
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("key_webview_id", q20Var.f213892a);
                bundle.putInt("key_image_pos", q20Var.f213893b);
                Iterator it = ((ArrayList) WebViewStubService.this.f173432i).iterator();
                while (it.hasNext()) {
                    ((WebViewStubCallbackWrapper) it.next()).f173737d.callback(121003, bundle);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebViewStubService", e16, "onImagePreviewPositionChanged exception", new Object[0]);
            }
            return false;
        }
    }

    public WebViewStubService() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f173430g = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubService.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewStubService webViewStubService;
                Map map;
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                if ((recogQBarOfImageFileResultEvent instanceof RecogQBarOfImageFileResultEvent) && ((map = (webViewStubService = WebViewStubService.this).f173429f) == null || map.containsKey(recogQBarOfImageFileResultEvent.f52010g.f212846a))) {
                    Map map2 = webViewStubService.f173429f;
                    if (map2 != null) {
                        map2.remove(recogQBarOfImageFileResultEvent.f52010g.f212846a);
                    }
                    i6 i6Var = i6.f181266a;
                    String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                    int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                    int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                    try {
                        Iterator it = ((ArrayList) webViewStubService.f173432i).iterator();
                        while (it.hasNext()) {
                            WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                            int i16 = webViewStubCallbackWrapper.f173738e;
                            if (WebViewStubService.b(webViewStubService, webViewStubCallbackWrapper)) {
                                webViewStubCallbackWrapper.f173737d.R2(recogQBarOfImageFileResultEvent.f52010g.f212846a, strD, iB, iC);
                            }
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.WebViewStubService", e16, "", new Object[0]);
                    }
                    w6.h(recogQBarOfImageFileResultEvent.f52010g.f212846a);
                }
                return false;
            }
        };
        this.f173431h = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var2) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubService.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                WebViewStubService webViewStubService = WebViewStubService.this;
                Map map = webViewStubService.f173429f;
                if (map != null && !map.containsKey(recogQBarOfImageFileFailedEvent.f52009g.f212733a)) {
                    return false;
                }
                Map map2 = webViewStubService.f173429f;
                if (map2 != null) {
                    map2.remove(recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                }
                m2.s("MicroMsg.WebViewStubService", "delete qb recog fail: %s", recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                w6.h(recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                return false;
            }
        };
        this.f173432i = new ArrayList();
        this.f173433m = 0;
        this.f173442v = new HashSet();
        this.f173443w = -1;
        this.f173444x = new IListener<OnFinderFeedInfoUpdatedEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubService.4
            public AnonymousClass4(WebViewStubService this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1121981664;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnFinderFeedInfoUpdatedEvent onFinderFeedInfoUpdatedEvent = (OnFinderFeedInfoUpdatedEvent) iEvent;
                String str = onFinderFeedInfoUpdatedEvent.f51917g.f213927a;
                ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
                com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
                Bundle bundle = new Bundle();
                qm qmVar = onFinderFeedInfoUpdatedEvent.f51917g;
                bundle.putString("localFeedId", qmVar.f213927a);
                bundle.putBoolean("isLike", qmVar.f213928b);
                bundle.putBoolean("isFav", qmVar.f213930d);
                bundle.putInt("likeCount", qmVar.f213929c);
                bundle.putInt("favCount", qmVar.f213931e);
                bVar.b(bundle);
                return false;
            }
        };
        this.f173445y = new IListener<OnExitFinderFullscreenEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubService.5
            public AnonymousClass5(WebViewStubService this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1342273228;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.WebViewStubService", "onExitFinderFullscreenEvent", null);
                ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
                com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.d(2, (OnExitFinderFullscreenEvent) iEvent);
                return false;
            }
        };
        this.f173446z = new IListener<OnEnterFinderFullscreenEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubService.6
            public AnonymousClass6(WebViewStubService this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -97019376;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.WebViewStubService", "onEnterFinderFullscreenEvent", null);
                ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
                com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a.d(1, (OnEnterFinderFullscreenEvent) iEvent);
                return false;
            }
        };
        this.A = new IListener<WebViewImagePreviewPositionChangedEvent>(b0Var2) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubService.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 193090981;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewImagePreviewPositionChangedEvent webViewImagePreviewPositionChangedEvent = (WebViewImagePreviewPositionChangedEvent) iEvent;
                Integer numValueOf = Integer.valueOf(webViewImagePreviewPositionChangedEvent.f52331g.f213893b);
                q20 q20Var = webViewImagePreviewPositionChangedEvent.f52331g;
                m2.j("MicroMsg.WebViewStubService", "onImagePreviewPositionChanged pos: %s, webViewId: %s", numValueOf, Integer.valueOf(q20Var.f213892a));
                try {
                    Bundle bundle = new Bundle();
                    bundle.putInt("key_webview_id", q20Var.f213892a);
                    bundle.putInt("key_image_pos", q20Var.f213893b);
                    Iterator it = ((ArrayList) WebViewStubService.this.f173432i).iterator();
                    while (it.hasNext()) {
                        ((WebViewStubCallbackWrapper) it.next()).f173737d.callback(121003, bundle);
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebViewStubService", e16, "onImagePreviewPositionChanged exception", new Object[0]);
                }
                return false;
            }
        };
    }

    public static void a(WebViewStubService webViewStubService, int i16, Bundle bundle, int i17) {
        z0 z0Var;
        Iterator it = ((ArrayList) webViewStubService.f173432i).iterator();
        WebViewStubCallbackWrapper webViewStubCallbackWrapper = null;
        while (it.hasNext()) {
            WebViewStubCallbackWrapper webViewStubCallbackWrapper2 = (WebViewStubCallbackWrapper) it.next();
            if (webViewStubCallbackWrapper2 != null && webViewStubCallbackWrapper2.f173738e == i17) {
                webViewStubCallbackWrapper = webViewStubCallbackWrapper2;
            }
        }
        if (webViewStubCallbackWrapper == null || (z0Var = webViewStubCallbackWrapper.f173737d) == null) {
            return;
        }
        Intent intent = new Intent(webViewStubService, (Class<?>) WebViewStubProxyUI.class);
        intent.putExtras(bundle);
        intent.putExtra("proxyui_action_code_key", i16);
        intent.putExtra("webview_stub_callbacker_key", webViewStubCallbackWrapper);
        intent.putExtra("webview_binder_id", i17);
        intent.putExtra("screen_orientation", webViewStubService.f173443w);
        intent.addFlags(268435456);
        com.tencent.mm.plugin.webview.ui.tools.z0.e(intent.getExtras(), "webview", ".stub.WebViewStubProxyUI", z0Var, new i0(webViewStubService, intent));
    }

    public static boolean b(WebViewStubService webViewStubService, WebViewStubCallbackWrapper webViewStubCallbackWrapper) {
        webViewStubService.getClass();
        if (webViewStubCallbackWrapper == null) {
            return false;
        }
        IBinder iBinderAsBinder = webViewStubCallbackWrapper.f173737d.asBinder();
        return iBinderAsBinder.isBinderAlive() && iBinderAsBinder.pingBinder();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m2.j("MicroMsg.WebViewStubService", "WebViewStubService onBind", null);
        return this.f173428e;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.WebViewStubService", "WebViewStubService onCreate", null);
        this.f173434n = new q3();
        this.f173435o = new k0(this);
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(this.f173435o);
        this.f173436p = new l0(this);
        this.f173444x.alive();
        this.f173437q = new c0(this);
        this.f173445y.alive();
        this.f173446z.alive();
        this.f173438r = new d0(this);
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
        com.tencent.mm.plugin.webview.model.k0 listener = this.f173437q;
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176796b;
        synchronized (arrayList) {
            arrayList.size();
            arrayList.add(listener);
        }
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        bVar.a(this.f173438r);
        this.A.alive();
        this.f173439s = new e0(this);
        j1.n().a(this.f173439s);
        this.f173440t = new f0(this);
        ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(this.f173440t);
        if (j1.a() && com.tencent.mm.plugin.webview.modeltools.z.Ia() != null) {
            com.tencent.mm.plugin.webview.modeltools.z.Ia().b(this.f173436p);
        }
        g0 g0Var = new g0(this);
        this.f173441u = g0Var;
        vt2.s0.f386111a.add(g0Var);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.WebViewStubService", "WebViewStubService onDestroy", null);
        super.onDestroy();
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().s(this.f173435o);
        if (j1.a()) {
            com.tencent.mm.plugin.webview.model.d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
            com.tencent.mm.plugin.webview.model.m0 m0Var = this.f173436p;
            CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172796e;
            if (copyOnWriteArraySet != null && m0Var != null) {
                copyOnWriteArraySet.remove(m0Var);
            }
        }
        j1.n().d(this.f173439s);
        ((l44.a0) bv4.n0.c(l44.a0.class)).Bc(this.f173440t);
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
        com.tencent.mm.plugin.webview.model.k0 listener = this.f173437q;
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176796b;
        synchronized (arrayList) {
            arrayList.remove(listener);
        }
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        com.tencent.mm.plugin.webview.model.l0 listener2 = this.f173438r;
        kotlin.jvm.internal.o.g(listener2, "listener");
        ArrayList arrayList2 = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176797c;
        synchronized (arrayList2) {
            arrayList2.remove(listener2);
        }
        this.f173444x.dead();
        this.f173445y.dead();
        this.f173446z.dead();
        this.A.dead();
        this.f173439s = null;
        this.f173435o = null;
        this.f173440t = null;
        ((ArrayList) this.f173432i).clear();
        w1 w1Var = this.f173441u;
        if (w1Var != null) {
            vt2.s0.f386111a.remove(w1Var);
        } else {
            LinkedList linkedList = vt2.s0.f386111a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0327 A[Catch: Exception -> 0x0366, TryCatch #4 {Exception -> 0x0366, blocks: (B:302:0x0323, B:304:0x0327, B:306:0x032f, B:307:0x0335, B:309:0x033b, B:311:0x0343, B:314:0x0348), top: B:381:0x0323 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x033b A[Catch: Exception -> 0x0366, TryCatch #4 {Exception -> 0x0366, blocks: (B:302:0x0323, B:304:0x0327, B:306:0x032f, B:307:0x0335, B:309:0x033b, B:311:0x0343, B:314:0x0348), top: B:381:0x0323 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x044b  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r18, int r19, java.lang.String r20, com.tencent.mm.modelbase.n1 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1192
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.stub.WebViewStubService.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        SparseArray sparseArray;
        m2.j("MicroMsg.WebViewStubService", "WebViewStubService onUnbind", null);
        SparseArray sparseArray2 = h8.f175054a;
        m2.j("MicroMsg.MsgHandlerHolder", "detach", null);
        synchronized (h8.class) {
            int i16 = 0;
            while (true) {
                sparseArray = h8.f175054a;
                if (i16 >= sparseArray.size()) {
                    break;
                }
                sparseArray.keyAt(i16);
                i16++;
            }
            sparseArray.clear();
        }
        if (h8.f175055b != null) {
            h8.f175055b = null;
        }
        ((HashMap) x5.f173136a).clear();
        return super.onUnbind(intent);
    }
}
