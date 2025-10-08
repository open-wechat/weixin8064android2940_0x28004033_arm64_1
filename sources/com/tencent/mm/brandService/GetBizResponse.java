package com.tencent.mm.brandService;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rl.i;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/brandService/GetBizResponse;", "Landroid/os/Parcelable;", "biz-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class GetBizResponse implements Parcelable {
    public static final Parcelable.Creator<GetBizResponse> CREATOR = new i();

    /* renamed from: d */
    public final boolean f60699d;

    /* renamed from: e */
    public final String f60700e;

    /* renamed from: f */
    public final int f60701f;

    /* renamed from: g */
    public final String f60702g;

    public GetBizResponse(boolean z16, String biz, int i16, String errorMsg) {
        o.g(biz, "biz");
        o.g(errorMsg, "errorMsg");
        this.f60699d = z16;
        this.f60700e = biz;
        this.f60701f = i16;
        this.f60702g = errorMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetBizResponse)) {
            return false;
        }
        GetBizResponse getBizResponse = (GetBizResponse) obj;
        return this.f60699d == getBizResponse.f60699d && o.b(this.f60700e, getBizResponse.f60700e) && this.f60701f == getBizResponse.f60701f && o.b(this.f60702g, getBizResponse.f60702g);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f60699d) * 31) + this.f60700e.hashCode()) * 31) + Integer.hashCode(this.f60701f)) * 31) + this.f60702g.hashCode();
    }

    public String toString() {
        return "GetBizResponse(success=" + this.f60699d + ", biz=" + this.f60700e + ", interactionIdentityType=" + this.f60701f + ", errorMsg=" + this.f60702g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f60699d ? 1 : 0);
        out.writeString(this.f60700e);
        out.writeInt(this.f60701f);
        out.writeString(this.f60702g);
    }
}
