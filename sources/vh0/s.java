package vh0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.live.core.core.model.UserVolumeInfo;

/* loaded from: classes3.dex */
public final class s implements Parcelable.Creator {
    public s(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new UserVolumeInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new UserVolumeInfo[i16];
    }
}
