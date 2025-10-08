package com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/magicbrush_frame/appbrand_host/OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage> CREATOR = new d();

    /* renamed from: e, reason: collision with root package name */
    public final String f80802e;

    /* renamed from: f, reason: collision with root package name */
    public final String f80803f;

    /* renamed from: g, reason: collision with root package name */
    public final int f80804g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage(String appId, String removedAppId, int i16) {
        super(appId);
        o.g(appId, "appId");
        o.g(removedAppId, "removedAppId");
        this.f80802e = appId;
        this.f80803f = removedAppId;
        this.f80804g = i16;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF80802e() {
        return this.f80802e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        runtime.e1(new e(runtime, this));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f80802e);
        out.writeString(this.f80803f);
        out.writeInt(this.f80804g);
    }
}
