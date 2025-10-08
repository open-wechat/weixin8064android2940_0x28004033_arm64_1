package com.tencent.mm.plugin.recordvideo.background;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xh3.w;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/recordvideo/background/VideoMixer$MixConfig", "Landroid/os/Parcelable;", "CREATOR", "xh3/w", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class VideoMixer$MixConfig implements Parcelable {
    public static final w CREATOR = new w(null);

    /* renamed from: d */
    public int f146427d;

    /* renamed from: e */
    public int f146428e;

    /* renamed from: f */
    public int f146429f;

    /* renamed from: g */
    public int f146430g;

    /* renamed from: h */
    public int f146431h;

    /* renamed from: i */
    public int f146432i;

    /* renamed from: m */
    public int f146433m;

    /* renamed from: n */
    public int f146434n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[MixConfig]videoWidth=" + this.f146427d + ", videoHeight=" + this.f146428e + ", videoBitrate=" + this.f146429f + ", audioBitrate=" + this.f146430g + ", audioSampleRate=" + this.f146431h + ", audioChannelCount=" + this.f146432i + ", videoFrameRate=" + this.f146433m + ", videoRotate=" + this.f146434n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f146427d);
        parcel.writeInt(this.f146428e);
        parcel.writeInt(this.f146429f);
        parcel.writeInt(this.f146430g);
        parcel.writeInt(this.f146431h);
        parcel.writeInt(this.f146432i);
        parcel.writeInt(this.f146433m);
        parcel.writeInt(this.f146434n);
    }
}
