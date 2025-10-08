package com.tencent.mm.plugin.mediabasic.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l53.b;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/mediabasic/data/MediaDurationInfo;", "Landroid/os/Parcelable;", "plugin-basic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MediaDurationInfo implements Parcelable {
    public static final Parcelable.Creator<MediaDurationInfo> CREATOR = new b();

    /* renamed from: d */
    public final long f139826d;

    /* renamed from: e */
    public final long f139827e;

    public MediaDurationInfo(long j16, long j17) {
        this.f139826d = j16;
        this.f139827e = j17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDurationInfo)) {
            return false;
        }
        MediaDurationInfo mediaDurationInfo = (MediaDurationInfo) obj;
        return this.f139826d == mediaDurationInfo.f139826d && this.f139827e == mediaDurationInfo.f139827e;
    }

    public int hashCode() {
        return (Long.hashCode(this.f139826d) * 31) + Long.hashCode(this.f139827e);
    }

    public String toString() {
        return "MediaDurationInfo(startMs=" + this.f139826d + ", endMs=" + this.f139827e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeLong(this.f139826d);
        out.writeLong(this.f139827e);
    }
}
