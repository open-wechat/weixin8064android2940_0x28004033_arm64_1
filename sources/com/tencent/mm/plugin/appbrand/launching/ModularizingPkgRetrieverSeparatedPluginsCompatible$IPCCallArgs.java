package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs", "Lcom/tencent/mm/plugin/appbrand/launching/ModularizingPkgRetrieverContract$SharedIPCCallArgs;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs extends ModularizingPkgRetrieverContract$SharedIPCCallArgs {
    public static final Parcelable.Creator<ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs> CREATOR = new ja();

    /* renamed from: s, reason: collision with root package name */
    public final String f79592s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.luggage.sdk.launching.h f79593t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs(Parcel source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
        String string = source.readString();
        kotlin.jvm.internal.o.d(string);
        this.f79592s = string;
        this.f79593t = com.tencent.luggage.sdk.launching.k.a(source);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.ModularizingPkgRetrieverContract$SharedIPCCallArgs, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        dest.writeString(this.f79592s);
        com.tencent.luggage.sdk.launching.k.d(this.f79593t, dest, 0, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs(AppBrandRuntime rt5, String moduleName) {
        super(rt5);
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        this.f79592s = moduleName;
    }
}
