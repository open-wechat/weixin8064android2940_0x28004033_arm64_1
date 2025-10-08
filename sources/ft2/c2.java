package ft2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gallery.model.SelectedItem;

/* loaded from: classes8.dex */
public class c2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        new SelectedItem(parcel);
        throw null;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SelectedItem[i16];
    }
}
