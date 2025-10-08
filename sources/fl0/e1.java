package fl0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;

/* loaded from: classes9.dex */
public final class e1 implements Parcelable.Creator {
    public e1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new BinderTracker$Timer(parcel.readInt(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BinderTracker$Timer[i16];
    }
}
