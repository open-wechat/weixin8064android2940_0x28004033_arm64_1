package ho1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class y implements Parcelable.Creator {
    public y(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        CleanService$SelectedItems cleanService$SelectedItems = new CleanService$SelectedItems();
        int i16 = parcel.readInt();
        for (int i17 = 0; i17 < i16; i17++) {
            String string = parcel.readString();
            kotlin.jvm.internal.o.d(string);
            z zVar = new z();
            cleanService$SelectedItems.f90260d.put(string, zVar);
            zVar.f263764a = parcel.readLong();
            int i18 = parcel.readInt();
            HashSet hashSet = new HashSet(i18);
            zVar.f263765b = hashSet;
            for (int i19 = 0; i19 < i18; i19++) {
                hashSet.add(Long.valueOf(parcel.readLong()));
            }
        }
        return cleanService$SelectedItems;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CleanService$SelectedItems[i16];
    }
}
