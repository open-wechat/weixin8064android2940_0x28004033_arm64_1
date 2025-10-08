package tk4;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import com.tencent.mm.plugin.webview.webcompt.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.y2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import tk4.q;
import yb0.k3;

/* loaded from: classes14.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public d f365273b;

    /* renamed from: c, reason: collision with root package name */
    public z0 f365274c;

    /* renamed from: d, reason: collision with root package name */
    public double f365275d;

    /* renamed from: e, reason: collision with root package name */
    public int f365276e;

    /* renamed from: f, reason: collision with root package name */
    public e4 f365277f;

    /* renamed from: g, reason: collision with root package name */
    public int f365278g;

    /* renamed from: h, reason: collision with root package name */
    public JSONObject f365279h;

    /* renamed from: j, reason: collision with root package name */
    public int f365281j;

    /* renamed from: l, reason: collision with root package name */
    public by0.c f365283l;

    /* renamed from: m, reason: collision with root package name */
    public ContentObserver f365284m;

    /* renamed from: n, reason: collision with root package name */
    public BroadcastReceiver f365285n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.webview.model.k0 f365286o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.webview.model.l0 f365287p;

    /* renamed from: a, reason: collision with root package name */
    public final String f365272a = "MicroMsg.WebViewVideoEventHandler:" + hashCode();

    /* renamed from: i, reason: collision with root package name */
    public final sk4.f f365280i = new i(this);

    /* renamed from: k, reason: collision with root package name */
    public int f365282k = -1;

    public final void a(String event, JSONObject jSONObject) {
        d dVar = this.f365273b;
        if (dVar != null) {
            jSONObject.put("__timestamp", System.currentTimeMillis());
            y2 y2Var = dVar.f365233b;
            Bundle bundle = y2Var.f247560e;
            String str = (bundle == null || !bundle.containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) ? null : (String) y2Var.f247560e.get(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            boolean zK0 = x8.K0(str);
            gj4.j jVar = dVar.f365232a;
            if (zK0) {
                gj4.g gVar = jVar.f247399d;
                if (gVar instanceof gj4.m) {
                    kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
                    ((gj4.m) gVar).o(event, jSONObject);
                    return;
                }
                return;
            }
            gj4.g gVar2 = jVar.f247399d;
            if (gVar2 instanceof gj4.m) {
                kotlin.jvm.internal.o.e(gVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
                y1 y1VarX = ((gj4.m) gVar2).x();
                if (y1VarX != null) {
                    kotlin.jvm.internal.o.d(str);
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.g(event, "event");
                    y1VarX.c().e(str, event, string);
                }
            }
        }
    }

    public final String b() throws JSONException {
        com.tencent.mm.plugin.appbrand.video.player.thumb.o oVar = com.tencent.mm.plugin.appbrand.video.player.thumb.o.f85643a;
        z0 z0Var = this.f365274c;
        String strA = oVar.a(z0Var != null ? z0Var.D : null);
        z0 z0Var2 = this.f365274c;
        if (!kotlin.jvm.internal.o.b(z0Var2 != null ? z0Var2.D : null, null)) {
            this.f365278g = 0;
        }
        long jB = oVar.b(strA);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clientMediaId", strA);
        z0 z0Var3 = this.f365274c;
        jSONObject.put("isOpenVideoPreload", z0Var3 != null ? ((Boolean) ((oh5.n) z0Var3.f365313l1).getValue()).booleanValue() : false);
        jSONObject.put("previousCompletedSize", jB);
        jSONObject.put("playCount", this.f365278g);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j(this.f365272a, "generateWaitingReadyExtInfo:".concat(string), null);
        return string;
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = this.f365279h;
        if (jSONObject2 != null) {
            jSONObject.put("data", jSONObject2);
        }
        return jSONObject;
    }

    public final void d(String str, JSONObject jSONObject) {
        String str2 = this.f365272a;
        m2.j(str2, "onPlayerProcessStateChanged event=" + str, null);
        if (jSONObject == null) {
            try {
                jSONObject = c();
            } catch (JSONException e16) {
                m2.e(str2, "onPlayerProcessStateChanged " + str + " fail", e16);
                return;
            }
        }
        jSONObject.put("event", str);
        a("onPlayerProcessStateChanged", jSONObject);
    }

    public final void e(boolean z16) {
        try {
            a("onVideoPause", c());
        } catch (JSONException e16) {
            m2.e(this.f365272a, "OnXWebVideoPause fail", e16);
        }
        i();
        x3.h(new p(this));
    }

    public final void f(boolean z16) {
        String str = this.f365272a;
        try {
            this.f365276e = 0;
            a("onVideoPlay", c());
            m2.j(str, "start video update timer", null);
            if (this.f365277f == null) {
                m2.j(str, "start video update timer, create new timer", null);
                this.f365277f = new e4("VideoUpdateTimer", (d4) new o(this), true);
            }
            e4 e4Var = this.f365277f;
            if (e4Var != null) {
                e4Var.c(0L, 250L);
            }
            x3.h(new n(this));
            m2.j(str, "onPlayingReport", null);
            try {
                d("Playing", null);
            } catch (JSONException e16) {
                m2.e(str, "onPlayingReport fail", e16);
            }
        } catch (JSONException e17) {
            m2.e(str, "OnXWebVideoPlay fail", e17);
        }
    }

    public final void g() {
        try {
            a("onVideoWaiting", c());
        } catch (JSONException e16) {
            m2.e(this.f365272a, "OnXWebVideoWaiting fail", e16);
        }
    }

    public final void h(ze.f fVar) {
        if (fVar instanceof d) {
            d dVar = (d) fVar;
            this.f365273b = dVar;
            Object obj = dVar.f365232a.f247396a;
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar != null) {
                bVar.V2(this.f365280i);
            }
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (this.f365283l == null) {
                this.f365283l = new by0.c(context, new m(this));
            }
            ContentObserver contentObserver = this.f365284m;
            String str = this.f365272a;
            if (contentObserver == null) {
                this.f365284m = new h(new Handler(), new WeakReference(this));
                ContentResolver contentResolver = a3.f181960a.getApplicationContext().getContentResolver();
                Uri uriFor = Settings.System.getUriFor("screen_brightness");
                try {
                    ContentObserver contentObserver2 = this.f365284m;
                    kotlin.jvm.internal.o.d(contentObserver2);
                    contentResolver.registerContentObserver(uriFor, false, contentObserver2);
                } catch (Throwable th6) {
                    m2.n(str, th6, "initBrightnessObserver", new Object[0]);
                }
            }
            if (this.f365285n == null) {
                final WeakReference weakReference = new WeakReference(this);
                this.f365285n = new BroadcastReceiver(weakReference) { // from class: com.tencent.mm.plugin.webview.ui.tools.video.samelayer.WebViewVideoEventHandler$VolumeBroadcastReceiver

                    /* renamed from: a, reason: collision with root package name */
                    public final WeakReference f176785a;

                    /* renamed from: b, reason: collision with root package name */
                    public final String f176786b;

                    {
                        o.g(weakReference, "weakEventHandler");
                        this.f176785a = weakReference;
                        this.f176786b = "MicroMsg.VolumeBroadcastReceiver";
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        if (context2 == null || intent == null || !o.b("android.media.VOLUME_CHANGED_ACTION", intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3) {
                            return;
                        }
                        try {
                            q qVar = (q) this.f176785a.get();
                            if (qVar == null) {
                                return;
                            }
                            qVar.a("onVolumeChange", qVar.c());
                        } catch (JSONException e16) {
                            m2.e(this.f176786b, "onVolumeChange fail " + e16.getMessage(), null);
                        }
                    }
                };
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                    a3.f181960a.registerReceiver(this.f365285n, intentFilter);
                } catch (Throwable th7) {
                    m2.n(str, th7, "initBrightnessObserver", new Object[0]);
                }
            }
            by0.c cVar = this.f365283l;
            if (cVar != null) {
                cVar.enable();
            }
            com.tencent.mm.plugin.webview.model.k0 k0Var = this.f365286o;
            if (k0Var != null) {
                ((xb0.d4) ((k3) bv4.n0.c(k3.class))).getClass();
                ArrayList arrayList = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176796b;
                synchronized (arrayList) {
                    arrayList.remove(k0Var);
                }
            }
            this.f365286o = new j(this);
            ((xb0.d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar2 = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
            com.tencent.mm.plugin.webview.model.k0 k0Var2 = this.f365286o;
            kotlin.jvm.internal.o.d(k0Var2);
            ArrayList arrayList2 = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176796b;
            synchronized (arrayList2) {
                arrayList2.size();
                arrayList2.add(k0Var2);
            }
            com.tencent.mm.plugin.webview.model.l0 l0Var = this.f365287p;
            if (l0Var != null) {
                ((xb0.d4) ((k3) bv4.n0.c(k3.class))).getClass();
                ArrayList arrayList3 = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176797c;
                synchronized (arrayList3) {
                    arrayList3.remove(l0Var);
                }
            }
            this.f365287p = new k(this);
            ((xb0.d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.model.l0 l0Var2 = this.f365287p;
            kotlin.jvm.internal.o.d(l0Var2);
            bVar2.a(l0Var2);
        }
    }

    public final void i() {
        m2.j(this.f365272a, "stop video update timer", null);
        e4 e4Var = this.f365277f;
        if (e4Var != null) {
            e4Var.d();
        }
    }
}
