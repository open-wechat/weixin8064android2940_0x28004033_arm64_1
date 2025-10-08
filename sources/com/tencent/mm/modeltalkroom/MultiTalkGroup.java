package com.tencent.mm.modeltalkroom;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import wv0.e;

/* loaded from: classes13.dex */
public class MultiTalkGroup implements Parcelable {
    public static final Parcelable.Creator<MultiTalkGroup> CREATOR = new e();

    /* renamed from: g */
    public int f67485g;

    /* renamed from: d */
    public String f67482d = "";

    /* renamed from: e */
    public String f67483e = "";

    /* renamed from: f */
    public String f67484f = "";

    /* renamed from: h */
    public String f67486h = "";

    /* renamed from: i */
    public List f67487i = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MultiTalkGroup [mMultiTalkGroupId=" + this.f67482d + ", mMultiTalkClientGroupId=" + this.f67483e + ", mWxGroupId=" + this.f67484f + ", mRouteId=" + this.f67485g + ", mCreatorUsrName=" + this.f67486h + ", mMultiTalkGroupMemberList=" + this.f67487i + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        String str = this.f67482d;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.f67483e;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = this.f67484f;
        if (str3 == null) {
            str3 = "";
        }
        parcel.writeString(str3);
        parcel.writeInt(this.f67485g);
        String str4 = this.f67486h;
        parcel.writeString(str4 != null ? str4 : "");
        List list = this.f67487i;
        int size = list == null ? 0 : list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeParcelable((MultiTalkGroupMember) this.f67487i.get(i17), i16);
        }
    }
}
