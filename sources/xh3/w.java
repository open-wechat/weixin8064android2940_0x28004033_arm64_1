package xh3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.recordvideo.background.VideoMixer$MixConfig;

/* loaded from: classes4.dex */
public final class w implements Parcelable.Creator {
    public w(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        VideoMixer$MixConfig videoMixer$MixConfig = new VideoMixer$MixConfig();
        videoMixer$MixConfig.f146427d = parcel.readInt();
        videoMixer$MixConfig.f146428e = parcel.readInt();
        videoMixer$MixConfig.f146429f = parcel.readInt();
        videoMixer$MixConfig.f146430g = parcel.readInt();
        videoMixer$MixConfig.f146431h = parcel.readInt();
        videoMixer$MixConfig.f146432i = parcel.readInt();
        videoMixer$MixConfig.f146433m = parcel.readInt();
        videoMixer$MixConfig.f146434n = parcel.readInt();
        return videoMixer$MixConfig;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VideoMixer$MixConfig[i16];
    }
}
