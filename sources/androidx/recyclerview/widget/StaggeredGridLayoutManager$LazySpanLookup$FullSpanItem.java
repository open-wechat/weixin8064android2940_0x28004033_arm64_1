package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes8.dex */
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new r3();

    /* renamed from: d */
    public int f7624d;

    /* renamed from: e */
    public int f7625e;

    /* renamed from: f */
    public int[] f7626f;

    /* renamed from: g */
    public boolean f7627g;

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(Parcel parcel) {
        this.f7624d = parcel.readInt();
        this.f7625e = parcel.readInt();
        this.f7627g = parcel.readInt() == 1;
        int i16 = parcel.readInt();
        if (i16 > 0) {
            int[] iArr = new int[i16];
            this.f7626f = iArr;
            parcel.readIntArray(iArr);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "FullSpanItem{mPosition=" + this.f7624d + ", mGapDir=" + this.f7625e + ", mHasUnwantedGapAfter=" + this.f7627g + ", mGapPerSpan=" + Arrays.toString(this.f7626f) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f7624d);
        parcel.writeInt(this.f7625e);
        parcel.writeInt(this.f7627g ? 1 : 0);
        int[] iArr = this.f7626f;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f7626f);
        }
    }
}
