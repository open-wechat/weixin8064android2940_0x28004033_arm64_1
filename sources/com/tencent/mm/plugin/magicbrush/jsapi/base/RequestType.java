package com.tencent.mm.plugin.magicbrush.jsapi.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/jsapi/base/RequestType;", "Landroid/os/Parcelable;", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class RequestType implements Parcelable {
    public static final Parcelable.Creator<RequestType> CREATOR = new w23.c();

    /* renamed from: d */
    public final IPCString f139305d;

    /* renamed from: e */
    public final IPCString f139306e;

    public RequestType(IPCString jsApiName, IPCString dataStr) {
        o.g(jsApiName, "jsApiName");
        o.g(dataStr, "dataStr");
        this.f139305d = jsApiName;
        this.f139306e = dataStr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestType)) {
            return false;
        }
        RequestType requestType = (RequestType) obj;
        return o.b(this.f139305d, requestType.f139305d) && o.b(this.f139306e, requestType.f139306e);
    }

    public int hashCode() {
        return (this.f139305d.hashCode() * 31) + this.f139306e.hashCode();
    }

    public String toString() {
        return "RequestType(jsApiName=" + this.f139305d + ", dataStr=" + this.f139306e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.f139305d, i16);
        out.writeParcelable(this.f139306e, i16);
    }
}
