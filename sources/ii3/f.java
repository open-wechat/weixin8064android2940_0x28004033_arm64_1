package ii3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.v64;

/* loaded from: classes12.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
        audioCacheInfo.f146496e = parcel.readInt();
        audioCacheInfo.f146497f = parcel.readString();
        audioCacheInfo.f146500i = parcel.readString();
        audioCacheInfo.f146501m = parcel.readByte() != 0;
        audioCacheInfo.f146502n = parcel.readByte() != 0;
        audioCacheInfo.f146511w = parcel.readInt();
        audioCacheInfo.f146512x = parcel.readLong();
        audioCacheInfo.f146503o = parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        audioCacheInfo.f146508t = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        audioCacheInfo.f146509u = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        audioCacheInfo.f146510v = string3;
        v64 v64Var = audioCacheInfo.f146495d;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            try {
                v64Var.parseFrom(bArrCreateByteArray);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        return audioCacheInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AudioCacheInfo[i16];
    }
}
