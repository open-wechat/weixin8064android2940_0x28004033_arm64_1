package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0004\b\r\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0016\u00a8\u0006\u0012"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiPreloadWebSearchPage$PreloadWebSearchPageTask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", "Landroid/os/Parcel;", "dest", "", "flags", "writeToParcel", "in", "q", "Lorg/json/JSONObject;", "data", "<init>", "(Lorg/json/JSONObject;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/va", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiPreloadWebSearchPage$PreloadWebSearchPageTask extends MainProcessTask {
    public static final va CREATOR = new va(null);

    /* renamed from: f, reason: collision with root package name */
    public JSONObject f74170f;

    public JsApiPreloadWebSearchPage$PreloadWebSearchPageTask(JSONObject jSONObject) {
        this.f74170f = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        String string = in6.readString();
        JSONObject jSONObject = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadWebSearchPage", "parseFromParcel " + string, null);
        try {
            jSONObject = new JSONObject(string);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiPreloadWebSearchPage", e16, "parseFromParcel", new Object[0]);
        }
        this.f74170f = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadWebSearchPage", "runInMainProcess " + this.f74170f, null);
        try {
            ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            mh4.l2.o();
            tb0.s0 s0Var = (tb0.s0) bv4.n0.c(tb0.s0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((com.tencent.mm.plugin.webview.ui.tools.liteappapi.j) s0Var).aa(context);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreloadWebSearchPage", "[preloadWebSearchPage], exception:" + e16, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        String string;
        kotlin.jvm.internal.o.g(dest, "dest");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadWebSearchPage", "writeToParcel " + this.f74170f, null);
        JSONObject jSONObject = this.f74170f;
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "{}";
        }
        dest.writeString(string);
    }

    public JsApiPreloadWebSearchPage$PreloadWebSearchPageTask(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        q(in6);
    }
}
