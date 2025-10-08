package oicq.wlogin_sdk.sharemem;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import ml5.a;

/* loaded from: classes10.dex */
public class WloginLoginInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<WloginLoginInfo> CREATOR = new a();
    public static int TYPE_LOACL = 1;
    public static int TYPE_REMOTE = 2;
    private static final long serialVersionUID = 5551948389726789420L;
    public String mAccount;
    public long mAppid;
    public long mCreateTime;
    public int mType;
    public long mUin;

    public WloginLoginInfo(String str, long j16, long j17, long j18, int i16) {
        this.mAccount = str;
        this.mUin = j16;
        this.mAppid = j17;
        this.mCreateTime = j18;
        this.mType = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.mAccount = parcel.readString();
        this.mUin = parcel.readLong();
        this.mAppid = parcel.readLong();
        this.mCreateTime = parcel.readLong();
        this.mType = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.mAccount);
        parcel.writeLong(this.mUin);
        parcel.writeLong(this.mAppid);
        parcel.writeLong(this.mCreateTime);
        parcel.writeInt(this.mType);
    }

    private WloginLoginInfo(Parcel parcel) {
        readFromParcel(parcel);
    }

    public /* synthetic */ WloginLoginInfo(Parcel parcel, WloginLoginInfo wloginLoginInfo) {
        this(parcel);
    }
}
