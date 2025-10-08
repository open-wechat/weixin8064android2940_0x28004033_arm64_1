package qc0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature_api.recordvideo.INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo;

/* loaded from: classes8.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo[i16];
    }
}
