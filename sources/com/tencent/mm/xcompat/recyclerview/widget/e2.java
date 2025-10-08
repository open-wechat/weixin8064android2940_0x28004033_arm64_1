package com.tencent.mm.xcompat.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class e2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(final Parcel parcel) {
        return new Parcelable(parcel) { // from class: com.tencent.mm.xcompat.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
            public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new e2();

            /* renamed from: d, reason: collision with root package name */
            public final int f201052d;

            /* renamed from: e, reason: collision with root package name */
            public final int f201053e;

            /* renamed from: f, reason: collision with root package name */
            public final int[] f201054f;

            /* renamed from: g, reason: collision with root package name */
            public final boolean f201055g;

            {
                this.f201052d = parcel.readInt();
                this.f201053e = parcel.readInt();
                this.f201055g = parcel.readInt() == 1;
                int i16 = parcel.readInt();
                if (i16 > 0) {
                    int[] iArr = new int[i16];
                    this.f201054f = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f201052d + ", mGapDir=" + this.f201053e + ", mHasUnwantedGapAfter=" + this.f201055g + ", mGapPerSpan=" + Arrays.toString(this.f201054f) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                parcel2.writeInt(this.f201052d);
                parcel2.writeInt(this.f201053e);
                parcel2.writeInt(this.f201055g ? 1 : 0);
                int[] iArr = this.f201054f;
                if (iArr == null || iArr.length <= 0) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(iArr.length);
                    parcel2.writeIntArray(iArr);
                }
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i16];
    }
}
