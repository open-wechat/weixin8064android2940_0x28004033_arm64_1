package wv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.SubscribeVideoMember;

/* loaded from: classes3.dex */
public class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SubscribeVideoMember subscribeVideoMember = new SubscribeVideoMember();
        subscribeVideoMember.f67493d = parcel.readInt();
        return subscribeVideoMember;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SubscribeVideoMember[i16];
    }
}
