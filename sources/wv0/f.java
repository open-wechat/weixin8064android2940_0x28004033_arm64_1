package wv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;

/* loaded from: classes13.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MultiTalkGroupMember multiTalkGroupMember = new MultiTalkGroupMember();
        multiTalkGroupMember.f67488d = parcel.readString();
        multiTalkGroupMember.f67489e = parcel.readString();
        multiTalkGroupMember.f67490f = parcel.readInt();
        multiTalkGroupMember.f67491g = parcel.readInt();
        multiTalkGroupMember.f67492h = parcel.readInt();
        return multiTalkGroupMember;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MultiTalkGroupMember[i16];
    }
}
