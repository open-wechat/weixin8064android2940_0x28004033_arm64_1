package com.tencent.mm.plugin.wallet_core.id_verify.util;

import android.os.Parcel;
import android.os.Parcelable;
import qf4.r;

/* loaded from: classes10.dex */
public class SetPwdInfo implements Parcelable {
    public static final Parcelable.Creator<SetPwdInfo> CREATOR = new r();

    /* renamed from: d */
    public int f169493d;

    /* renamed from: e */
    public String f169494e;

    /* renamed from: f */
    public String f169495f;

    /* renamed from: g */
    public String f169496g;

    public SetPwdInfo() {
        this.f169495f = "";
        this.f169496g = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f169493d);
        parcel.writeString(this.f169494e);
        parcel.writeString(this.f169495f);
        parcel.writeString(this.f169496g);
    }

    public SetPwdInfo(Parcel parcel) {
        this.f169495f = "";
        this.f169496g = "";
        this.f169493d = parcel.readInt();
        this.f169494e = parcel.readString();
        this.f169495f = parcel.readString();
        this.f169496g = parcel.readString();
    }
}
