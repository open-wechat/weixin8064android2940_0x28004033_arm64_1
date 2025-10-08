package com.tencent.mm.plugin.appbrand.jsapi.native_navigator;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import t51.a;
import t51.m;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/native_navigator/NativeDataChannel$NativeToWxa$OnNativePostDataMessage", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class NativeDataChannel$NativeToWxa$OnNativePostDataMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<NativeDataChannel$NativeToWxa$OnNativePostDataMessage> CREATOR = new m();

    /* renamed from: e, reason: collision with root package name */
    public final String f77513e;

    /* renamed from: f, reason: collision with root package name */
    public final String f77514f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeDataChannel$NativeToWxa$OnNativePostDataMessage(String appId, String str) {
        super(appId);
        o.g(appId, "appId");
        this.f77513e = appId;
        this.f77514f = str;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF77513e() {
        return this.f77513e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        c0 c0Var = (c0) runtime.f70473p;
        if (c0Var == null) {
            return;
        }
        a aVar = new a();
        aVar.f76779f = this.f77514f;
        aVar.u(c0Var);
        aVar.m();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f77513e);
        out.writeString(this.f77514f);
    }
}
