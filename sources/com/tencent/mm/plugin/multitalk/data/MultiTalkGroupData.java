package com.tencent.mm.plugin.multitalk.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.sdk.platformtools.x8;
import s73.a;

/* loaded from: classes13.dex */
public class MultiTalkGroupData implements Parcelable {
    public static final Parcelable.Creator<MultiTalkGroupData> CREATOR = new a();

    /* renamed from: d */
    public final MultiTalkGroup f140693d;

    public MultiTalkGroupData(MultiTalkGroup multiTalkGroup) {
        this.f140693d = multiTalkGroup;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        MultiTalkGroup multiTalkGroup = this.f140693d;
        String str = multiTalkGroup.f67482d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = multiTalkGroup.f67483e;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = multiTalkGroup.f67484f;
        if (str3 == null) {
            str3 = "";
        }
        parcel.writeString(str3);
        parcel.writeInt(multiTalkGroup.f67485g);
        String str4 = multiTalkGroup.f67486h;
        parcel.writeString(str4 != null ? str4 : "");
        parcel.writeInt(multiTalkGroup.f67487i.size());
        for (int i17 = 0; i17 < multiTalkGroup.f67487i.size(); i17++) {
            parcel.writeParcelable(new MultiTalkGroupMemberData((MultiTalkGroupMember) multiTalkGroup.f67487i.get(i17)), i16);
        }
    }
}
