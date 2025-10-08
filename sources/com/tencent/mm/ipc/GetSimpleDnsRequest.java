package com.tencent.mm.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import se0.a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/ipc/GetSimpleDnsRequest;", "Landroid/os/Parcelable;", "feature-cronet_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class GetSimpleDnsRequest implements Parcelable {
    public static final Parcelable.Creator<GetSimpleDnsRequest> CREATOR = new a();

    /* renamed from: d */
    public final String f64319d;

    /* renamed from: e */
    public final int f64320e;

    /* renamed from: f */
    public final boolean f64321f;

    /* renamed from: g */
    public final int f64322g;

    /* renamed from: h */
    public final boolean f64323h;

    public GetSimpleDnsRequest(String host, int i16, boolean z16, int i17, boolean z17) {
        o.g(host, "host");
        this.f64319d = host;
        this.f64320e = i16;
        this.f64321f = z16;
        this.f64322g = i17;
        this.f64323h = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetSimpleDnsRequest)) {
            return false;
        }
        GetSimpleDnsRequest getSimpleDnsRequest = (GetSimpleDnsRequest) obj;
        return o.b(this.f64319d, getSimpleDnsRequest.f64319d) && this.f64320e == getSimpleDnsRequest.f64320e && this.f64321f == getSimpleDnsRequest.f64321f && this.f64322g == getSimpleDnsRequest.f64322g && this.f64323h == getSimpleDnsRequest.f64323h;
    }

    public int hashCode() {
        return (((((((this.f64319d.hashCode() * 31) + Integer.hashCode(this.f64320e)) * 31) + Boolean.hashCode(this.f64321f)) * 31) + Integer.hashCode(this.f64322g)) * 31) + Boolean.hashCode(this.f64323h);
    }

    public String toString() {
        return "GetSimpleDnsRequest(host=" + this.f64319d + ", timeout=" + this.f64320e + ", acceptExpireIp=" + this.f64321f + ", ipStackSelection=" + this.f64322g + ", withParams=" + this.f64323h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f64319d);
        out.writeInt(this.f64320e);
        out.writeInt(this.f64321f ? 1 : 0);
        out.writeInt(this.f64322g);
        out.writeInt(this.f64323h ? 1 : 0);
    }
}
