package com.tencent.mm.choosemsgfile.compat;

import android.os.Parcel;
import android.os.Parcelable;
import ln.p;

/* loaded from: classes3.dex */
public class MsgFile implements Parcelable {
    public static final Parcelable.Creator<MsgFile> CREATOR = new p();

    /* renamed from: d */
    public long f61674d;

    /* renamed from: e */
    public String f61675e;

    /* renamed from: f */
    public String f61676f;

    /* renamed from: g */
    public long f61677g;

    /* renamed from: h */
    public String f61678h;

    /* renamed from: i */
    public String f61679i;

    public MsgFile(Parcel parcel) {
        this.f61674d = parcel.readLong();
        this.f61675e = parcel.readString();
        this.f61676f = parcel.readString();
        this.f61677g = parcel.readLong();
        this.f61678h = parcel.readString();
        this.f61679i = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MsgFile{fileSize=" + this.f61674d + ", filePath='" + this.f61675e + "', fileName='" + this.f61676f + "', timeStamp=" + this.f61677g + ", type='" + this.f61678h + "', fileExt='" + this.f61679i + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f61674d);
        parcel.writeString(this.f61675e);
        parcel.writeString(this.f61676f);
        parcel.writeLong(this.f61677g);
        parcel.writeString(this.f61678h);
        parcel.writeString(this.f61679i);
    }
}
