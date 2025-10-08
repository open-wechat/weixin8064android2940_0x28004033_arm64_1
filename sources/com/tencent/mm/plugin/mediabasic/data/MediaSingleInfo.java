package com.tencent.mm.plugin.mediabasic.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l53.a;
import l53.g;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/mediabasic/data/MediaSingleInfo;", "Landroid/os/Parcelable;", "plugin-basic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MediaSingleInfo implements Parcelable {
    public static final Parcelable.Creator<MediaSingleInfo> CREATOR = new g();

    /* renamed from: d */
    public final a f139835d;

    /* renamed from: e */
    public final String f139836e;

    /* renamed from: f */
    public MediaDurationInfo f139837f;

    public MediaSingleInfo(a type, String path, MediaDurationInfo durationInfo) {
        o.g(type, "type");
        o.g(path, "path");
        o.g(durationInfo, "durationInfo");
        this.f139835d = type;
        this.f139836e = path;
        this.f139837f = durationInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSingleInfo)) {
            return false;
        }
        MediaSingleInfo mediaSingleInfo = (MediaSingleInfo) obj;
        return this.f139835d == mediaSingleInfo.f139835d && o.b(this.f139836e, mediaSingleInfo.f139836e) && o.b(this.f139837f, mediaSingleInfo.f139837f);
    }

    public int hashCode() {
        return (((this.f139835d.hashCode() * 31) + this.f139836e.hashCode()) * 31) + this.f139837f.hashCode();
    }

    public String toString() {
        return "MediaSingleInfo(type=" + this.f139835d + ", path=" + this.f139836e + ", durationInfo=" + this.f139837f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f139835d.name());
        out.writeString(this.f139836e);
        this.f139837f.writeToParcel(out, i16);
    }

    public MediaSingleInfo(a aVar, String str, MediaDurationInfo mediaDurationInfo, int i16, i iVar) {
        this(aVar, str, (i16 & 4) != 0 ? new MediaDurationInfo(0L, 2147483647L) : mediaDurationInfo);
    }
}
