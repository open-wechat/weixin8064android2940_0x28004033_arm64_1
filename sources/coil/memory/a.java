package coil.memory;

import android.os.Parcel;
import android.os.Parcelable;
import coil.memory.MemoryCache$Key;
import coil.size.Size;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        Size size = (Size) parcel.readParcelable(MemoryCache$Key.Complex.class.getClassLoader());
        int i16 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            linkedHashMap.put(parcel.readString(), parcel.readString());
        }
        return new MemoryCache$Key.Complex(string, arrayListCreateStringArrayList, size, linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MemoryCache$Key.Complex[i16];
    }
}
