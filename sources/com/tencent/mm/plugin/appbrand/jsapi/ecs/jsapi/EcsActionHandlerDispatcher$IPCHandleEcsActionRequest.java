package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/EcsActionHandlerDispatcher$IPCHandleEcsActionRequest", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class EcsActionHandlerDispatcher$IPCHandleEcsActionRequest implements Parcelable {
    public static final Parcelable.Creator<EcsActionHandlerDispatcher$IPCHandleEcsActionRequest> CREATOR = new g();

    /* renamed from: d */
    public final String f76051d;

    /* renamed from: e */
    public final String f76052e;

    public EcsActionHandlerDispatcher$IPCHandleEcsActionRequest(String str, String str2) {
        this.f76051d = str;
        this.f76052e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcsActionHandlerDispatcher$IPCHandleEcsActionRequest)) {
            return false;
        }
        EcsActionHandlerDispatcher$IPCHandleEcsActionRequest ecsActionHandlerDispatcher$IPCHandleEcsActionRequest = (EcsActionHandlerDispatcher$IPCHandleEcsActionRequest) obj;
        return kotlin.jvm.internal.o.b(this.f76051d, ecsActionHandlerDispatcher$IPCHandleEcsActionRequest.f76051d) && kotlin.jvm.internal.o.b(this.f76052e, ecsActionHandlerDispatcher$IPCHandleEcsActionRequest.f76052e);
    }

    public int hashCode() {
        String str = this.f76051d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f76052e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "IPCHandleEcsActionRequest(paramsJsonStr=" + this.f76051d + ", envDataJsonStr=" + this.f76052e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f76051d);
        out.writeString(this.f76052e);
    }
}
