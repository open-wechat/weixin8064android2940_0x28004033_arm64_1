package com.tencent.mm.xcompat.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes8.dex */
public class f2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(final Parcel parcel) {
        return new Parcelable(parcel) { // from class: com.tencent.mm.xcompat.recyclerview.widget.StaggeredGridLayoutManager$SavedState
            public static final Parcelable.Creator<StaggeredGridLayoutManager$SavedState> CREATOR = new f2();

            /* renamed from: d, reason: collision with root package name */
            public final int f201056d;

            /* renamed from: e, reason: collision with root package name */
            public final int f201057e;

            /* renamed from: f, reason: collision with root package name */
            public final int f201058f;

            /* renamed from: g, reason: collision with root package name */
            public final int[] f201059g;

            /* renamed from: h, reason: collision with root package name */
            public final int f201060h;

            /* renamed from: i, reason: collision with root package name */
            public final int[] f201061i;

            /* renamed from: m, reason: collision with root package name */
            public final List f201062m;

            /* renamed from: n, reason: collision with root package name */
            public final boolean f201063n;

            /* renamed from: o, reason: collision with root package name */
            public final boolean f201064o;

            /* renamed from: p, reason: collision with root package name */
            public final boolean f201065p;

            {
                this.f201056d = parcel.readInt();
                this.f201057e = parcel.readInt();
                int i16 = parcel.readInt();
                this.f201058f = i16;
                if (i16 > 0) {
                    int[] iArr = new int[i16];
                    this.f201059g = iArr;
                    parcel.readIntArray(iArr);
                }
                int i17 = parcel.readInt();
                this.f201060h = i17;
                if (i17 > 0) {
                    int[] iArr2 = new int[i17];
                    this.f201061i = iArr2;
                    parcel.readIntArray(iArr2);
                }
                this.f201063n = parcel.readInt() == 1;
                this.f201064o = parcel.readInt() == 1;
                this.f201065p = parcel.readInt() == 1;
                this.f201062m = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                parcel2.writeInt(this.f201056d);
                parcel2.writeInt(this.f201057e);
                int i17 = this.f201058f;
                parcel2.writeInt(i17);
                if (i17 > 0) {
                    parcel2.writeIntArray(this.f201059g);
                }
                int i18 = this.f201060h;
                parcel2.writeInt(i18);
                if (i18 > 0) {
                    parcel2.writeIntArray(this.f201061i);
                }
                parcel2.writeInt(this.f201063n ? 1 : 0);
                parcel2.writeInt(this.f201064o ? 1 : 0);
                parcel2.writeInt(this.f201065p ? 1 : 0);
                parcel2.writeList(this.f201062m);
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new StaggeredGridLayoutManager$SavedState[i16];
    }
}
