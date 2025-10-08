package com.tencent.mm.plugin.appbrand.language;

import a91.b;
import a91.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/language/AppBrandOnLanguageChangeIPCMessage;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class AppBrandOnLanguageChangeIPCMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<AppBrandOnLanguageChangeIPCMessage> CREATOR = new b();

    /* renamed from: e, reason: collision with root package name */
    public final String f79367e;

    /* renamed from: f, reason: collision with root package name */
    public final String f79368f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandOnLanguageChangeIPCMessage(String appId, String language) {
        super(appId);
        o.g(appId, "appId");
        o.g(language, "language");
        this.f79367e = appId;
        this.f79368f = language;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF79367e() {
        return this.f79367e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        m2.j("MicroMsg.ChangeLanguageEventListenerIPCMessage", "runInLuggageProcess", null);
        runtime.e1(new c(runtime, this));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f79367e);
        out.writeString(this.f79368f);
    }
}
