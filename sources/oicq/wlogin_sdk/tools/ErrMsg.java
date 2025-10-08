package oicq.wlogin_sdk.tools;

import android.os.Parcel;
import android.os.Parcelable;
import ol5.b;

/* loaded from: classes11.dex */
public class ErrMsg implements Cloneable, Parcelable {
    public static final Parcelable.Creator<ErrMsg> CREATOR = new b();

    /* renamed from: d */
    public int f320191d;

    /* renamed from: e */
    public String f320192e;

    /* renamed from: f */
    public String f320193f;

    /* renamed from: g */
    public String f320194g;

    public ErrMsg() {
        this.f320191d = 0;
        this.f320192e = "";
        this.f320193f = "";
        this.f320194g = "";
    }

    public Object clone() {
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f320191d);
        parcel.writeString(this.f320192e);
        parcel.writeString(this.f320193f);
        parcel.writeString(this.f320194g);
    }

    public ErrMsg(Parcel parcel, ErrMsg errMsg) {
        this.f320191d = parcel.readInt();
        this.f320192e = parcel.readString();
        this.f320193f = parcel.readString();
        this.f320194g = parcel.readString();
    }
}
