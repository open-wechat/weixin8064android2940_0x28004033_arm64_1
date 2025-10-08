package s73;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.plugin.multitalk.data.MultiTalkGroupData;
import com.tencent.mm.plugin.multitalk.data.MultiTalkGroupMemberData;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MultiTalkGroup multiTalkGroup = new MultiTalkGroup();
        String string = parcel.readString();
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        multiTalkGroup.f67482d = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        multiTalkGroup.f67483e = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        multiTalkGroup.f67484f = string3;
        multiTalkGroup.f67485g = parcel.readInt();
        String string4 = parcel.readString();
        multiTalkGroup.f67486h = string4 != null ? string4 : "";
        int i16 = parcel.readInt();
        multiTalkGroup.f67487i = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            multiTalkGroup.f67487i.add(((MultiTalkGroupMemberData) parcel.readParcelable(MultiTalkGroupMemberData.class.getClassLoader())).f140694d);
        }
        return new MultiTalkGroupData(multiTalkGroup);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MultiTalkGroupData[i16];
    }
}
