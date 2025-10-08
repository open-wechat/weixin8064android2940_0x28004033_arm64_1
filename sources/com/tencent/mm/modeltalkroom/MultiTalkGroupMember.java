package com.tencent.mm.modeltalkroom;

import android.os.Parcel;
import android.os.Parcelable;
import wv0.f;

/* loaded from: classes13.dex */
public class MultiTalkGroupMember implements Parcelable {
    public static final Parcelable.Creator<MultiTalkGroupMember> CREATOR = new f();

    /* renamed from: d */
    public String f67488d = "";

    /* renamed from: e */
    public String f67489e = "";

    /* renamed from: f */
    public int f67490f;

    /* renamed from: g */
    public int f67491g;

    /* renamed from: h */
    public int f67492h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MultiTalkGroupMember [usrName=" + this.f67488d + ", inviteUsrName=" + this.f67489e + ", status=" + this.f67490f + ", reason=" + this.f67491g + ", inviteTime=" + this.f67492h + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        String str = this.f67488d;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.f67489e;
        parcel.writeString(str2 != null ? str2 : "");
        parcel.writeInt(this.f67490f);
        parcel.writeInt(this.f67491g);
        parcel.writeInt(this.f67492h);
    }
}
