package mv2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.luggage.model.H5CgiPreloadModel;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new H5CgiPreloadModel(parcel.readLong(), parcel.readLong(), parcel.readInt() != 0, parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new H5CgiPreloadModel[i16];
    }
}
