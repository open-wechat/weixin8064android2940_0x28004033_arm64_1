package wv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.VideoGroupMember;

/* loaded from: classes13.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        VideoGroupMember videoGroupMember = new VideoGroupMember();
        videoGroupMember.f67494d = parcel.readInt();
        videoGroupMember.f67495e = parcel.readString();
        videoGroupMember.f67496f = parcel.readInt();
        videoGroupMember.f67497g = parcel.readInt();
        videoGroupMember.f67498h = parcel.readInt();
        videoGroupMember.f67499i = parcel.readInt();
        return videoGroupMember;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VideoGroupMember[i16];
    }
}
