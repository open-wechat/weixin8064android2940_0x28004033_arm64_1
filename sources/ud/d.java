package ud;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import h21.e3;
import h21.f3;

/* loaded from: classes8.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        f3 f3Var;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        boolean z16 = parcel.readInt() != 0;
        int i16 = parcel.readInt();
        f3 f3Var2 = f3.UNKNOWN;
        int i17 = parcel.readInt();
        f3[] f3VarArrValues = f3.values();
        int length = f3VarArrValues.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length) {
                f3Var = f3Var2;
                break;
            }
            f3Var = f3VarArrValues[i18];
            if (f3Var.ordinal() == i17) {
                break;
            }
            i18++;
        }
        return new AppBrandInitWindowConfig(z16, i16, f3Var, parcel.readString(), parcel.readInt() != 0, e3.valueOf(parcel.readString()), e3.valueOf(parcel.readString()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandInitWindowConfig[i16];
    }
}
