package wv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MultiTalkGroup multiTalkGroup = new MultiTalkGroup();
        multiTalkGroup.f67482d = parcel.readString();
        multiTalkGroup.f67483e = parcel.readString();
        multiTalkGroup.f67484f = parcel.readString();
        multiTalkGroup.f67485g = parcel.readInt();
        multiTalkGroup.f67486h = parcel.readString();
        int i16 = parcel.readInt();
        multiTalkGroup.f67487i = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            MultiTalkGroupMember multiTalkGroupMember = (MultiTalkGroupMember) parcel.readParcelable(MultiTalkGroupMember.class.getClassLoader());
            if (multiTalkGroupMember != null) {
                multiTalkGroup.f67487i.add(multiTalkGroupMember);
            }
        }
        return multiTalkGroup;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MultiTalkGroup[i16];
    }
}
