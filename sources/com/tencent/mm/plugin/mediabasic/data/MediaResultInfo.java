package com.tencent.mm.plugin.mediabasic.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l53.f;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/mediabasic/data/MediaResultInfo;", "Landroid/os/Parcelable;", "plugin-basic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MediaResultInfo implements Parcelable {
    public static final Parcelable.Creator<MediaResultInfo> CREATOR = new f();

    /* renamed from: d */
    public final boolean f139832d;

    /* renamed from: e */
    public final ArrayList f139833e;

    /* renamed from: f */
    public final Bundle f139834f;

    public MediaResultInfo(boolean z16, ArrayList mediaList, Bundle bundle) {
        o.g(mediaList, "mediaList");
        this.f139832d = z16;
        this.f139833e = mediaList;
        this.f139834f = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaResultInfo)) {
            return false;
        }
        MediaResultInfo mediaResultInfo = (MediaResultInfo) obj;
        return this.f139832d == mediaResultInfo.f139832d && o.b(this.f139833e, mediaResultInfo.f139833e) && o.b(this.f139834f, mediaResultInfo.f139834f);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f139832d) * 31) + this.f139833e.hashCode()) * 31;
        Bundle bundle = this.f139834f;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "MediaResultInfo(result=" + this.f139832d + ", mediaList=" + this.f139833e + ", extra=" + this.f139834f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f139832d ? 1 : 0);
        ArrayList arrayList = this.f139833e;
        out.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((MediaSingleInfo) it.next()).writeToParcel(out, i16);
        }
        out.writeBundle(this.f139834f);
    }
}
