package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/ModularizingPkgBatchLoadTransaction$IPCCallArgs", "Lcom/tencent/mm/plugin/appbrand/launching/ModularizingPkgRetrieverContract$SharedIPCCallArgs;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class ModularizingPkgBatchLoadTransaction$IPCCallArgs extends ModularizingPkgRetrieverContract$SharedIPCCallArgs {
    public static final Parcelable.Creator<ModularizingPkgBatchLoadTransaction$IPCCallArgs> CREATOR = new r9();

    /* renamed from: s, reason: collision with root package name */
    public final List f79570s;

    /* renamed from: t, reason: collision with root package name */
    public final String f79571t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModularizingPkgBatchLoadTransaction$IPCCallArgs(AppBrandRuntime rt5, List moduleItems) {
        super(rt5);
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(moduleItems, "moduleItems");
        this.f79570s = moduleItems;
        AppBrandInitConfig appBrandInitConfigA0 = rt5.a0();
        AppBrandInitConfigLU appBrandInitConfigLU = appBrandInitConfigA0 instanceof AppBrandInitConfigLU ? (AppBrandInitConfigLU) appBrandInitConfigA0 : null;
        this.f79571t = appBrandInitConfigLU != null ? appBrandInitConfigLU.f28808w : null;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.ModularizingPkgRetrieverContract$SharedIPCCallArgs, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        Collection collection = this.f79570s;
        if (collection == null) {
            collection = ph5.p0.f327427d;
        }
        dest.writeTypedList(collection);
        dest.writeString(this.f79571t);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModularizingPkgBatchLoadTransaction$IPCCallArgs(Parcel source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
        ArrayList arrayList = new ArrayList();
        source.readTypedList(arrayList, ModularizingPkgBatchLoadTransaction$IPCCallModuleItem.CREATOR);
        this.f79570s = arrayList;
        if (source.dataAvail() > 0) {
            this.f79571t = source.readString();
        }
    }
}
