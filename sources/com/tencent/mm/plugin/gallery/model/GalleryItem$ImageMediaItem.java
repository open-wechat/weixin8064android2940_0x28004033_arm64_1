package com.tencent.mm.plugin.gallery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import ft2.z0;

/* loaded from: classes10.dex */
public class GalleryItem$ImageMediaItem extends GalleryItem$MediaItem {
    public static final Parcelable.Creator<GalleryItem$MediaItem> CREATOR = new z0();

    /* renamed from: u */
    public int f130037u;

    public GalleryItem$ImageMediaItem() {
        this.f130037u = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public int getType() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public String n() {
        return !x8.K0(this.f130046g) ? this.f130046g : this.f130043d;
    }

    @Override // com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem
    public boolean o() {
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f130043d);
        parcel.writeString(this.f130046g);
        parcel.writeLong(this.f130047h);
        parcel.writeLong(this.f130048i);
        parcel.writeString(this.f130049m);
        parcel.writeString(this.f130051o);
        parcel.writeSerializable(this.f130056t);
        parcel.writeInt(this.f130037u);
    }

    public GalleryItem$ImageMediaItem(long j16) {
        super(j16);
        this.f130037u = 0;
    }

    public GalleryItem$ImageMediaItem(long j16, String str, String str2, String str3) {
        super(j16, str, str2, str3);
        this.f130037u = 0;
    }
}
