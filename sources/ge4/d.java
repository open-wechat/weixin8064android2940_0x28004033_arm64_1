package ge4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wallet.api.LuckyMoneyNewYearStateInfo;

/* loaded from: classes9.dex */
public final class d implements Parcelable.Creator {
    public d(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new LuckyMoneyNewYearStateInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuckyMoneyNewYearStateInfo[i16];
    }
}
