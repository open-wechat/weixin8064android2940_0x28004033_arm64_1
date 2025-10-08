package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/ModularizingPkgBatchLoadTransaction$IPCCallModuleItem", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class ModularizingPkgBatchLoadTransaction$IPCCallModuleItem implements Parcelable {
    public static final Parcelable.Creator<ModularizingPkgBatchLoadTransaction$IPCCallModuleItem> CREATOR = new s9();

    /* renamed from: d */
    public final String f79572d;

    /* renamed from: e */
    public final com.tencent.luggage.sdk.launching.h f79573e;

    public ModularizingPkgBatchLoadTransaction$IPCCallModuleItem(String moduleName, com.tencent.luggage.sdk.launching.h hVar) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        this.f79572d = moduleName;
        this.f79573e = hVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModularizingPkgBatchLoadTransaction$IPCCallModuleItem)) {
            return false;
        }
        ModularizingPkgBatchLoadTransaction$IPCCallModuleItem modularizingPkgBatchLoadTransaction$IPCCallModuleItem = (ModularizingPkgBatchLoadTransaction$IPCCallModuleItem) obj;
        return kotlin.jvm.internal.o.b(this.f79572d, modularizingPkgBatchLoadTransaction$IPCCallModuleItem.f79572d) && kotlin.jvm.internal.o.b(this.f79573e, modularizingPkgBatchLoadTransaction$IPCCallModuleItem.f79573e);
    }

    public int hashCode() {
        int iHashCode = this.f79572d.hashCode() * 31;
        com.tencent.luggage.sdk.launching.h hVar = this.f79573e;
        return iHashCode + (hVar == null ? 0 : hVar.hashCode());
    }

    public String toString() {
        return "IPCCallModuleItem(moduleName=" + this.f79572d + ", callback=" + this.f79573e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f79572d);
        com.tencent.luggage.sdk.launching.k.d(this.f79573e, dest, 0, 4, null);
    }
}
