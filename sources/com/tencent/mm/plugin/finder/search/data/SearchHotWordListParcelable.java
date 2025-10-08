package com.tencent.mm.plugin.finder.search.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pk2.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/data/SearchHotWordListParcelable;", "Landroid/os/Parcelable;", "CREATOR", "pk2/b", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class SearchHotWordListParcelable implements Parcelable {
    public static final b CREATOR = new b(null);

    /* renamed from: e */
    public SearchHotWordParcelable f118222e;

    /* renamed from: d */
    public final String f118221d = "Finder.SearchHotWordList";

    /* renamed from: f */
    public int f118223f = -1;

    /* renamed from: g */
    public LinkedList f118224g = new LinkedList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f118222e + " pos:" + this.f118223f + " list:" + this.f118224g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeParcelable(this.f118222e, i16);
        parcel.writeInt(this.f118223f);
        parcel.writeTypedList(this.f118224g);
    }
}
