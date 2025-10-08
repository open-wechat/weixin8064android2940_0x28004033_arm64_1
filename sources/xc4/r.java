package xc4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.voiceprint.model.VertifyInfo;

/* loaded from: classes15.dex */
public class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        VertifyInfo vertifyInfo = new VertifyInfo();
        vertifyInfo.f166096d = parcel.readInt();
        vertifyInfo.f166097e = parcel.readInt();
        vertifyInfo.f166100h = parcel.readInt();
        vertifyInfo.f166101i = parcel.readInt();
        vertifyInfo.f166098f = parcel.readString();
        vertifyInfo.f166099g = parcel.readString();
        vertifyInfo.f166102m = parcel.readString();
        vertifyInfo.f166103n = parcel.readInt() > 0;
        vertifyInfo.f166104o = parcel.readInt() > 0;
        vertifyInfo.f166101i = vertifyInfo.f166096d;
        return vertifyInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VertifyInfo[i16];
    }
}
