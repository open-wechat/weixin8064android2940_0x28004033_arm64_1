package vj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;

/* loaded from: classes12.dex */
public final class ea implements Parcelable.Creator {
    public ea(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest = new TingMemberShipSubscribeRequest();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        tingMemberShipSubscribeRequest.f50563d = value instanceof Integer ? (Integer) value : null;
        tingMemberShipSubscribeRequest.f50565f = parcel.readByte() != 0;
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        tingMemberShipSubscribeRequest.f50566g = string;
        tingMemberShipSubscribeRequest.f50567h = parcel.readInt();
        return tingMemberShipSubscribeRequest;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TingMemberShipSubscribeRequest[i16];
    }
}
