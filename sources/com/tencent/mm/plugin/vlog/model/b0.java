package com.tencent.mm.plugin.vlog.model;

import android.content.Intent;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.autogen.events.ShellExecEvent;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.lu;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f165476a = new b0();

    /* renamed from: b, reason: collision with root package name */
    public static String f165477b = "";

    /* renamed from: c, reason: collision with root package name */
    public static String f165478c = "";

    /* renamed from: d, reason: collision with root package name */
    public static VideoTransPara f165479d;

    /* renamed from: e, reason: collision with root package name */
    public static int f165480e;

    /* renamed from: f, reason: collision with root package name */
    public static long f165481f;

    /* renamed from: g, reason: collision with root package name */
    public static long f165482g;

    /* renamed from: h, reason: collision with root package name */
    public static long f165483h;

    /* renamed from: i, reason: collision with root package name */
    public static long f165484i;

    /* renamed from: j, reason: collision with root package name */
    public static long f165485j;

    /* renamed from: k, reason: collision with root package name */
    public static long f165486k;

    /* renamed from: l, reason: collision with root package name */
    public static long f165487l;

    /* renamed from: m, reason: collision with root package name */
    public static long f165488m;

    /* renamed from: n, reason: collision with root package name */
    public static long f165489n;

    /* renamed from: o, reason: collision with root package name */
    public static long f165490o;

    /* renamed from: p, reason: collision with root package name */
    public static long f165491p;

    /* renamed from: q, reason: collision with root package name */
    public static float f165492q;

    /* renamed from: r, reason: collision with root package name */
    public static int f165493r;

    /* renamed from: s, reason: collision with root package name */
    public static int f165494s;

    /* renamed from: t, reason: collision with root package name */
    public static final FinderVideoShell$listener$1 f165495t;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.vlog.model.FinderVideoShell$listener$1] */
    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f165495t = new IListener<ShellExecEvent>(b0Var) { // from class: com.tencent.mm.plugin.vlog.model.FinderVideoShell$listener$1
            {
                this.__eventId = -2024436119;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                ShellExecEvent event = (ShellExecEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (vs4.c.a()) {
                    lu luVar = event.f52119g;
                    if (kotlin.jvm.internal.o.b(luVar.f213543b, "wechat.shell.FINDER_VIDEO_TEST")) {
                        b0 b0Var2 = b0.f165476a;
                        Intent intent = luVar.f213542a;
                        kotlin.jvm.internal.o.f(intent, "intent");
                        String stringExtra = intent.getStringExtra("config_path");
                        String stringExtra2 = intent.getStringExtra("target_video_path");
                        String stringExtra3 = intent.getStringExtra("report_data_path");
                        kotlin.jvm.internal.o.d(stringExtra3);
                        b0.f165478c = stringExtra3;
                        if (w6.k(stringExtra)) {
                            if (!(stringExtra2 == null || stringExtra2.length() == 0)) {
                                String strN = w6.N(stringExtra);
                                m2.j("MicroMsg.FinderVideoShell", "receive test config in path:" + stringExtra + ", config:" + strN, null);
                                kotlin.jvm.internal.o.d(strN);
                                try {
                                    JSONObject jSONObject = new JSONObject(strN);
                                    ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
                                    VideoTransPara videoTransParaMa = mu0.r.Ka().Ma();
                                    videoTransParaMa.f66760n = jSONObject.optInt("abr", videoTransParaMa.f66760n / 1000) * 1000;
                                    videoTransParaMa.f66763q = jSONObject.optInt("prof", 0);
                                    videoTransParaMa.f66764r = jSONObject.optInt("preset", 0);
                                    videoTransParaMa.f66762p = jSONObject.optInt("audioChannelCount", videoTransParaMa.f66762p);
                                    videoTransParaMa.f66761o = jSONObject.optInt("audioSampleRate", videoTransParaMa.f66761o);
                                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("conf");
                                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0);
                                        String strOptString = jSONObject2.optString("wh");
                                        videoTransParaMa.f66755f = jSONObject2.optInt(V2TXJSAdapterConstants.PUSHER_KEY_FPS, videoTransParaMa.f66755f);
                                        videoTransParaMa.f66756g = jSONObject2.optInt("vbr", videoTransParaMa.f66756g / 1000) * 1000;
                                        if (!(strOptString == null || strOptString.length() == 0)) {
                                            kotlin.jvm.internal.o.d(strOptString);
                                            List listB0 = wk5.n0.b0(strOptString, new String[]{"x"}, false, 0, 6, null);
                                            videoTransParaMa.f66753d = x8.O((String) listB0.get(0), videoTransParaMa.f66753d);
                                            videoTransParaMa.f66754e = x8.O((String) listB0.get(1), videoTransParaMa.f66754e);
                                        }
                                    }
                                    int iOptInt = jSONObject.optInt("intval", 0);
                                    if (iOptInt > 0) {
                                        videoTransParaMa.f66759m = iOptInt / videoTransParaMa.f66755f;
                                    }
                                    m2.j("MicroMsg.FinderVideoShell", "parseTestConfig finish, final config:" + videoTransParaMa, null);
                                    b0.f165479d = videoTransParaMa;
                                    b0.f165480e = jSONObject.optInt("use_tavkit_remux", 0);
                                    b0.f165493r = jSONObject.optInt("hevc_encode", 0);
                                    b0.f165494s = jSONObject.optInt("soft_encode_fallback", 0);
                                    m2.j("MicroMsg.FinderVideoShell", "config use useTavkitRemux:" + b0.f165480e + ", reportDataPath:" + b0.f165478c + ", hevcEncodeOption:" + b0.f165493r + ", enableSoftEncodeFallback:" + b0.f165494s, null);
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.FinderVideoShell", e16, "parse config error", new Object[0]);
                                }
                                b0.f165477b = stringExtra2;
                                b0Var2.b();
                                m2.j("MicroMsg.FinderVideoShell", "config target video path:" + b0.f165477b, null);
                            }
                        }
                    }
                }
                return true;
            }
        };
    }

    public final boolean a() {
        if (!vs4.c.a() || f165479d == null) {
            return false;
        }
        return f165477b.length() > 0;
    }

    public final void b() {
        m2.j("MicroMsg.FinderVideoShell", "reset", null);
        f165481f = 0L;
        f165482g = 0L;
        f165483h = 0L;
        f165484i = 0L;
        f165485j = 0L;
        f165486k = 0L;
        f165487l = 0L;
    }
}
