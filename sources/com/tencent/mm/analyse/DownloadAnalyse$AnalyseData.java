package com.tencent.mm.analyse;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tj.a;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/analyse/DownloadAnalyse$AnalyseData", "Landroid/os/Parcelable;", "feature-cdn_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class DownloadAnalyse$AnalyseData implements Parcelable {
    public static final Parcelable.Creator<DownloadAnalyse$AnalyseData> CREATOR = new a();

    /* renamed from: d */
    public final HashSet f50540d;

    public DownloadAnalyse$AnalyseData(HashSet data) {
        o.g(data, "data");
        this.f50540d = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DownloadAnalyse$AnalyseData) && o.b(this.f50540d, ((DownloadAnalyse$AnalyseData) obj).f50540d);
    }

    public int hashCode() {
        return this.f50540d.hashCode();
    }

    public String toString() {
        return "AnalyseData(data=" + this.f50540d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        HashSet hashSet = this.f50540d;
        out.writeInt(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((DownloadAnalyse$DownloadIndicator) it.next()).writeToParcel(out, i16);
        }
    }
}
