package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.j6;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B%\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\t\u00a2\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0011\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016\u00a8\u0006\u0016"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/finder/JsApiShareFinderOrder$ShareFinderOrderTask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", BaseSwitches.V, "w", "Landroid/os/Parcel;", "in", "q", "dest", "", "flags", "writeToParcel", "Lcom/tencent/mm/plugin/appbrand/t8;", "service", "Lorg/json/JSONObject;", "jsonObject", "callbackId", "<init>", "(Lcom/tencent/mm/plugin/appbrand/t8;Lorg/json/JSONObject;I)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/finder/n0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class JsApiShareFinderOrder$ShareFinderOrderTask extends MainProcessTask {
    public static final n0 CREATOR = new n0(null);

    /* renamed from: f, reason: collision with root package name */
    public final t8 f76386f;

    /* renamed from: g, reason: collision with root package name */
    public final int f76387g;

    /* renamed from: h, reason: collision with root package name */
    public String f76388h;

    /* renamed from: i, reason: collision with root package name */
    public JSONObject f76389i;

    public JsApiShareFinderOrder$ShareFinderOrderTask(t8 t8Var, JSONObject jSONObject, int i16) {
        this.f76386f = t8Var;
        this.f76387g = i16;
        this.f76389i = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel in6) {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(in6, "in");
        try {
            jSONObject = new JSONObject(in6.readString());
        } catch (JSONException e16) {
            m2.n("MicroMsg.Finder.JsApiShareFinderOrder", e16, "parseFromParcel", new Object[0]);
            jSONObject = null;
        }
        this.f76389i = jSONObject;
        this.f76388h = in6.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        t8 t8Var = this.f76386f;
        kotlin.jvm.internal.o.d(t8Var);
        String appId = t8Var.getAppId();
        String str = this.f76388h;
        int i16 = this.f76387g;
        Integer numValueOf = Integer.valueOf(i16);
        kotlin.jvm.internal.o.d(t8Var);
        m2.j("MicroMsg.Finder.JsApiShareFinderOrder", "runInClientProcess callback, appId[%s], msg[%s], callbackId[%d], isRunning[%b]", appId, str, numValueOf, Boolean.valueOf(t8Var.isRunning()));
        kotlin.jvm.internal.o.d(t8Var);
        t8Var.a(i16, this.f76388h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        JSONObject jSONObject = this.f76389i;
        String strOptString = jSONObject != null ? jSONObject.optString("talkUserName") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        JSONObject jSONObject2 = this.f76389i;
        String strOptString2 = jSONObject2 != null ? jSONObject2.optString("orderId") : null;
        String str = strOptString2 != null ? strOptString2 : "";
        rn0.q qVar = new rn0.q();
        m2.j("MicroMsg.Finder.JsApiShareFinderOrder", "invoked, username = " + strOptString + ", orderId = " + str, null);
        qVar.f347435i = 96;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        ((j6) ((s00.b1) bv4.n0.c(s00.b1.class))).ya(null, str, new o0(qVar, strOptString));
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(String.valueOf(this.f76389i));
        dest.writeString(this.f76388h);
    }

    public JsApiShareFinderOrder$ShareFinderOrderTask(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        q(in6);
    }
}
