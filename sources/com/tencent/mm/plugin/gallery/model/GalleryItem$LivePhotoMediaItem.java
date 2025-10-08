package com.tencent.mm.plugin.gallery.model;

import android.os.Parcel;
import android.os.Parcelable;
import ft2.a1;

/* loaded from: classes10.dex */
public class GalleryItem$LivePhotoMediaItem extends GalleryItem$ImageMediaItem {
    public static final Parcelable.Creator<GalleryItem$MediaItem> CREATOR = new a1();
    public int A;
    public long B;
    public int C;
    public int D;
    public int E;

    /* renamed from: v */
    public int f130038v;

    /* renamed from: w */
    public int f130039w;

    /* renamed from: x */
    public int f130040x;

    /* renamed from: y */
    public int f130041y;

    /* renamed from: z */
    public int f130042z;

    public GalleryItem$LivePhotoMediaItem() {
        this.f130038v = 6;
        this.C = 0;
        this.D = 1;
        this.E = 1;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public int getType() {
        return this.f130038v;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public String toString() {
        return "LivePhotoMediaItem{base=" + super.toString() + ", type=" + this.f130038v + ", state=" + this.f130039w + ", videoDuration=" + this.f130040x + ", videoHeight=" + this.f130042z + ", videoWidth=" + this.f130041y + ", videoSize=" + this.A + ", coverTimeStampMs=" + this.B + ", isParsedVideo=" + this.C + ", isValid=" + this.D + '}';
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f130043d);
        parcel.writeString(this.f130046g);
        parcel.writeLong(this.f130047h);
        parcel.writeLong(this.f130048i);
        parcel.writeString(this.f130049m);
        parcel.writeString(this.f130051o);
        parcel.writeSerializable(this.f130056t);
        parcel.writeInt(this.f130038v);
        parcel.writeInt(this.f130039w);
        parcel.writeInt(this.f130040x);
        parcel.writeInt(this.f130041y);
        parcel.writeInt(this.f130042z);
        parcel.writeInt(this.A);
        parcel.writeLong(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
    }

    public GalleryItem$LivePhotoMediaItem(long j16) {
        super(j16);
        this.f130038v = 6;
        this.C = 0;
        this.D = 1;
        this.E = 1;
    }

    public GalleryItem$LivePhotoMediaItem(long j16, String str, String str2, String str3) {
        super(j16, str, str2, str3);
        this.f130038v = 6;
        this.C = 0;
        this.D = 1;
        this.E = 1;
    }
}
