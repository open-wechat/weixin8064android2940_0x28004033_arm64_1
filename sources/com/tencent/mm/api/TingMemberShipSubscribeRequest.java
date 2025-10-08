package com.tencent.mm.api;

import android.os.Parcel;
import android.os.Parcelable;
import gf5.f00;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vj.ea;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/api/TingMemberShipSubscribeRequest;", "Landroid/os/Parcelable;", "CREATOR", "vj/ea", "ting-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TingMemberShipSubscribeRequest implements Parcelable {
    public static final ea CREATOR = new ea(null);

    /* renamed from: d, reason: collision with root package name */
    public Integer f50563d;

    /* renamed from: e, reason: collision with root package name */
    public f00 f50564e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f50565f;

    /* renamed from: g, reason: collision with root package name */
    public String f50566g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f50567h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "TingMemberShipSubscribeRequest{requestScene: " + this.f50563d + ", tingScene: " + this.f50567h + ", sessionId: " + this.f50566g + ", showSuccessView: " + this.f50565f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeValue(this.f50563d);
        parcel.writeByte(this.f50565f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f50566g);
        parcel.writeInt(this.f50567h);
    }
}
