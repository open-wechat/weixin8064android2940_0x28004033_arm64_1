package com.tencent.mm.plugin.multitalk.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.sdk.platformtools.x8;
import s73.b;

/* loaded from: classes13.dex */
public class MultiTalkGroupMemberData implements Parcelable {
    public static final Parcelable.Creator<MultiTalkGroupMemberData> CREATOR = new b();

    /* renamed from: d */
    public final MultiTalkGroupMember f140694d;

    public MultiTalkGroupMemberData(MultiTalkGroupMember multiTalkGroupMember) {
        this.f140694d = multiTalkGroupMember;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        MultiTalkGroupMember multiTalkGroupMember = this.f140694d;
        String str = multiTalkGroupMember.f67488d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = multiTalkGroupMember.f67489e;
        parcel.writeString(str2 != null ? str2 : "");
        parcel.writeInt(multiTalkGroupMember.f67490f);
        parcel.writeInt(multiTalkGroupMember.f67491g);
        parcel.writeInt(multiTalkGroupMember.f67492h);
    }
}
