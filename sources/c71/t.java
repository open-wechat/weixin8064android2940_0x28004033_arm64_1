package c71;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class t implements h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19971d;

    public t(AppBrandVideoView appBrandVideoView) {
        this.f19971d = appBrandVideoView;
    }

    @Override // c71.h1
    public void F(String str, String str2) {
        int i16 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onVideoEnded", new Object[0]);
        e4 e4Var = appBrandVideoView.f78626r1;
        if (e4Var != null) {
            e4Var.d();
        }
        appBrandVideoView.f78613g.setVisibility(8);
        appBrandVideoView.f78615i.setIsPlay(false);
        if (appBrandVideoView.f78615i.isShow() && appBrandVideoView.f78615i.H()) {
            appBrandVideoView.f78615i.hide();
        }
        if (appBrandVideoView.f78635w.getVisibility() == 0) {
            appBrandVideoView.f78635w.setVisibility(8);
        }
        if (appBrandVideoView.n() || !appBrandVideoView.R) {
            View view = appBrandVideoView.f78618n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = appBrandVideoView.f78617m;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            if (appBrandVideoView.K <= 0) {
                appBrandVideoView.f78619o.setText(appBrandVideoView.h(appBrandVideoView.f78612f.getVideoDurationSec()));
            }
            View view3 = appBrandVideoView.f78618n;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = appBrandVideoView.f78617m;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoEnded", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            try {
                pVar.a(new l71.d(null), pVar.b());
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "OnVideoEnded e=%s", e16);
            }
            e4 e4Var2 = pVar.f296331f;
            if (e4Var2 != null) {
                e4Var2.d();
            }
        }
        if (appBrandVideoView.I) {
            appBrandVideoView.u(0.0d, true);
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.F(str, str2);
        }
    }

    @Override // c71.h1
    public void J(String str, String str2, int i16, int i17) throws JSONException {
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17)};
        int i18 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onGetVideoSize width=%d height=%d", objArr);
        if (appBrandVideoView.f78610d == -1) {
            int i19 = i16 < i17 ? 0 : 90;
            appBrandVideoView.f78610d = i19;
            appBrandVideoView.o("onGetVideoSize adjust direction from AUTO to %s", Integer.valueOf(i19));
        }
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            int duration = appBrandVideoView.getDuration();
            pVar.getClass();
            try {
                m2.j("MicroMsg.Video.JsApiVideoCallback", "onVideoLoadedMetaData, width:%d, height:%d, duration:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(duration));
                JSONObject jSONObjectB = pVar.b();
                jSONObjectB.put("width", i16);
                jSONObjectB.put("height", i17);
                jSONObjectB.put("duration", (duration * 1.0d) / 1000.0d);
                pVar.a(new l71.g(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "onVideoLoadedMetaData e=%s", e16);
            }
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.J(str, str2, i16, i17);
        }
    }

    @Override // c71.h1
    public void M(String str, String str2, String str3, int i16, int i17) throws JSONException {
        Object[] objArr = {str3, Integer.valueOf(i16), Integer.valueOf(i17)};
        int i18 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onError errorMsg=%s what=%d extra=%d", objArr);
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            pVar.f296330e.n(pVar);
            e4 e4Var = pVar.f296331f;
            if (e4Var != null) {
                e4Var.d();
            }
            try {
                JSONObject jSONObjectB = pVar.b();
                jSONObjectB.put("errMsg", str3);
                pVar.a(new l71.e(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "onError e=%s", e16);
            }
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.M(str, str2, str3, i16, i17);
        }
    }

    @Override // c71.h1
    public void N(String str, String str2) throws JSONException {
        int i16 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onVideoWaiting", new Object[0]);
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            pVar.getClass();
            try {
                JSONObject jSONObjectB = pVar.b();
                jSONObjectB.put("timeStamp", System.currentTimeMillis());
                pVar.a(new l71.o(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "onVideoWaiting e=%s", e16);
            }
        }
        appBrandVideoView.V = true;
        appBrandVideoView.i();
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.N(str, str2);
        }
    }

    @Override // c71.h1
    public void O(String str, String str2) {
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.V = false;
        appBrandVideoView.f78615i.B();
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.O(str, str2);
        }
    }

    @Override // c71.h1
    public void P(String str, long j16) throws JSONException {
        Object[] objArr = {Long.valueOf(j16)};
        int i16 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onPreloadedMetaData preloadSize:%d", objArr);
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            pVar.getClass();
            try {
                m2.j("MicroMsg.Video.JsApiVideoCallback", "onVideoPreloadedMetaData, preloadSize:%d", Long.valueOf(j16));
                JSONObject jSONObjectB = pVar.b();
                jSONObjectB.put("preloadSize", j16);
                pVar.a(new l71.j(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "onVideoPreloadedMetaData e=%s", e16);
            }
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.P(str, j16);
        }
    }

    @Override // c71.h1
    public void h(String str, String str2) {
        int i16 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onVideoPause", new Object[0]);
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            try {
                pVar.a(new l71.h(null), pVar.b());
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "OnVideoPause e=%s", e16);
            }
            e4 e4Var = pVar.f296331f;
            if (e4Var != null) {
                e4Var.d();
            }
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.h(str, str2);
        }
    }

    @Override // c71.h1
    public void k(String str, String str2) throws JSONException {
        int i16 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onVideoPlay, isLive:%b", Boolean.valueOf(appBrandVideoView.n()));
        if (appBrandVideoView.K <= 0 && !appBrandVideoView.n()) {
            appBrandVideoView.f78619o.setText(appBrandVideoView.h(appBrandVideoView.f78612f.getVideoDurationSec()));
        }
        boolean zN = appBrandVideoView.n();
        appBrandVideoView.o("updateLiveUI isLive:%b", Boolean.valueOf(zN));
        appBrandVideoView.f78615i.setShowProgress((appBrandVideoView.P || appBrandVideoView.Q) && !zN);
        if (appBrandVideoView.B) {
            AppBrandVideoView.a(appBrandVideoView);
        }
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            try {
                pVar.f296332g = 0;
                JSONObject jSONObjectB = pVar.b();
                jSONObjectB.put("timeStamp", System.currentTimeMillis());
                pVar.a(new l71.i(null), jSONObjectB);
                if (pVar.f296331f == null) {
                    pVar.f296331f = new e4(new l71.a(pVar), true);
                }
                pVar.f296331f.c(250L, 250L);
            } catch (JSONException e16) {
                m2.e("MicroMsg.Video.JsApiVideoCallback", "OnVideoPlay e=%s", e16);
            }
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = appBrandVideoView.f78641z;
        if (lVar != null) {
            b2.a(lVar.getAppId());
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.k(str, str2);
        }
        View view = appBrandVideoView.f78617m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$5", "onVideoPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // c71.h1
    public void n(String str, String str2) {
        int i16 = AppBrandVideoView.f78608x1;
        AppBrandVideoView appBrandVideoView = this.f19971d;
        appBrandVideoView.o("onPrepared", new Object[0]);
        appBrandVideoView.f78628s1 = 0;
        if (appBrandVideoView.f78626r1 == null) {
            appBrandVideoView.f78626r1 = new e4(new n(appBrandVideoView), true);
        }
        appBrandVideoView.f78626r1.c(500L, 500L);
        appBrandVideoView.f78622p1 = true;
        if (appBrandVideoView.f78624q1) {
            appBrandVideoView.x();
        }
        s71.e eVar = appBrandVideoView.F;
        eVar.f352757i = -1;
        eVar.f352758j = 0;
        eVar.f352756h = 0.0f;
        l71.p pVar = appBrandVideoView.C;
        if (pVar != null) {
            pVar.getClass();
        }
        h1 h1Var = appBrandVideoView.f78632u1;
        if (h1Var != null) {
            h1Var.n(str, str2);
        }
    }
}
