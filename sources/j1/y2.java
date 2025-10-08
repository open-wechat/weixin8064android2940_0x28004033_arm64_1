package j1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* loaded from: classes12.dex */
public final class y2 implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.ClassLoaderCreator
    /* renamed from: a */
    public ParcelableSnapshotMutableState createFromParcel(Parcel parcel, ClassLoader classLoader) {
        q4 q4Var;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        if (classLoader == null) {
            classLoader = y2.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i16 = parcel.readInt();
        if (i16 == 0) {
            q4Var = v2.f275822a;
        } else if (i16 == 1) {
            q4Var = g5.f275617a;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("Unsupported MutableState policy " + i16 + " was restored");
            }
            q4Var = b4.f275564a;
        }
        return new ParcelableSnapshotMutableState(value, q4Var);
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return createFromParcel(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ParcelableSnapshotMutableState[i16];
    }
}
