package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/EcsActionHandlerDispatcher$IPCHandleEcsActionResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class EcsActionHandlerDispatcher$IPCHandleEcsActionResult implements Parcelable {
    public static final Parcelable.Creator<EcsActionHandlerDispatcher$IPCHandleEcsActionResult> CREATOR = new h();

    /* renamed from: d */
    public final int f76053d;

    /* renamed from: e */
    public final String f76054e;

    public EcsActionHandlerDispatcher$IPCHandleEcsActionResult(int i16, String str) {
        this.f76053d = i16;
        this.f76054e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcsActionHandlerDispatcher$IPCHandleEcsActionResult)) {
            return false;
        }
        EcsActionHandlerDispatcher$IPCHandleEcsActionResult ecsActionHandlerDispatcher$IPCHandleEcsActionResult = (EcsActionHandlerDispatcher$IPCHandleEcsActionResult) obj;
        return this.f76053d == ecsActionHandlerDispatcher$IPCHandleEcsActionResult.f76053d && kotlin.jvm.internal.o.b(this.f76054e, ecsActionHandlerDispatcher$IPCHandleEcsActionResult.f76054e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f76053d) * 31;
        String str = this.f76054e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "IPCHandleEcsActionResult(resultCode=" + this.f76053d + ", resultDataJsonStr=" + this.f76054e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f76053d);
        out.writeString(this.f76054e);
    }
}
