package nm0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.media.model.AppBrandMediaSource;

/* loaded from: classes8.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandMediaSource(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandMediaSource[i16];
    }
}
