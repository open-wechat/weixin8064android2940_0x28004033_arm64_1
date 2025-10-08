package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import p8.a;

/* loaded from: classes11.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new a();

    /* renamed from: d */
    public final Entry[] f25733d;

    public interface Entry extends Parcelable {
    }

    public Metadata(Entry... entryArr) {
        this.f25733d = entryArr == null ? new Entry[0] : entryArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f25733d, ((Metadata) obj).f25733d);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f25733d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        Entry[] entryArr = this.f25733d;
        parcel.writeInt(entryArr.length);
        for (Entry entry : entryArr) {
            parcel.writeParcelable(entry, 0);
        }
    }

    public Metadata(List list) {
        if (list != null) {
            Entry[] entryArr = new Entry[list.size()];
            this.f25733d = entryArr;
            list.toArray(entryArr);
            return;
        }
        this.f25733d = new Entry[0];
    }

    public Metadata(Parcel parcel) {
        this.f25733d = new Entry[parcel.readInt()];
        int i16 = 0;
        while (true) {
            Entry[] entryArr = this.f25733d;
            if (i16 >= entryArr.length) {
                return;
            }
            entryArr[i16] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
            i16++;
        }
    }
}
