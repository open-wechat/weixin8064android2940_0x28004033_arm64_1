package com.tencent.mm.plugin.gallery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import ft2.d1;

/* loaded from: classes10.dex */
public class GalleryItem$VideoMediaItem extends GalleryItem$MediaItem {
    public static final Parcelable.Creator<GalleryItem$MediaItem> CREATOR = new d1();
    public int A;
    public int B;
    public int C;
    public int D;

    /* renamed from: u */
    public String f130057u;

    /* renamed from: v */
    public String f130058v;

    /* renamed from: w */
    public int f130059w;

    /* renamed from: x */
    public int f130060x;

    /* renamed from: y */
    public int f130061y;

    /* renamed from: z */
    public int f130062z;

    public GalleryItem$VideoMediaItem() {
        this.f130059w = -1;
        this.f130060x = -1;
        this.f130061y = -1;
        this.f130062z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public int getType() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public String n() {
        return !x8.K0(this.f130046g) ? this.f130046g : this.f130043d;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public String toString() {
        return "VideoMediaItem{base=" + super.toString() + ", videoTrackMime='" + this.f130057u + "', audioTrackMime='" + this.f130058v + "', durationMs=" + this.f130059w + ", videoHeight=" + this.f130060x + ", videoWidth=" + this.f130061y + ", videoBitRate=" + this.f130062z + ", videoIFrameInterval=" + this.A + ", videoFrameRate=" + this.B + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f130043d);
        parcel.writeString(this.f130046g);
        parcel.writeLong(this.f130047h);
        parcel.writeString(this.f130051o);
        parcel.writeInt(this.f130061y);
        parcel.writeInt(this.f130060x);
        parcel.writeInt(this.f130059w);
        parcel.writeString(this.f130057u);
        parcel.writeString(this.f130058v);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.f130062z);
        parcel.writeInt(this.C);
        parcel.writeLong(this.f130048i);
        parcel.writeString(this.f130049m);
        parcel.writeSerializable(this.f130056t);
    }

    public GalleryItem$VideoMediaItem(long j16) {
        super(j16);
        this.f130059w = -1;
        this.f130060x = -1;
        this.f130061y = -1;
        this.f130062z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
    }

    public GalleryItem$VideoMediaItem(long j16, String str, String str2, String str3) {
        super(j16, str, str2, str3);
        this.f130059w = -1;
        this.f130060x = -1;
        this.f130061y = -1;
        this.f130062z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
    }
}
