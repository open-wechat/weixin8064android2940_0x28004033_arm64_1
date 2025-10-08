package oe3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.performance.elf.ElfCheckResponse;

/* loaded from: classes6.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ElfCheckResponse(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ElfCheckResponse[i16];
    }
}
