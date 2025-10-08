package com.tencent.mm.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import se0.b;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/ipc/GetSimpleDnsResponse;", "Landroid/os/Parcelable;", "feature-cronet_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class GetSimpleDnsResponse implements Parcelable {
    public static final Parcelable.Creator<GetSimpleDnsResponse> CREATOR = new b();

    /* renamed from: d */
    public final ArrayList f64324d;

    public GetSimpleDnsResponse(ArrayList ipList) {
        o.g(ipList, "ipList");
        this.f64324d = ipList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetSimpleDnsResponse) && o.b(this.f64324d, ((GetSimpleDnsResponse) obj).f64324d);
    }

    public int hashCode() {
        return this.f64324d.hashCode();
    }

    public String toString() {
        return "GetSimpleDnsResponse(ipList=" + this.f64324d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeStringList(this.f64324d);
    }
}
