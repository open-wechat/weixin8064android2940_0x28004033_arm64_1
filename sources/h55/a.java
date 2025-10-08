package h55;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.widget.cedit.util.ParcelableParcel;

/* loaded from: classes11.dex */
public class a implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ParcelableParcel(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ParcelableParcel[i16];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new ParcelableParcel(parcel, classLoader);
    }
}
