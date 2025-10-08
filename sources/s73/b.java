package s73;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.plugin.multitalk.data.MultiTalkGroupMemberData;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MultiTalkGroupMember multiTalkGroupMember = new MultiTalkGroupMember();
        String string = parcel.readString();
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        multiTalkGroupMember.f67488d = string;
        String string2 = parcel.readString();
        multiTalkGroupMember.f67489e = string2 != null ? string2 : "";
        multiTalkGroupMember.f67490f = parcel.readInt();
        multiTalkGroupMember.f67491g = parcel.readInt();
        multiTalkGroupMember.f67492h = parcel.readInt();
        return new MultiTalkGroupMemberData(multiTalkGroupMember);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MultiTalkGroupMemberData[i16];
    }
}
