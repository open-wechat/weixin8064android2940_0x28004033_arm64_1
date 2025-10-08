package com.tencent.mm.plugin.appbrand.networking;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.networking.lib_server_mode.WxAppLibServerMode;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/networking/AppBrandWeakNetReceiver$WeakNetNotifyMessage", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandWeakNetReceiver$WeakNetNotifyMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<AppBrandWeakNetReceiver$WeakNetNotifyMessage> CREATOR = new j();

    /* renamed from: e, reason: collision with root package name */
    public final String f81090e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f81091f;

    /* renamed from: g, reason: collision with root package name */
    public final int f81092g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandWeakNetReceiver$WeakNetNotifyMessage(String appId, boolean z16, int i16) {
        super(appId);
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f81090e = appId;
        this.f81091f = z16;
        this.f81092g = i16;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF81090e() {
        return this.f81090e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(ge.n nVar) {
        QualitySessionRuntime qualitySessionRuntimeA;
        final k6 runtime = (k6) nVar;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        boolean z16 = this.f81091f;
        int i16 = this.f81092g;
        if (z16 && (qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(runtime)) != null) {
            qualitySessionRuntimeA.F = i16;
        }
        WxAppLibServerMode wxAppLibServerMode = runtime.P1;
        final WxAppLibServerMode wxAppLibServerMode2 = new WxAppLibServerMode(z16, la1.j.f297006f);
        if (wxAppLibServerMode != null && wxAppLibServerMode2.f81123d == wxAppLibServerMode.f81123d) {
            return;
        }
        runtime.e1(new Runnable() { // from class: ge.n$$e
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                n nVar2 = runtime;
                WxAppLibServerMode wxAppLibServerMode3 = wxAppLibServerMode2;
                if (wxAppLibServerMode3 != null) {
                    nVar2.P1 = wxAppLibServerMode3;
                }
                t8 t8VarG0 = nVar2.g0();
                WxAppLibServerMode wxAppLibServerMode4 = nVar2.P1;
                wxAppLibServerMode4.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, wxAppLibServerMode4.f81123d);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_REASON, wxAppLibServerMode4.f81124e.f297009d);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                t8VarG0.i0("onToggleWxappLibServerMode", string, 0, 0);
            }
        });
        m2.j("MicroMsg.AppBrandWeakNetReceiver.AppBrandReceiver", "dispatchWxAppLibServerModeChanged " + wxAppLibServerMode2, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f81090e);
        out.writeInt(this.f81091f ? 1 : 0);
        out.writeInt(this.f81092g);
    }
}
