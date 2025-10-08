package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/WeAppOpenUICallbackIPCProxy;", "Landroid/os/Parcelable;", "com/tencent/mm/plugin/appbrand/launching/dd", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WeAppOpenUICallbackIPCProxy implements Parcelable {
    public static final Parcelable.Creator<WeAppOpenUICallbackIPCProxy> CREATOR = new vc();

    /* renamed from: d */
    public final com.tencent.luggage.sdk.launching.h f79603d;

    /* renamed from: e */
    public final com.tencent.luggage.sdk.launching.h f79604e;

    /* renamed from: f */
    public final com.tencent.luggage.sdk.launching.h f79605f;

    /* renamed from: g */
    public j11.z0 f79606g;

    /* renamed from: h */
    public boolean f79607h;

    public WeAppOpenUICallbackIPCProxy(com.tencent.luggage.sdk.launching.h onUIEnterInvokeProxy, com.tencent.luggage.sdk.launching.h onUIExitInvokeProxy, com.tencent.luggage.sdk.launching.h onShareClickInHalfScreenMode) {
        kotlin.jvm.internal.o.g(onUIEnterInvokeProxy, "onUIEnterInvokeProxy");
        kotlin.jvm.internal.o.g(onUIExitInvokeProxy, "onUIExitInvokeProxy");
        kotlin.jvm.internal.o.g(onShareClickInHalfScreenMode, "onShareClickInHalfScreenMode");
        this.f79603d = onUIEnterInvokeProxy;
        this.f79604e = onUIExitInvokeProxy;
        this.f79605f = onShareClickInHalfScreenMode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        com.tencent.luggage.sdk.launching.k.d(this.f79603d, dest, 0, 4, null);
        com.tencent.luggage.sdk.launching.k.d(this.f79604e, dest, 0, 4, null);
        com.tencent.luggage.sdk.launching.k.d(this.f79605f, dest, 0, 4, null);
    }
}
